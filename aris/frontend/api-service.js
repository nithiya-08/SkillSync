/**
 * SkillBridge API Service
 * This JavaScript module handles all API calls to the Spring Boot backend
 * 
 * Base URL: http://localhost:8080/api
 */

class SkillBridgeAPI {
    constructor() {
        // Update this URL based on your backend server location
        this.baseURL = 'http://localhost:8080/api';
        this.headers = {
            'Content-Type': 'application/json',
            'Accept': 'application/json'
        };
    }

    /**
     * Make a fetch request to the backend
     * @param {string} endpoint - API endpoint
     * @param {string} method - HTTP method (GET, POST, PUT, DELETE)
     * @param {object} body - Request body (optional)
     * @returns {Promise} - Fetch promise
     */
    async request(endpoint, method = 'GET', body = null) {
        const url = `${this.baseURL}${endpoint}`;
        const options = {
            method: method,
            headers: this.headers,
            credentials: 'include'
        };

        if (body) {
            options.body = JSON.stringify(body);
        }

        try {
            const response = await fetch(url, options);
            
            if (!response.ok) {
                throw new Error(`HTTP error! status: ${response.status}`);
            }

            // Check if response has content
            const contentType = response.headers.get('content-type');
            if (contentType && contentType.includes('application/json')) {
                return await response.json();
            } else {
                return await response.text();
            }
        } catch (error) {
            console.error('API Error:', error);
            throw error;
        }
    }

    // ===== WORKER ENDPOINTS =====

    /**
     * Register a new worker
     * @param {object} workerData - Worker registration data
     * @returns {Promise}
     */
    async registerWorker(workerData) {
        return this.request('/workers/register', 'POST', workerData);
    }

    /**
     * Get worker by ID
     * @param {number} workerId - Worker ID
     * @returns {Promise}
     */
    async getWorkerById(workerId) {
        return this.request(`/workers/${workerId}`, 'GET');
    }

    /**
     * Add a worker skill
     * @param {object} skillData
     */
    async addWorkerSkill(skillData) {
        return this.request('/workers/add-skill', 'POST', skillData);
    }

    /**
     * Get jobs by skill
     * @param {string} skill
     */
    async getJobsBySkill(skill) {
        return this.request(`/workers/jobs?skill=${encodeURIComponent(skill)}`, 'GET');
    }

    /**
     * Update worker profile
     * @param {number} workerId
     * @param {object} profileData
     */
    async updateWorkerProfile(workerId, profileData) {
        return this.request(`/workers/profile/${workerId}`, 'PUT', profileData);
    }

    // ===== HIRER ENDPOINTS =====

    /**
     * Register a new hirer
     * @param {object} hirerData - Hirer registration data
     * @returns {Promise}
     */
    async registerHirer(hirerData) {
        return this.request('/hirers/register', 'POST', hirerData);
    }

    // ===== JOB ENDPOINTS =====

    /**
     * Create a new job
     * @param {object} jobData - Job data
     * @returns {Promise}
     */
    async createJob(jobData) {
        return this.request('/jobs/', 'POST', jobData);
    }

    /**
     * Get matched jobs for a worker
     * @param {number} workerId - Worker ID
     * @returns {Promise}
     */
    async getMatchedJobs(workerId) {
        return this.request(`/jobs/match/${workerId}`, 'GET');
    }

    // ===== APPLICATION ENDPOINTS =====

    /**
     * Apply for a job
     * @param {object} applicationData - Application data {workerId, jobId, status}
     * @returns {Promise}
     */
    async applyForJob(applicationData) {
        return this.request('/applications/apply', 'POST', applicationData);
    }

    /**
     * Get applications for a worker
     * @param {number} workerId - Worker ID
     * @returns {Promise}
     */
    async getWorkerApplications(workerId) {
        return this.request(`/applications/worker/${workerId}`, 'GET');
    }
}

// Create a global instance
const skillBridgeAPI = new SkillBridgeAPI();
