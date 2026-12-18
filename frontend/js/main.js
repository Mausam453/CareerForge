/**
 * CareerForge Home Page Logic
 */

document.addEventListener('DOMContentLoaded', () => {
  loadLatestJobs();
  loadFeaturedCompanies();
  initHeroSearch();
});

async function loadLatestJobs() {
  const container = document.getElementById('homeJobsGrid');
  if (!container) return;

  container.innerHTML = `<div style="grid-column: 1/-1; text-align: center; padding: 2rem;"><i class="fas fa-spinner fa-spin fa-2x" style="color: var(--primary);"></i><p style="margin-top: 0.5rem;">Loading top campus openings...</p></div>`;

  const res = await API.get('/jobs');
  if (res.ok && Array.isArray(res.data)) {
    const jobs = res.data.slice(0, 6);
    if (jobs.length === 0) {
      container.innerHTML = `<p style="grid-column: 1/-1; text-align: center;">No active jobs found.</p>`;
      return;
    }

    container.innerHTML = jobs.map(job => `
      <div class="card job-card">
        <div class="job-card-header">
          <img src="${job.companyLogo || 'https://images.unsplash.com/photo-1516321318423-f06f85e504b3?w=120'}" alt="${job.companyName}" class="company-logo">
          <div class="job-title-group">
            <h3 class="job-title"><a href="job-details.html?id=${job.id}">${job.title}</a></h3>
            <p class="job-company">${job.companyName}</p>
          </div>
          <button class="btn btn-secondary btn-icon" onclick="toggleSaveJobHome(${job.id}, this)" title="Bookmark Job">
            <i class="${(job.isSaved || job.saved) ? 'fas fa-bookmark' : 'far fa-bookmark'}" style="${(job.isSaved || job.saved) ? 'color: var(--primary);' : ''}"></i>
          </button>
        </div>

        <div class="job-meta-chips">
          <span class="meta-chip"><i class="fas fa-map-marker-alt"></i> ${job.location}</span>
          <span class="meta-chip"><i class="fas fa-building"></i> ${job.workMode}</span>
          <span class="meta-chip"><i class="fas fa-clock"></i> ${job.jobType}</span>
          <span class="meta-chip"><i class="fas fa-user-graduate"></i> ${job.eligibleBatch}</span>
        </div>

        <div class="job-skills">
          ${job.requiredSkills ? job.requiredSkills.split(',').slice(0, 3).map(s => `<span class="skill-tag">${s.trim()}</span>`).join('') : ''}
        </div>

        <div class="job-card-footer">
          <span class="job-salary"><i class="fas fa-money-bill-wave"></i> ${job.salary}</span>
          <a href="job-details.html?id=${job.id}" class="btn btn-primary btn-sm">
            View Details <i class="fas fa-chevron-right"></i>
          </a>
        </div>
      </div>
    `).join('');
  } else {
    container.innerHTML = `<p style="grid-column: 1/-1; text-align: center; color: var(--danger);">Failed to load jobs from backend.</p>`;
  }
}

async function loadFeaturedCompanies() {
  const container = document.getElementById('homeCompaniesGrid');
  if (!container) return;

  const res = await API.get('/companies');
  if (res.ok && Array.isArray(res.data)) {
    const companies = res.data.slice(0, 4);
    container.innerHTML = companies.map(c => `
      <div class="card company-card">
        <img src="${c.logoUrl || 'https://images.unsplash.com/photo-1486406146926-c627a92ad1ab?w=120'}" alt="${c.name}" class="company-card-logo">
        <h3 class="company-card-title">${c.name}</h3>
        <p class="company-card-industry"><i class="fas fa-layer-group"></i> ${c.industry}</p>
        <span class="badge badge-primary" style="margin-bottom: 1.25rem;">${c.activeJobCount || 0} Active Openings</span>
        <a href="company-details.html?id=${c.id}" class="btn btn-secondary btn-sm" style="width: 100%;">
          View Hiring Process <i class="fas fa-arrow-right"></i>
        </a>
      </div>
    `).join('');
  }
}

function initHeroSearch() {
  const form = document.getElementById('heroSearchForm');
  if (form) {
    form.addEventListener('submit', (e) => {
      e.preventDefault();
      const keyword = document.getElementById('heroSearchKeyword').value.trim();
      const location = document.getElementById('heroSearchLocation').value.trim();
      let query = [];
      if (keyword) query.push(`search=${encodeURIComponent(keyword)}`);
      if (location) query.push(`location=${encodeURIComponent(location)}`);
      window.location.href = `/jobs.html?${query.join('&')}`;
    });
  }
}

async function toggleSaveJobHome(jobId, btn) {
  const user = API.getUser();
  if (!user) {
    showToast('Please log in to save and bookmark jobs.', 'error');
    setTimeout(() => { window.location.href = 'login.html'; }, 1000);
    return;
  }

  const res = await API.post(`/jobs/${jobId}/save`, {});
  if (res.ok && res.data.success) {
    const icon = btn.querySelector('i');
    if (res.data.saved) {
      icon.className = 'fas fa-bookmark';
      icon.style.color = 'var(--primary)';
      showToast('Job saved to your dashboard!', 'success');
    } else {
      icon.className = 'far fa-bookmark';
      icon.style.color = '';
      showToast('Job removed from saved list.', 'info');
    }
  } else {
    showToast('Failed to bookmark job.', 'error');
  }
}

