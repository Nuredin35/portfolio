# Nuredin Wario - Portfolio Website

A modern, full-stack portfolio website with MongoDB backend integration. Features a clean separation between client (frontend) and server (backend) with authentication, file uploads, and admin dashboard capabilities.

## 📁 Project Structure

```
portfolio/
├── client/                 # Frontend (Static files)
│   ├── index.html         # Main portfolio page
│   ├── nured.jpg          # Profile image
│   └── ...
├── server/                # Backend (Node.js + Express)
│   ├── models/            # MongoDB schemas
│   │   ├── Contact.js
│   │   ├── Project.js
│   │   ├── Blog.js
│   │   ├── Testimonial.js
│   │   ├── Stats.js
│   │   └── User.js
│   ├── routes/            # API routes
│   │   ├── contact.js
│   │   ├── projects.js
│   │   ├── blog.js
│   │   ├── testimonials.js
│   │   ├── stats.js
│   │   ├── auth.js        # Authentication
│   │   ├── upload.js      # File uploads
│   │   └── admin.js       # Admin dashboard
│   ├── uploads/           # Uploaded files
│   ├── server.js          # Express server
│   ├── seed.js            # Database seeding
│   ├── package.json
│   └── .env.example
├── README.md
└── package.json           # Root package.json (optional)
```

## ✨ Features

### Frontend (Client)
- 🌙 **Dark Mode Toggle** - Persistent theme switching
- 📊 **Real-time Statistics** - Animated counters
- 💼 **Dynamic Project Loading** - From database
- 📝 **Blog Section** - Latest posts with tags
- ⭐ **Client Testimonials** - With ratings
- 📧 **Contact Form** - Connected to backend
- 📱 **Fully Responsive** - Mobile-friendly design
- ✨ **Smooth Animations** - Scroll-triggered effects

### Backend (Server)
- 🔐 **Authentication System** - JWT-based login/register
- 📁 **File Upload** - Image and document uploads
- 👨‍💼 **Admin Dashboard** - Manage content
- 🗄️ **MongoDB Integration** - All data stored in database
- 📡 **RESTful API** - Clean API endpoints
- 🔒 **Role-based Access** - Admin/user roles

## 🚀 Quick Start

### Prerequisites
- Node.js (v14 or higher)
- MongoDB (local or Atlas)
- npm or yarn

### Installation

1. **Clone or navigate to project**
   ```bash
   cd portfolio
   ```

2. **Install server dependencies**
   ```bash
   cd server
   npm install
   ```

3. **Set up environment variables**
   
   Create `server/.env` file:
   ```env
   PORT=3000
   MONGODB_URI=mongodb://localhost:27017/portfolio
   JWT_SECRET=your-secret-key-change-in-production
   NODE_ENV=development
   ```

   For MongoDB Atlas:
   ```env
   MONGODB_URI=mongodb+srv://username:password@cluster.mongodb.net/portfolio
   ```

4. **Seed the database** (optional)
   ```bash
   cd server
   node seed.js
   ```

   This creates:
   - Sample projects, blogs, testimonials
   - Admin user (username: `admin`, password: `admin123`)

5. **Start the server**
   ```bash
   cd server
   npm start
   ```

   Or for development with auto-reload:
   ```bash
   npm run dev
   ```

6. **Open in browser**
   
   Navigate to: `http://localhost:3000`

## 📡 API Endpoints

### Public Endpoints

#### Contact
- `POST /api/contact/submit` - Submit contact form

#### Projects
- `GET /api/projects` - Get all projects
- `GET /api/projects?featured=true` - Get featured projects
- `GET /api/projects/:id` - Get project by ID

#### Blog
- `GET /api/blog` - Get published blog posts
- `GET /api/blog/:id` - Get blog post by ID

#### Testimonials
- `GET /api/testimonials` - Get approved testimonials
- `POST /api/testimonials` - Submit testimonial

#### Stats
- `GET /api/stats` - Get portfolio statistics

### Protected Endpoints (Require Authentication)

#### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login user
- `GET /api/auth/verify` - Verify token

#### Upload
- `POST /api/upload/single` - Upload single file
- `POST /api/upload/multiple` - Upload multiple files
- `DELETE /api/upload/:filename` - Delete file

#### Admin
- `GET /api/admin/dashboard` - Dashboard statistics
- `GET /api/admin/contacts` - Get all contacts
- `GET /api/admin/testimonials` - Get all testimonials
- `PATCH /api/admin/testimonials/:id/approve` - Approve/reject testimonial
- `PUT /api/admin/stats` - Update statistics

## 🔐 Authentication

### Register
```bash
POST /api/auth/register
Content-Type: application/json

{
  "username": "johndoe",
  "email": "john@example.com",
  "password": "password123"
}
```

### Login
```bash
POST /api/auth/login
Content-Type: application/json

{
  "email": "john@example.com",
  "password": "password123"
}
```

### Using Token
Include token in Authorization header:
```
Authorization: Bearer <your-token>
```

## 👨‍💼 Admin Access

After seeding the database, use these credentials:
- **Username:** `admin`
- **Password:** `admin123`
- **Email:** `admin@portfolio.com`

**⚠️ IMPORTANT:** Change the admin password in production!

## 🛠️ Development

### Server Scripts
```bash
cd server
npm start      # Start production server
npm run dev    # Start development server with nodemon
npm run seed   # Seed database
```

### Adding Content

#### Add Project via API
```bash
POST /api/projects
Authorization: Bearer <token>
Content-Type: application/json

{
  "title": "My New Project",
  "description": "Project description",
  "technologies": ["JavaScript", "Node.js"],
  "featured": true,
  "category": "web"
}
```

#### Add Blog Post
```bash
POST /api/blog
Authorization: Bearer <token>
Content-Type: application/json

{
  "title": "My Blog Post",
  "content": "Full content...",
  "excerpt": "Short excerpt...",
  "tags": ["web development"],
  "published": true
}
```

## 📦 Technologies

### Frontend
- HTML5
- CSS3 (CSS Variables, Flexbox, Grid)
- Vanilla JavaScript (ES6+)
- No frameworks required!

### Backend
- Node.js
- Express.js
- MongoDB with Mongoose
- JWT for authentication
- Multer for file uploads
- Bcrypt for password hashing

## 🔧 Configuration

### Server Configuration
Edit `server/server.js` to customize:
- Port number
- CORS settings
- Static file paths

### Client Configuration
Edit `client/index.html` to change:
- API base URL (currently: `http://localhost:3000/api`)
- Theme colors (CSS variables)
- Content and sections

## 📝 Environment Variables

Create `server/.env`:
```env
PORT=3000
MONGODB_URI=mongodb://localhost:27017/portfolio
JWT_SECRET=your-very-secret-key-here
NODE_ENV=development
```

## 🐛 Troubleshooting

### MongoDB Connection Issues
- Ensure MongoDB is running locally
- Check connection string in `.env`
- Verify network access for Atlas

### Port Already in Use
- Change PORT in `.env` file
- Or kill process using port 3000

### CORS Errors
- Server is configured to allow all origins
- Update CORS settings in `server.js` for production

### File Upload Issues
- Ensure `server/uploads/` directory exists
- Check file size limits (default: 5MB)
- Verify file type restrictions

## 🚀 Deployment

### Server Deployment
1. Set `NODE_ENV=production` in `.env`
2. Use strong `JWT_SECRET`
3. Update MongoDB connection string
4. Use process manager (PM2) for Node.js
5. Configure reverse proxy (Nginx)

### Client Deployment
- Can be deployed separately or served by Express
- Update API_BASE_URL in `client/index.html`
- Use CDN for static assets in production

## 📄 License

MIT License - Feel free to use for your own portfolio!

## 👤 Author

**Nuredin Wario**
- Location: Adama, Ethiopia
- Email: nuredin.wario@example.com

## 🙏 Acknowledgments

Built with ❤️ using modern web technologies.

---

**Happy Coding! 🚀**
