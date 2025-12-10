const express = require('express');
const router = express.Router();
const { authenticateToken } = require('./auth');
const Contact = require('../models/Contact');
const Project = require('../models/Project');
const Blog = require('../models/Blog');
const Testimonial = require('../models/Testimonial');
const Stats = require('../models/Stats');
const User = require('../models/User');

// Middleware to check admin role
const requireAdmin = (req, res, next) => {
  if (req.user.role !== 'admin') {
    return res.status(403).json({
      success: false,
      message: 'Admin access required'
    });
  }
  next();
};

// All admin routes require authentication and admin role
router.use(authenticateToken);
router.use(requireAdmin);

// Dashboard statistics
router.get('/dashboard', async (req, res) => {
  try {
    const contactsCount = await Contact.countDocuments();
    const projectsCount = await Project.countDocuments();
    const blogsCount = await Blog.countDocuments();
    const testimonialsCount = await Testimonial.countDocuments();
    const newContacts = await Contact.countDocuments({ status: 'new' });
    const pendingTestimonials = await Testimonial.countDocuments({ approved: false });

    const stats = await Stats.findOne();

    res.json({
      success: true,
      data: {
        contacts: contactsCount,
        projects: projectsCount,
        blogs: blogsCount,
        testimonials: testimonialsCount,
        newContacts,
        pendingTestimonials,
        stats: stats || {}
      }
    });
  } catch (error) {
    res.status(500).json({
      success: false,
      message: 'Error fetching dashboard data'
    });
  }
});

// Get all contacts with pagination
router.get('/contacts', async (req, res) => {
  try {
    const page = parseInt(req.query.page) || 1;
    const limit = parseInt(req.query.limit) || 10;
    const skip = (page - 1) * limit;

    const contacts = await Contact.find()
      .sort({ createdAt: -1 })
      .skip(skip)
      .limit(limit);

    const total = await Contact.countDocuments();

    res.json({
      success: true,
      data: contacts,
      pagination: {
        page,
        limit,
        total,
        pages: Math.ceil(total / limit)
      }
    });
  } catch (error) {
    res.status(500).json({
      success: false,
      message: 'Error fetching contacts'
    });
  }
});

// Get all testimonials (including pending)
router.get('/testimonials', async (req, res) => {
  try {
    const testimonials = await Testimonial.find().sort({ createdAt: -1 });
    res.json({
      success: true,
      data: testimonials
    });
  } catch (error) {
    res.status(500).json({
      success: false,
      message: 'Error fetching testimonials'
    });
  }
});

// Approve/Reject testimonial
router.patch('/testimonials/:id/approve', async (req, res) => {
  try {
    const { approved } = req.body;
    const testimonial = await Testimonial.findByIdAndUpdate(
      req.params.id,
      { approved },
      { new: true }
    );

    if (!testimonial) {
      return res.status(404).json({
        success: false,
        message: 'Testimonial not found'
      });
    }

    res.json({
      success: true,
      data: testimonial
    });
  } catch (error) {
    res.status(500).json({
      success: false,
      message: 'Error updating testimonial'
    });
  }
});

// Update stats
router.put('/stats', async (req, res) => {
  try {
    let stats = await Stats.findOne();
    
    if (!stats) {
      stats = new Stats(req.body);
    } else {
      Object.assign(stats, req.body);
    }
    
    await stats.save();
    
    res.json({
      success: true,
      data: stats
    });
  } catch (error) {
    res.status(500).json({
      success: false,
      message: 'Error updating stats'
    });
  }
});

module.exports = router;
