# Quick Start Guide

## Step 1: Install Dependencies
```bash
npm install
```

## Step 2: Set Up MongoDB

### Option A: Local MongoDB
1. Install MongoDB from https://www.mongodb.com/try/download/community
2. Start MongoDB service
3. Create `.env` file with:
   ```
   MONGODB_URI=mongodb://localhost:27017/portfolio
   PORT=3000
   ```

### Option B: MongoDB Atlas (Cloud - Free)
1. Go to https://www.mongodb.com/cloud/atlas
2. Create a free account
3. Create a new cluster
4. Get your connection string
5. Create `.env` file with:
   ```
   MONGODB_URI=mongodb+srv://username:password@cluster.mongodb.net/portfolio
   PORT=3000
   ```

## Step 3: Seed the Database (Optional)
```bash
node seed.js
```

This will populate your database with sample projects, blog posts, and testimonials.

## Step 4: Start the Server
```bash
npm start
```

Or for development with auto-reload:
```bash
npm run dev
```

## Step 5: Open in Browser
Navigate to: `http://localhost:3000`

## Troubleshooting

### "Cannot find module" error
Run: `npm install`

### MongoDB connection error
- Check if MongoDB is running (local)
- Verify connection string in `.env` file
- Check internet connection (for Atlas)

### Port 3000 already in use
Change PORT in `.env` file to another number (e.g., 3001)

## Need Help?
Check the main README.md for detailed documentation.
