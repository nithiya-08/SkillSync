// Mock data for demonstration (replace with real API endpoints)
let mockWorkers = [
    { id: 1, name: "John Doe", skills: ["electrician", "welder"], location: "Downtown", verified: true },
    { id: 2, name: "Sarah Johnson", skills: ["plumber", "mechanic"], location: "East Side", verified: true },
    { id: 3, name: "Mike Chen", skills: ["carpenter", "painter"], location: "West End", verified: false },
    { id: 4, name: "Lisa Patel", skills: ["gardener", "cleaner"], location: "Suburbs", verified: true }
];

let mockJobs = [
    { 
        id: 1, 
        title: "Urgent Electrician Needed", 
        location: "Downtown Mall", 
        skills: ["electrician"], 
        employer: "ABC Construction",
        applications: 3
    },
    { 
        id: 2, 
        title: "Plumber for Residential Project", 
        location: "Green Valley", 
        skills: ["plumber"], 
        employer: "HomeFix Services",
        applications: 1
    },
    { 
        id: 3, 
        title: "Carpenter - Furniture Assembly", 
        location: "City Center", 
        skills: ["carpenter"], 
        employer: "WoodCraft Studio",
        applications: 5
    },
    { 
        id: 4, 
        title: "Painter for Office Space", 
        location: "Business District", 
        skills: ["painter"], 
        employer: "Office Solutions Ltd",
        applications: 2
    }
];

let currentUser = null;

// DOM Elements
const loadingOverlay = document.getElementById('loadingOverlay');

// Page Navigation
function showPage(pageId) {
    // Hide all pages
    document.querySelectorAll('.page').forEach(page => {
        page.classList.remove('active');
    });
    
    // Show target page with animation
    const targetPage = document.getElementById(pageId);
    targetPage.classList.add('active');
    
    // Close mobile menu
    document.getElementById('navMenu').classList.remove('active');
    
    // Load data for dashboards
    if (pageId === 'employerDashboard') {
        loadWorkers();
    } else if (pageId === 'workerDashboard') {
        loadJobs();
    }
}

function showHome() {
    showPage('home');
}

function showRegister() {
    showPage('register');
}

function showEmployerDashboard() {
    currentUser = { role: 'employer' };
    showPage('employerDashboard');
}

function showWorkerDashboard() {
    currentUser = { role: 'worker' };
    showPage('workerDashboard');
}

// Mobile Menu Toggle
function toggleMenu() {
    const navMenu = document.getElementById('navMenu');
    navMenu.classList.toggle('active');
    document.querySelector('.hamburger').classList.toggle('active');
}

// Post Job Toggle
function togglePostJob() {
    const postJobSection = document.getElementById('postJobSection');
    postJobSection.style.display = postJobSection.style.display === 'block' ? 'none' : 'block';
}

// Show Loading
function showLoading() {
    loadingOverlay.classList.add('active');
}

function hideLoading() {
    loadingOverlay.classList.remove('active');
}

