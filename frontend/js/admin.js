/**
 * CareerForge Admin Panel Logic
 */

document.addEventListener('DOMContentLoaded', () => {
  const user = API.getUser();
  if (!user || user.role !== 'ADMIN') {
    showToast('Admin privileges required to view this page.', 'error');
    setTimeout(() => { window.location.href = 'login.html'; }, 1000);
    return;
  }

  initAdminNav();
  loadStats();
  loadAdminJobs();
  loadAdminCompanies();
  loadAdminDsa();
  loadAdminQuestions();
  loadAdminNotes();
  loadAdminApplications();
  loadAdminUsers();

  document.getElementById('addJobForm')?.addEventListener('submit', handleAddJob);
  document.getElementById('addCompanyForm')?.addEventListener('submit', handleAddCompany);
  document.getElementById('addDsaForm')?.addEventListener('submit', handleAddDsa);
});

function initAdminNav() {
  const navBtns = document.querySelectorAll('.admin-nav-item');
  navBtns.forEach(btn => {
    btn.addEventListener('click', () => {
      const tab = btn.dataset.tab;
      switchAdminTab(tab);
    });
  });
}

function switchAdminTab(tabName) {
  document.querySelectorAll('.admin-nav-item').forEach(b => {
    if (b.dataset.tab === tabName) b.classList.add('active');
    else b.classList.remove('active');
  });

  document.querySelectorAll('.tab-content').forEach(c => {
    if (c.id === `tab-${tabName}`) c.classList.add('active');
    else c.classList.remove('active');
  });
}

async function loadStats() {
  const res = await API.get('/admin/stats');
  if (res.ok && res.data) {
    const s = res.data;
    document.getElementById('adminMetricsGrid').innerHTML = `
      <div class="card" style="border-left: 4px solid var(--primary);">
        <p style="font-size: 0.85rem; color: var(--text-muted);">Active Jobs</p>
        <h2 style="font-size: 2.2rem; color: var(--primary);">${s.totalJobs || 0}</h2>
      </div>
      <div class="card" style="border-left: 4px solid var(--secondary);">
        <p style="font-size: 0.85rem; color: var(--text-muted);">Companies</p>
        <h2 style="font-size: 2.2rem; color: var(--secondary);">${s.totalCompanies || 0}</h2>
      </div>
      <div class="card" style="border-left: 4px solid var(--success);">
        <p style="font-size: 0.85rem; color: var(--text-muted);">Applications</p>
        <h2 style="font-size: 2.2rem; color: var(--success);">${s.totalApplications || 0}</h2>
      </div>
      <div class="card" style="border-left: 4px solid var(--warning);">
        <p style="font-size: 0.85rem; color: var(--text-muted);">DSA Problems</p>
        <h2 style="font-size: 2.2rem; color: var(--warning);">${s.totalDsaProblems || 0}</h2>
      </div>
    `;
  }
}

async function loadAdminJobs() {
  const table = document.getElementById('adminJobsTableBody');
  const res = await API.get('/jobs');
  if (res.ok && Array.isArray(res.data)) {
    table.innerHTML = res.data.map(j => `
      <tr>
        <td><strong>${j.title}</strong></td>
        <td>${j.companyName}</td>
        <td>${j.location}</td>
        <td>${j.salary}</td>
        <td>${j.eligibleBatch}</td>
        <td><span class="badge badge-success">${j.status}</span></td>
        <td style="text-align: right;">
          <button class="btn btn-danger btn-sm" onclick="deleteJob(${j.id})">
            <i class="fas fa-trash"></i>
          </button>
        </td>
      </tr>
    `).join('');
  }
}

async function handleAddJob(e) {
  e.preventDefault();
  const payload = {
    title: document.getElementById('jobTitleInput').value.trim(),
    companyName: document.getElementById('jobCompanyInput').value.trim(),
    location: document.getElementById('jobLocationInput').value.trim(),
    workMode: document.getElementById('jobWorkModeInput').value,
    jobType: document.getElementById('jobTypeInput').value,
    salary: document.getElementById('jobSalaryInput').value.trim(),
    experience: document.getElementById('jobExpInput').value.trim(),
    eligibleBatch: document.getElementById('jobBatchInput').value.trim(),
    requiredSkills: document.getElementById('jobSkillsInput').value.trim(),
    description: document.getElementById('jobDescInput').value.trim(),
    status: 'ACTIVE'
  };

  const res = await API.post('/admin/jobs', payload);
  if (res.ok && res.data.success) {
    showToast('Job posted successfully! It is now live on the student job portal.', 'success');
    closeModal('addJobModal');
    document.getElementById('addJobForm').reset();
    loadAdminJobs();
    loadStats();
  } else {
    showToast('Failed to post job.', 'error');
  }
}

