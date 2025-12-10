const express = require('express');
const router = express.Router();
const Testimonial = require('../models/Testimonial');

// Get all approved testimonials
router.get('/', async (req, res) => {
  try {
    const testimonials = await Testimonial.find({ approved: true })
      .sort({ createdAt: -1 });
    
    res.json({
      success: true,
      count: testimonials.length,
      data: testimonials
    });
  } catch (error) {
    res.status(500).json({
      success: false,
      message: 'Error fetching testimonials'
    });
  }
});

// Submit new testimonial
router.post('/', async (req, res) => {
  try {
    const { name, position, company, message, rating } = req.body;

    if (!name || !message) {
      return res.status(400).json({
        success: false,
        message: 'Name and message are required'
      });
    }

    const testimonial = new Testimonial({
      name,
      position,
      company,
      message,
      rating: rating || 5
    });

    await testimonial.save();

    res.status(201).json({
      success: true,
      message: 'Thank you for your testimonial!',
      data: testimonial
    });
  } catch (error) {
    res.status(500).json({
      success: false,
      message: 'Error submitting testimonial'
    });
  }
});

module.exports = router;