// Form Handlers
document.addEventListener('DOMContentLoaded', function() {
    // Worker Registration Form
    document.getElementById('registerForm').addEventListener('submit', async function(e) {
        e.preventDefault();
        showLoading();
        
        const formData = new FormData();
        formData.append('name', document.getElementById('workerName').value);
        formData.append('skills', JSON.stringify(Array.from(document.getElementById('skills').selectedOptions).map(opt => opt.value)));
        formData.append('location', document.getElementById('location').value);
        formData.append('certificate', document.getElementById('certificate').files[0]);

        try {
            // Simulate API call
            await new Promise(resolve => setTimeout(resolve, 2000));
            
            // Add to mock data
            const newWorker = {
                id: mockWorkers.length + 1,
                name: formData.get('name'),
                skills: JSON.parse(formData.get('skills')),
                location: formData.get('location'),
                verified: true
            };
            mockWorkers.unshift(newWorker);
            
            hideLoading();
            showSuccessMessage('Registration successful! Welcome to SkillSync 🚀');
            setTimeout(() => showWorkerDashboard(), 1500);
            
        } catch (error) {
            hideLoading();
            showErrorMessage('Registration failed. Please try again.');
            console.error('Registration error:', error);
        }
    });

    // Post Job Form
    document.getElementById('postJobForm').addEventListener('submit', function(e) {
        e.preventDefault();
        showLoading();
        
        const newJob = {
            id: mockJobs.length + 1,
            title: document.getElementById('jobTitle').value,
            location: document.getElementById('jobLocation').value,
            skills: Array.from(document.getElementById('jobSkills').selectedOptions).map(opt => opt.value),
            employer: currentUser?.name || 'Your Company',
            applications: 0
        };
        
        mockJobs.unshift(newJob);
        hideLoading();
        showSuccessMessage('Job posted successfully! 🎉');
        
        // Reset form and hide
        this.reset();
        togglePostJob();
        loadJobs();
    });

    // Window resize handler
    window.addEventListener('resize', function() {
        if (window.innerWidth > 768) {
            document.getElementById('navMenu').classList.remove('active');
        }
    });
});

// Load Workers for Employer Dashboard
function loadWorkers() {
    const container = document.getElementById('workersGrid');
    
    if (mockWorkers.length === 0) {
        container.innerHTML = `
            <div class="empty-state">
                <i class="fas fa-users-slash"></i>
                <h3>No workers found</h3>
                <p>Post a job to attract skilled workers in your area</p>
            </div>
        `;
        return;
    }
    
    container.innerHTML = mockWorkers.map(worker => createWorkerCard(worker)).join('');
}

// Load Jobs for Worker Dashboard
function loadJobs() {
    const container = document.getElementById('jobsGrid');
    
    if (mockJobs.length === 0) {
        container.innerHTML = `
            <div class="empty-state">
                <i class="fas fa-briefcase"></i>
                <h3>No jobs available</h3>
                <p>Check back later for new opportunities</p>
            </div>
        `;
        return;
    }
    
    container.innerHTML = mockJobs.map(job => createJobCard(job)).join('');
}

// Create Worker Card
function createWorkerCard(worker) {
    const skillsHtml = worker.skills.map(skill => 
        `<span class="skill-tag">${getSkillIcon(skill)} ${skill}</span>`
    ).join('');
    
    return `
        <div class="worker-card card">
            <div class="card-header">
                <div class="worker-avatar">
                    <i class="fas fa-user"></i>
                </div>
                <div>
                    <h3>${worker.name}</h3>
                    <div class="location">
                        <i class="fas fa-map-marker-alt"></i>
                        ${worker.location}
                    </div>
                </div>
                ${worker.verified ? '<span class="badge verified"><i class="fas fa-check-circle"></i> Verified</span>' : ''}
            </div>
            <div class="skills-section">
                <div class="skills">${skillsHtml}</div>
            </div>
            <div class="card-actions">
                <button class="btn btn-primary" onclick="hireWorker(${worker.id})">
                    <i class="fas fa-handshake"></i> Hire
                </button>
                <button class="btn btn-secondary" onclick="viewWorkerProfile(${worker.id})">
                    <i class="fas fa-eye"></i> Profile
                </button>
            </div>
        </div>
    `;
}

// Create Job Card
function createJobCard(job) {
    const skillsHtml = job.skills.map(skill => 
        `<span class="skill-tag">${getSkillIcon(skill)} ${skill}</span>`
    ).join('');
    
    return `
        <div class="job-card card">
            <div class="card-header">
                <h3>${job.title}</h3>
                <div class="job-meta">
                    <div class="location">
                        <i class="fas fa-map-marker-alt"></i>
                        ${job.location}
                    </div>
                    <div class="applications">
                        <i class="fas fa-users"></i>
                        ${job.applications} applicants
                    </div>
                </div>
            </div>
            <div class="skills-section">
                <div class="skills">${skillsHtml}</div>
            </div>
            <div class="card-actions">
                <button class="btn btn-success btn-full" onclick="applyForJob(${job.id})">
                    <i class="fas fa-paper-plane"></i> Apply Now
                </button>
            </div>
        </div>
    `;
}

