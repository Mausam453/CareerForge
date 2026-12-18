/**
 * CareerForge Student Dashboard Logic
 */

let dashboardData = null;

document.addEventListener('DOMContentLoaded', () => {
  const user = API.getUser();
  if (!user) {
    showToast('Please sign in to view your dashboard.', 'error');
    setTimeout(() => {
      window.location.href = `/login.html?redirect=${encodeURIComponent('/dashboard.html')}`;
    }, 800);
    return;
  }

  loadDashboard();

  document.getElementById('editProfileForm')?.addEventListener('submit', handleProfileUpdate);
});

async function loadDashboard() {
  const res = await API.get('/dashboard/stats');
  if (res.ok && res.data) {
    dashboardData = res.data;
    renderDashboard(dashboardData);
  } else {
    showToast('Failed to load dashboard data.', 'error');
  }
}

function renderDashboard(data) {
  const u = data.user || API.getUser();

  // User Profile
  if (u) {
    document.getElementById('dashUserName').innerText = u.name;
    document.getElementById('dashUserCollege').innerText = `${u.college || 'College details pending'} • ${u.degree || 'B.Tech'} in ${u.branch || 'Engineering'}`;
    document.getElementById('userProfileInitial').innerText = u.name ? u.name.charAt(0).toUpperCase() : 'U';

    const badgesContainer = document.getElementById('dashMetaBadges');
    badgesContainer.innerHTML = `
      <span class="badge badge-primary"><i class="fas fa-calendar"></i> Grad Year: ${u.gradYear || 2026}</span>
      <span class="badge badge-neutral"><i class="fas fa-envelope"></i> ${u.email}</span>
      ${u.phone ? `<span class="badge badge-neutral"><i class="fas fa-phone"></i> ${u.phone}</span>` : ''}
      ${u.skills ? u.skills.split(',').map(s => `<span class="badge badge-info">${s.trim()}</span>`).join('') : ''}
    `;

    // Populate edit form
    document.getElementById('editName').value = u.name || '';
    document.getElementById('editPhone').value = u.phone || '';
    document.getElementById('editCollege').value = u.college || '';
    document.getElementById('editDegree').value = u.degree || '';
    document.getElementById('editBranch').value = u.branch || '';
    document.getElementById('editGradYear').value = u.gradYear || 2026;
    document.getElementById('editSkills').value = u.skills || '';
  }

  // Summary Counters
  document.getElementById('dashAppliedCount').innerText = data.appliedCount || 0;
  document.getElementById('dashSavedCount').innerText = data.savedCount || 0;

  // DSA Progress
  const dsa = data.dsaProgress || {};
  const total = dsa.totalProblems || 0;
  const solved = dsa.solvedProblems || 0;
  const percent = dsa.completionPercentage || (total > 0 ? Math.round((solved / total) * 100) : 0);

  document.getElementById('dashDsaPercentage').innerText = `${percent}%`;
  document.getElementById('dashDsaProgressFill').style.width = `${percent}%`;
  document.getElementById('dashDsaDetailText').innerText = `${solved} of ${total} Problems Solved (${dsa.easySolved || 0} Easy, ${dsa.mediumSolved || 0} Medium, ${dsa.hardSolved || 0} Hard)`;

  // Preparation Categories
  const prepGrid = document.getElementById('dashPrepModulesGrid');
  const cats = data.prepCategories || [];
  if (cats.length > 0) {
    prepGrid.innerHTML = cats.map(c => {
      const cTotal = c.totalNotes || 0;
      const cDone = c.completedNotes || 0;
      const cPct = cTotal > 0 ? Math.round((cDone / cTotal) * 100) : 0;
      return `
        <div style="background: var(--bg-surface); padding: 1.25rem; border-radius: var(--radius-md);">
          <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 0.5rem;">
            <h4 style="font-size: 0.95rem; margin: 0;">${c.name}</h4>
            <span class="badge ${cPct === 100 ? 'badge-success' : 'badge-primary'}">${cPct}%</span>
          </div>
          <p style="font-size: 0.8rem; color: var(--text-muted); margin-bottom: 0.5rem;">${cDone} / ${cTotal} notes revised</p>
          <div class="progress-bar-container">
            <div class="progress-bar-fill" style="width: ${cPct}%;"></div>
          </div>
        </div>
      `;
    }).join('');
  }

  // Applied Jobs Table
  const appTable = document.getElementById('appliedJobsTableBody');
  const apps = data.appliedJobs || [];
  if (apps.length === 0) {
    appTable.innerHTML = `<tr><td colspan="5" style="text-align: center; color: var(--text-muted); padding: 2rem;">No applications submitted yet. <a href="jobs.html">Browse available jobs</a></td></tr>`;
  } else {
    appTable.innerHTML = apps.map(a => `
      <tr>
        <td><strong><a href="job-details.html?id=${a.jobId}">${a.jobTitle}</a></strong></td>
        <td>${a.companyName}</td>
        <td>${new Date(a.appliedAt).toLocaleDateString()}</td>
        <td><a href="${a.resumeLink}" target="_blank" class="btn btn-secondary btn-sm"><i class="fas fa-external-link-alt"></i> Resume</a></td>
        <td>
          <span class="badge ${a.status === 'SHORTLISTED' ? 'badge-success' : a.status === 'UNDER_REVIEW' ? 'badge-warning' : a.status === 'REJECTED' ? 'badge-danger' : 'badge-primary'}">
            ${a.status}
          </span>
        </td>
      </tr>
    `).join('');
  }

  // Saved Jobs Grid
  const savedGrid = document.getElementById('savedJobsGrid');
  const saved = data.savedJobs || [];
  if (saved.length === 0) {
    savedGrid.innerHTML = `<p style="grid-column: 1/-1; text-align: center; color: var(--text-muted); padding: 2rem;">No jobs bookmarked. <a href="jobs.html">Explore openings</a></p>`;
  } else {
    savedGrid.innerHTML = saved.map(j => `
      <div class="card job-card" style="padding: 1.25rem;">
        <h4 style="margin-bottom: 0.25rem;"><a href="job-details.html?id=${j.id}">${j.title}</a></h4>
        <p style="font-size: 0.85rem; color: var(--text-muted); margin-bottom: 0.75rem;">${j.companyName} • ${j.location}</p>
        <span class="job-salary" style="font-size: 0.85rem;"><i class="fas fa-money-bill-wave"></i> ${j.salary}</span>
        <div style="display: flex; gap: 0.5rem; margin-top: 1rem;">
          <a href="job-details.html?id=${j.id}" class="btn btn-primary btn-sm" style="flex: 1;">View Role</a>
        </div>
      </div>
    `).join('');
  }

  // Practice History Table
  const pracTable = document.getElementById('dashPracticeTableBody');
  const attempts = data.recentAttempts || [];
  if (attempts.length === 0) {
    pracTable.innerHTML = `<tr><td colspan="6" style="text-align: center; color: var(--text-muted); padding: 2rem;">No practice tests taken yet. <a href="practice.html">Take a timed quiz</a></td></tr>`;
  } else {
    pracTable.innerHTML = attempts.map(att => `
      <tr>
        <td>${new Date(att.attemptedAt).toLocaleString()}</td>
        <td><span class="badge badge-primary" style="text-transform: uppercase;">${att.categorySlug}</span></td>
        <td>${att.totalQuestions}</td>
        <td><strong>${att.correctAnswers}</strong></td>
        <td><strong>${att.scorePercentage}%</strong></td>
        <td>
          <span class="badge ${att.scorePercentage >= 70 ? 'badge-success' : att.scorePercentage >= 50 ? 'badge-warning' : 'badge-danger'}">
            ${att.scorePercentage >= 70 ? 'Proficient' : att.scorePercentage >= 50 ? 'Satisfactory' : 'Needs Work'}
          </span>
        </td>
      </tr>
    `).join('');
  }
}

async function handleProfileUpdate(e) {
  e.preventDefault();
  const payload = {
    name: document.getElementById('editName').value.trim(),
    phone: document.getElementById('editPhone').value.trim(),
    college: document.getElementById('editCollege').value.trim(),
    degree: document.getElementById('editDegree').value.trim(),
    branch: document.getElementById('editBranch').value.trim(),
    gradYear: parseInt(document.getElementById('editGradYear').value),
    skills: document.getElementById('editSkills').value.trim()
  };

  const res = await API.put('/auth/update-profile', payload);
  if (res.ok && res.data) {
    API.setUser(res.data);
    showToast('Profile updated successfully!', 'success');
    closeModal('editProfileModal');
    loadDashboard();
  } else {
    showToast('Failed to update profile.', 'error');
  }
}