async function deleteJob(id) {
  if (!confirm('Are you sure you want to delete this job posting?')) return;
  const res = await API.delete(`/admin/jobs/${id}`);
  if (res.ok && res.data.success) {
    showToast('Job posting deleted.', 'info');
    loadAdminJobs();
    loadStats();
  }
}

async function loadAdminCompanies() {
  const table = document.getElementById('adminCompaniesTableBody');
  const res = await API.get('/companies');
  if (res.ok && Array.isArray(res.data)) {
    table.innerHTML = res.data.map(c => `
      <tr>
        <td><img src="${c.logoUrl || ''}" style="width: 32px; height: 32px; border-radius: 4px; object-fit: cover;"></td>
        <td><strong>${c.name}</strong></td>
        <td>${c.industry}</td>
        <td>${c.headquarters || '-'}</td>
        <td><span class="badge badge-primary">${c.activeJobCount || 0}</span></td>
        <td style="text-align: right;">
          <button class="btn btn-danger btn-sm" onclick="deleteCompany(${c.id})">
            <i class="fas fa-trash"></i>
          </button>
        </td>
      </tr>
    `).join('');
  }
}

async function handleAddCompany(e) {
  e.preventDefault();
  const payload = {
    name: document.getElementById('compNameInput').value.trim(),
    industry: document.getElementById('compIndustryInput').value.trim(),
    logoUrl: document.getElementById('compLogoInput').value.trim(),
    website: document.getElementById('compWebInput').value.trim(),
    description: document.getElementById('compDescInput').value.trim()
  };

  const res = await API.post('/admin/companies', payload);
  if (res.ok && res.data.success) {
    showToast('Company profile created successfully!', 'success');
    closeModal('addCompanyModal');
    document.getElementById('addCompanyForm').reset();
    loadAdminCompanies();
    loadStats();
  }
}

async function deleteCompany(id) {
  if (!confirm('Delete this company?')) return;
  const res = await API.delete(`/admin/companies/${id}`);
  if (res.ok && res.data.success) {
    showToast('Company removed.', 'info');
    loadAdminCompanies();
    loadStats();
  }
}

async function loadAdminDsa() {
  const table = document.getElementById('adminDsaTableBody');
  const res = await API.get('/dsa/problems');
  if (res.ok && Array.isArray(res.data)) {
    table.innerHTML = res.data.map(p => `
      <tr>
        <td><strong>${p.title}</strong></td>
        <td>${p.topicName || 'DSA'}</td>
        <td><span class="badge diff-${p.difficulty.toLowerCase()}">${p.difficulty}</span></td>
        <td>${p.companyTags || '-'}</td>
        <td style="text-align: right;">
          <button class="btn btn-danger btn-sm" onclick="deleteDsa(${p.id})">
            <i class="fas fa-trash"></i>
          </button>
        </td>
      </tr>
    `).join('');
  }
}

async function handleAddDsa(e) {
  e.preventDefault();
  const payload = {
    title: document.getElementById('dsaTitleInput').value.trim(),
    topicId: parseInt(document.getElementById('dsaTopicSelect').value),
    difficulty: document.getElementById('dsaDiffSelect').value,
    companyTags: document.getElementById('dsaTagsInput').value.trim(),
    problemUrl: document.getElementById('dsaLinkInput').value.trim(),
    solutionApproach: document.getElementById('dsaApproachInput').value.trim()
  };

  const res = await API.post('/admin/dsa', payload);
  if (res.ok && res.data.success) {
    showToast('DSA problem published to the public DSA Sheet!', 'success');
    closeModal('addDsaModal');
    document.getElementById('addDsaForm').reset();
    loadAdminDsa();
    loadStats();
  }
}

async function deleteDsa(id) {
  if (!confirm('Delete this DSA problem?')) return;
  const res = await API.delete(`/admin/dsa/${id}`);
  if (res.ok && res.data.success) {
    showToast('DSA problem deleted.', 'info');
    loadAdminDsa();
    loadStats();
  }
}