// Utility Functions
function getSkillIcon(skill) {
    const icons = {
        electrician: '⚡',
        plumber: '🚿',
        carpenter: '🔨',
        painter: '🎨',
        welder: '🔥',
        mason: '🏗️',
        mechanic: '🔧',
        gardener: '🌿',
        cleaner: '🧹'
    };
    return icons[skill] || '⚙️';
}

async function hireWorker(workerId) {
    showLoading();
    await new Promise(resolve => setTimeout(resolve, 1000));
    hideLoading();
    showSuccessMessage(`Contacting worker ${workerId}...`);
}

function viewWorkerProfile(workerId) {
    showInfoMessage(`Viewing profile for worker ${workerId}`);
}

async function applyForJob(jobId) {
    showLoading();
    
    // Simulate API call to /apply
    try {
        await fetch('/apply', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ jobId })
        });
        
        hideLoading();
        showSuccessMessage(`Application sent for job ${jobId}! 🎯`);
        
        // Update applications count
        const job = mockJobs.find(j => j.id === jobId);
        if (job) job.applications++;
        loadJobs();
        
    } catch (error) {
        hideLoading();
        showErrorMessage('Failed to apply. Please try again.');
    }
}

// Notification System
function showSuccessMessage(message) {
    showNotification(message, 'success');
}

function showErrorMessage(message) {
    showNotification(message, 'error');
}

function showInfoMessage(message) {
    showNotification(message, 'info');
}

function showNotification(message, type = 'info') {
    // Create notification element
    const notification = document.createElement('div');
    notification.className = `notification notification-${type}`;
    notification.innerHTML = `
        <i class="fas fa-${type === 'success' ? 'check-circle' : type === 'error' ? 'exclamation-circle' : 'info-circle'}"></i>
        <span>${message}</span>
        <button onclick="this.parentElement.remove()">×</button>
    `;
    
    document.body.appendChild(notification);
    
    // Animate in
    setTimeout(() => notification.classList.add('show'), 100);
    
    // Auto remove
    setTimeout(() => {
        notification.classList.remove('show');
        setTimeout(() => notification.remove(), 300);
    }, 4000);
}

// Intersection Observer for animations
const observerOptions = {
    threshold: 0.1,
    rootMargin: '0px 0px -50px 0px'
};

const observer = new IntersectionObserver((entries) => {
    entries.forEach(entry => {
        if (entry.isIntersecting) {
            entry.target.classList.add('animate-in');
        }
    });
}, observerOptions);

// Observe all cards
document.addEventListener('DOMContentLoaded', function() {
    document.querySelectorAll('.card, .hero-stats, .floating-card').forEach(el => {
        observer.observe(el);
    });
});

// Parallax effect for hero floating cards
window.addEventListener('scroll', function() {
    const scrolled = window.pageYOffset;
    const parallax = document.querySelectorAll('.floating-card');
    parallax.forEach((card, index) => {
        const speed = 0.5 + (index * 0.2);
        card.style.transform = `translateY(${scrolled * speed}px) rotateZ(${scrolled * 0.01}deg)`;
    });
});

// Initialize app
document.addEventListener('DOMContentLoaded', function() {
    // Add animation classes after load
    document.body.classList.add('loaded');
    
    // Preload hero floating cards
    setTimeout(() => {
        document.querySelectorAll('.floating-card').forEach((card, index) => {
            card.style.animationDelay = `${index * 0.2}s`;
            card.classList.add('visible');
        });
    }, 500);
});