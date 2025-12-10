const mongoose = require('mongoose');

const statsSchema = new mongoose.Schema({
  visits: {
    type: Number,
    default: 0
  },
  projects: {
    type: Number,
    default: 0
  },
  clients: {
    type: Number,
    default: 0
  },
  experience: {
    type: Number,
    default: 0
  },
  lastUpdated: {
    type: Date,
    default: Date.now
  }
});

module.exports = mongoose.model('Stats', statsSchema);
