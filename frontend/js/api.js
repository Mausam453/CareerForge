/**
 * CareerForge API Client and Global Utilities
 */

const API_BASE = (window.location.protocol === 'file:' || !window.location.port) ? 'http://localhost:8080/api' : '/api';

const API = {
  getToken() {
    return localStorage.getItem('careerforge_token');
  },

  setToken(token) {
    if (token) {
      localStorage.setItem('careerforge_token', token);
    } else {
      localStorage.removeItem('careerforge_token');
    }
  },

  getUser() {
    try {
      const data = localStorage.getItem('careerforge_user');
      return data ? JSON.parse(data) : null;
    } catch (e) {
      return null;
    }
  },

  setUser(user) {
    if (user) {
      localStorage.setItem('careerforge_user', JSON.stringify(user));
    } else {
      localStorage.removeItem('careerforge_user');
    }
  },

  logout() {
    localStorage.removeItem('careerforge_token');
    localStorage.removeItem('careerforge_user');
    showToast('You have been logged out successfully.', 'info');
    setTimeout(() => {
      window.location.href = 'login.html';
    }, 600);
  },

  async request(endpoint, options = {}) {
    const url = endpoint.startsWith('http') ? endpoint : ${API_BASE};
    const headers = {
      'Content-Type': 'application/json',
      ...options.headers
    };

    const token = this.getToken();
    if (token) {
      headers['Authorization'] = Bearer ;
    }

    try {
      const resp = await fetch(url, {
        ...options,
        headers
      });

      // Handle 401 Unauthorized
      if (resp.status === 401) {
        if (!window.location.pathname.includes('login.html') && !window.location.pathname.includes('register.html')) {
          this.setToken(null);
          this.setUser(null);
        }
      }

      const contentType = resp.headers.get('content-type');
      if (contentType && contentType.includes('application/json')) {
        const data = await resp.json();
        return { ok: resp.ok, status: resp.status, data };
      } else {
        const text = await resp.text();
        return { ok: resp.ok, status: resp.status, data: text };
      }
    } catch (error) {
      console.warn('Backend server connecting error, falling back if available:', error);
      return { ok: false, status: 0, data: { error: 'Network error or server unavailable' } };
    }
  },

  get(endpoint) {
    return this.request(endpoint, { method: 'GET' });
  },

  post(endpoint, body) {
    return this.request(endpoint, {
      method: 'POST',
      body: JSON.stringify(body)
    });
  },

  put(endpoint, body) {
    return this.request(endpoint, {
      method: 'PUT',
      body: JSON.stringify(body)
    });
  },

  delete(endpoint) {
    return this.request(endpoint, { method: 'DELETE' });
  }
};

// Toast notification helper
function showToast(message, type = 'info') {
  let container = document.getElementById('toast-container');
  if (!container) {
    container = document.createElement('div');
    container.id = 'toast-container';
    document.body.appendChild(container);
  }

  const toast = document.createElement('div');
  toast.className = 	oast ;
  
  let icon = 'fa-info-circle';
  if (type === 'success') icon = 'fa-check-circle';
  if (type === 'error') icon = 'fa-exclamation-circle';

  toast.innerHTML = <i class="fas "></i> <span></span>;
  container.appendChild(toast);

  setTimeout(() => {
    toast.style.animation = 'slideIn 0.3s reverse forwards';
    setTimeout(() => toast.remove(), 300);
  }, 3500);
}

// Modal management
function openModal(id) {
  const modal = document.getElementById(id);
  if (modal) modal.classList.add('active');
}

function closeModal(id) {
  const modal = document.getElementById(id);
  if (modal) modal.classList.remove('active');
}

// Global Navbar initialization
function initGlobalNavbar() {
  const navActions = document.querySelector('.nav-actions');
  const user = API.getUser();

  if (navActions) {
    if (user) {
      const initial = user.name ? user.name.charAt(0).toUpperCase() : 'U';
      const isAdmin = user.role === 'ADMIN';

      navActions.innerHTML = 
        <div class="user-menu">
          <button class="user-btn" id="userMenuBtn">
            <span class="user-avatar"></span>
            <span class="user-name"></span>
            <i class="fas fa-chevron-down" style="font-size: 0.75rem;"></i>
          </button>
          <div class="user-dropdown" id="userDropdown">
            <div style="padding: 0.5rem 0.85rem;">
              <p style="font-weight: 700; color: var(--text-main); font-size: 0.9rem;"></p>
              <p style="font-size: 0.75rem; color: var(--text-muted);"></p>
            </div>
            <div class="dropdown-divider"></div>
            <a href="dashboard.html" class="dropdown-item">
              <i class="fas fa-columns"></i> Student Dashboard
            </a>
            
            <a href="jobs.html?saved=true" class="dropdown-item">
              <i class="fas fa-bookmark"></i> Saved Jobs
            </a>
            <div class="dropdown-divider"></div>
            <button onclick="API.logout()" class="dropdown-item" style="background: none; border: none; width: 100%; cursor: pointer; color: var(--danger);">
              <i class="fas fa-sign-out-alt"></i> Sign Out
            </button>
          </div>
        </div>
      ;

      const userBtn = document.getElementById('userMenuBtn');
      const dropdown = document.getElementById('userDropdown');
      if (userBtn && dropdown) {
        userBtn.addEventListener('click', (e) => {
          e.stopPropagation();
          dropdown.classList.toggle('show');
        });
        document.addEventListener('click', () => {
          dropdown.classList.remove('show');
        });
      }
    } else {
      navActions.innerHTML = 
        <a href="login.html" class="btn btn-secondary btn-sm">Login</a>
        <a href="register.html" class="btn btn-primary btn-sm">Register</a>
      ;
    }
  }

  // Mobile menu toggle
  const mobileBtn = document.querySelector('.mobile-toggle');
  const navLinks = document.querySelector('.nav-links');
  if (mobileBtn && navLinks) {
    mobileBtn.addEventListener('click', () => {
      navLinks.classList.toggle('active');
    });
  }
}

document.addEventListener('DOMContentLoaded', () => {
  initGlobalNavbar();
});

