const express = require('express');
const router = express.Router();
const Stats = require('../models/Stats');

// Get or create stats
router.get('/', async (req, res) => {
  try {
    let stats = await Stats.findOne();
    
    if (!stats) {
      stats = new Stats({
        visits: 1,
        projects: 6,
        clients: 15,
        experience: 3
      });
      await stats.save();
    } else {
      // Increment visits
      stats.visits += 1;
      await stats.save();
    }
    
    res.json({
      success: true,
      data: stats
    });
  } catch (error) {
    res.status(500).json({
      success: false,
      message: 'Error fetching stats'
    });
  }
});

// Update stats
router.put('/', async (req, res) => {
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
