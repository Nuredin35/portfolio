const mongoose = require('mongoose');
require('dotenv').config();
const bcrypt = require('bcryptjs');

// Import models
const Contact = require('./models/Contact');
const Project = require('./models/Project');
const Blog = require('./models/Blog');
const Testimonial = require('./models/Testimonial');
const Stats = require('./models/Stats');
const User = require('./models/User');

// MongoDB Connection
const MONGODB_URI = process.env.MONGODB_URI || 'mongodb://localhost:27017/portfolio';

mongoose.connect(MONGODB_URI, {
  useNewUrlParser: true,
  useUnifiedTopology: true,
})
.then(() => console.log('✅ Connected to MongoDB'))
.catch(err => console.error('❌ MongoDB connection error:', err));

// Sample data
const sampleProjects = [
  {
    title: 'E-Commerce Platform',
    description: 'A full-stack e-commerce solution with user authentication, product management, shopping cart, and payment integration. Built with modern web technologies for optimal performance and user experience.',
    technologies: ['Python', 'JavaScript', 'HTML/CSS', 'MySQL'],
    featured: true,
    category: 'web',
    liveUrl: 'https://example.com',
    githubUrl: 'https://github.com/example'
  },
  {
    title: 'Task Management Application',
    description: 'A comprehensive task management app with real-time updates, team collaboration features, and progress tracking. Includes drag-and-drop functionality and notification system.',
    technologies: ['Java', 'JavaScript', 'React', 'MongoDB'],
    featured: true,
    category: 'web',
    liveUrl: 'https://example.com'
  },
  {
    title: 'Weather Dashboard',
    description: 'A responsive weather application that fetches real-time weather data from multiple APIs. Features include location-based forecasts, weather maps, and historical data visualization.',
    technologies: ['JavaScript', 'API Integration', 'HTML/CSS'],
    featured: true,
    category: 'web',
    liveUrl: 'https://example.com'
  },
  {
    title: 'Portfolio Website',
    description: 'A modern, responsive portfolio website showcasing my work and skills. Features smooth animations, dark mode support, and optimized performance for all devices.',
    technologies: ['HTML', 'CSS', 'JavaScript'],
    featured: true,
    category: 'web',
    liveUrl: 'https://example.com'
  },
  {
    title: 'Social Media Analytics Tool',
    description: 'A data analytics platform that processes social media metrics and provides insights through interactive dashboards. Includes data visualization and export capabilities.',
    technologies: ['Python', 'Data Analysis', 'JavaScript', 'Chart.js'],
    featured: true,
    category: 'web',
    liveUrl: 'https://example.com'
  },
  {
    title: 'Mobile Banking App',
    description: 'A secure mobile banking application with transaction history, bill payments, and account management features. Implemented with robust security measures and encryption.',
    technologies: ['Java', 'Android', 'SQLite', 'REST API'],
    featured: true,
    category: 'mobile',
    liveUrl: 'https://example.com'
  }
];

const sampleBlogPosts = [
  {
    title: 'Getting Started with Full Stack Development',
    content: 'Full content about getting started with full stack development...',
    excerpt: 'Learn the fundamentals of full stack web development and how to build modern applications from frontend to backend.',
    tags: ['web development', 'tutorial', 'beginner'],
    published: true
  },
  {
    title: 'MongoDB Best Practices for Beginners',
    content: 'Full content about MongoDB best practices...',
    excerpt: 'Discover essential MongoDB practices that will help you build scalable and efficient database solutions.',
    tags: ['mongodb', 'database', 'backend'],
    published: true
  },
  {
    title: 'Building Responsive Web Designs',
    content: 'Full content about responsive design...',
    excerpt: 'Master the art of creating websites that look great on all devices with modern CSS techniques and best practices.',
    tags: ['css', 'design', 'frontend'],
    published: true
  }
];

const sampleTestimonials = [
  {
    name: 'John Smith',
    position: 'CEO',
    company: 'Tech Solutions Inc.',
    message: 'Nuredin delivered an exceptional website for our company. His attention to detail and technical expertise are outstanding. Highly recommended!',
    rating: 5,
    approved: true
  },
  {
    name: 'Sarah Johnson',
    position: 'Product Manager',
    company: 'StartupXYZ',
    message: 'Working with Nuredin was a great experience. He understood our requirements perfectly and delivered on time. The final product exceeded our expectations.',
    rating: 5,
    approved: true
  },
  {
    name: 'Michael Brown',
    position: 'Founder',
    company: 'Digital Agency',
    message: 'Nuredin is a talented developer who combines technical skills with creativity. His solutions are always well-thought-out and executed flawlessly.',
    rating: 5,
    approved: true
  }
];

// Seed function
async function seed() {
  try {
    // Clear existing data (optional)
    console.log('🗑️  Clearing existing data...');
    await Project.deleteMany({});
    await Blog.deleteMany({});
    await Testimonial.deleteMany({});
    await Stats.deleteMany({});

    // Create admin user
    console.log('👤 Creating admin user...');
    const adminExists = await User.findOne({ role: 'admin' });
    if (!adminExists) {
      const adminUser = new User({
        username: 'admin',
        email: 'admin@portfolio.com',
        password: 'admin123',
        role: 'admin'
      });
      await adminUser.save();
      console.log('✅ Admin user created (username: admin, password: admin123)');
    } else {
      console.log('ℹ️  Admin user already exists');
    }

    // Seed Projects
    console.log('📁 Seeding projects...');
    await Project.insertMany(sampleProjects);
    console.log(`✅ Inserted ${sampleProjects.length} projects`);

    // Seed Blog Posts
    console.log('📝 Seeding blog posts...');
    await Blog.insertMany(sampleBlogPosts);
    console.log(`✅ Inserted ${sampleBlogPosts.length} blog posts`);

    // Seed Testimonials
    console.log('⭐ Seeding testimonials...');
    await Testimonial.insertMany(sampleTestimonials);
    console.log(`✅ Inserted ${sampleTestimonials.length} testimonials`);

    // Seed Stats
    console.log('📊 Seeding stats...');
    const stats = new Stats({
      visits: 1250,
      projects: 25,
      clients: 50,
      experience: 5
    });
    await stats.save();
    console.log('✅ Inserted stats');

    console.log('\n🎉 Database seeded successfully!');
    console.log('\n📝 Admin Credentials:');
    console.log('   Username: admin');
    console.log('   Password: admin123');
    console.log('   Email: admin@portfolio.com');
    process.exit(0);
  } catch (error) {
    console.error('❌ Error seeding database:', error);
    process.exit(1);
  }
}

// Run seed
seed();
