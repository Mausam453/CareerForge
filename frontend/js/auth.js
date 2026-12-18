/**
 * CareerForge Authentication (Login & Register) Logic
 */

document.addEventListener('DOMContentLoaded', () => {
  const loginForm = document.getElementById('loginForm');
  if (loginForm) {
    loginForm.addEventListener('submit', handleLogin);
  }

  const registerForm = document.getElementById('registerForm');
  if (registerForm) {
    registerForm.addEventListener('submit', handleRegister);
  }
});

function fillDemo(type) {
  const emailInput = document.getElementById('loginEmail');
  const passInput = document.getElementById('loginPassword');
  if (!emailInput || !passInput) return;

  if (type === 'admin') {
    emailInput.value = 'admin@careerforge.com';
    passInput.value = 'Admin@123';
    showToast('Admin demo credentials populated!', 'info');
  } else {
    emailInput.value = 'student@careerforge.com';
    passInput.value = 'Student@123';
    showToast('Student demo credentials populated!', 'info');
  }
}

async function handleLogin(e) {
  e.preventDefault();
  const btn = document.getElementById('loginSubmitBtn');
  const email = document.getElementById('loginEmail').value.trim();
  const password = document.getElementById('loginPassword').value;

  if (!email || !password) {
    showToast('Please enter both email and password.', 'error');
    return;
  }

  btn.disabled = true;
  btn.innerHTML = '<i class="fas fa-spinner fa-spin"></i> Signing In...';

  const res = await API.post('/auth/login', { email, password });
  btn.disabled = false;
  btn.innerHTML = '<i class="fas fa-sign-in-alt"></i> Sign In to Account';

  if (res.ok && res.data.success) {
    API.setToken(res.data.token);
    API.setUser(res.data.user);
    showToast('Welcome back, ' + res.data.user.name + '!', 'success');

    const params = new URLSearchParams(window.location.search);
    const redirect = params.get('redirect');

    setTimeout(() => {
      if (redirect) {
        window.location.href = redirect;
      } else if (res.data.user.role === 'ADMIN') {
        window.location.href = 'admin.html';
      } else {
        window.location.href = 'dashboard.html';
      }
    }, 800);
  } else {
    showToast(res.data.message || 'Login failed. Please check credentials.', 'error');
  }
}

async function handleRegister(e) {
  e.preventDefault();
  const btn = document.getElementById('registerSubmitBtn');

  const payload = {
    name: document.getElementById('regName').value.trim(),
    email: document.getElementById('regEmail').value.trim(),
    password: document.getElementById('regPassword').value,
    phone: document.getElementById('regPhone').value.trim(),
    college: document.getElementById('regCollege').value.trim(),
    degree: document.getElementById('regDegree').value,
    branch: document.getElementById('regBranch').value.trim(),
    gradYear: parseInt(document.getElementById('regGradYear').value),
    skills: document.getElementById('regSkills').value.trim()
  };

  btn.disabled = true;
  btn.innerHTML = '<i class="fas fa-spinner fa-spin"></i> Creating Profile...';

  const res = await API.post('/auth/register', payload);
  btn.disabled = false;
  btn.innerHTML = '<i class="fas fa-user-plus"></i> Create CareerForge Account';

  if (res.ok && res.data.success) {
    API.setToken(res.data.token);
    API.setUser(res.data.user);
    showToast('Profile created successfully! Directing to your dashboard...', 'success');
    setTimeout(() => {
      window.location.href = 'dashboard.html';
    }, 900);
  } else {
    showToast(res.data.message || 'Registration failed.', 'error');
  }
}