async function loadAdminQuestions() {
  const table = document.getElementById('adminQuestionsTableBody');
  const res = await API.get('/practice/questions?limit=50');
  if (res.ok && Array.isArray(res.data)) {
    table.innerHTML = res.data.map(q => `
      <tr>
        <td style="max-width: 320px; text-overflow: ellipsis; overflow: hidden; white-space: nowrap;"><strong>${q.questionText}</strong></td>
        <td><span class="badge badge-primary">${q.categorySlug}</span></td>
        <td>${q.topic}</td>
        <td><span class="badge diff-${q.difficulty.toLowerCase()}">${q.difficulty}</span></td>
        <td style="text-align: right;">
          <button class="btn btn-danger btn-sm" onclick="deleteQuestion(${q.id})">
            <i class="fas fa-trash"></i>
          </button>
        </td>
      </tr>
    `).join('');
  }
}

async function deleteQuestion(id) {
  if (!confirm('Delete this question?')) return;
  const res = await API.delete(`/admin/questions/${id}`);
  if (res.ok && res.data.success) {
    showToast('Question deleted.', 'info');
    loadAdminQuestions();
    loadStats();
  }
}

async function loadAdminNotes() {
  const table = document.getElementById('adminNotesTableBody');
  const res = await API.get('/prep/notes');
  if (res.ok && Array.isArray(res.data)) {
    table.innerHTML = res.data.map(n => `
      <tr>
        <td><strong>${n.topicName}</strong></td>
        <td><span class="badge badge-info">${n.categoryName || n.categorySlug}</span></td>
        <td style="max-width: 250px; text-overflow: ellipsis; overflow: hidden; white-space: nowrap;">${n.easyExplanation}</td>
        <td style="text-align: right;">
          <button class="btn btn-danger btn-sm" onclick="deleteNote(${n.id})">
            <i class="fas fa-trash"></i>
          </button>
        </td>
      </tr>
    `).join('');
  }
}

async function deleteNote(id) {
  if (!confirm('Delete this note?')) return;
  const res = await API.delete(`/admin/notes/${id}`);
  if (res.ok && res.data.success) {
    showToast('Note deleted.', 'info');
    loadAdminNotes();
    loadStats();
  }
}

async function loadAdminApplications() {
  const table = document.getElementById('adminAppsTableBody');
  const res = await API.get('/admin/applications');
  if (res.ok && Array.isArray(res.data)) {
    table.innerHTML = res.data.map(a => `
      <tr>
        <td><strong>${a.userName}</strong><br><small style="color: var(--text-muted);">${a.userEmail}</small></td>
        <td>${a.userCollege || '-'}</td>
        <td>${a.jobTitle}<br><small style="color: var(--text-muted);">${a.companyName}</small></td>
        <td>${new Date(a.appliedAt).toLocaleDateString()}</td>
        <td><a href="${a.resumeLink}" target="_blank" class="btn btn-secondary btn-sm"><i class="fas fa-external-link-alt"></i> View</a></td>
        <td>
          <select class="form-control" style="padding: 0.35rem; font-size: 0.85rem;" onchange="updateAppStatus(${a.id}, this.value)">
            <option value="APPLIED" ${a.status === 'APPLIED' ? 'selected' : ''}>APPLIED</option>
            <option value="UNDER_REVIEW" ${a.status === 'UNDER_REVIEW' ? 'selected' : ''}>UNDER_REVIEW</option>
            <option value="SHORTLISTED" ${a.status === 'SHORTLISTED' ? 'selected' : ''}>SHORTLISTED</option>
            <option value="REJECTED" ${a.status === 'REJECTED' ? 'selected' : ''}>REJECTED</option>
          </select>
        </td>
      </tr>
    `).join('');
  }
}

async function updateAppStatus(appId, status) {
  const res = await API.put(`/admin/applications/${appId}/status`, { status });
  if (res.ok && res.data.success) {
    showToast(`Application status updated to ${status}`, 'success');
  } else {
    showToast('Failed to update application status.', 'error');
  }
}

async function loadAdminUsers() {
  const table = document.getElementById('adminUsersTableBody');
  const res = await API.get('/admin/users');
  if (res.ok && Array.isArray(res.data)) {
    table.innerHTML = res.data.map(u => `
      <tr>
        <td>#${u.id}</td>
        <td><strong>${u.name}</strong></td>
        <td>${u.email}</td>
        <td>${u.college || '-'}</td>
        <td><span class="badge ${u.role === 'ADMIN' ? 'badge-danger' : 'badge-primary'}">${u.role}</span></td>
        <td>${new Date(u.createdAt).toLocaleDateString()}</td>
      </tr>
    `).join('');
  }
}

