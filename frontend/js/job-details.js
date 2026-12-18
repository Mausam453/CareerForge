/**
 * CareerForge Job Details View Logic
 */

let currentJob = null;

const fallbackJobs = [
  {
    id: 1, companyId: 1, companyName: "Tata Consultancy Services (TCS)",
    companyLogo: "https://images.unsplash.com/photo-1516321318423-f06f85e504b3?w=120&h=120&fit=crop&q=80",
    title: "TCS Digital / Prime Software Engineer",
    description: "TCS is hiring top engineering talent for its Digital and Prime cohorts. You will work on cutting-edge enterprise projects in Cloud, AI, and Big Data.",
    responsibilities: "Develop scalable microservices, participate in agile sprints, optimize database queries, write automated unit tests, and collaborate with solution architects.",
    requiredSkills: "Java, Python, SQL, Data Structures, OOP, Cloud Fundamentals",
    location: "Bengaluru, India", workMode: "Hybrid", jobType: "Full-Time", experience: "0 - 1 Years",
    salary: "INR 7.5 - 9.0 LPA", eligibleBatch: "2025 / 2026 Batch", deadline: "2026-11-30", status: "ACTIVE"
  },
  {
    id: 2, companyId: 1, companyName: "Tata Consultancy Services (TCS)",
    companyLogo: "https://images.unsplash.com/photo-1516321318423-f06f85e504b3?w=120&h=120&fit=crop&q=80",
    title: "TCS Ninja - Systems Engineer Trainee",
    description: "The flagship campus entry path for foundational software development, quality engineering, and client infrastructure support.",
    responsibilities: "Support core enterprise applications, document technical workflows, fix bug tickets, and learn continuous integration delivery.",
    requiredSkills: "C, C++, Java, Basics of SQL, Problem Solving",
    location: "Pan India (Pune, Chennai, Hyderabad)", workMode: "In-Office", jobType: "Full-Time", experience: "Fresher",
    salary: "INR 3.6 - 4.2 LPA", eligibleBatch: "2025 / 2026 Batch", deadline: "2026-10-15", status: "ACTIVE"
  },
  {
    id: 3, companyId: 2, companyName: "Infosys",
    companyLogo: "https://images.unsplash.com/photo-1486406146926-c627a92ad1ab?w=120&h=120&fit=crop&q=80",
    title: "Specialist Programmer (Power Programmer)",
    description: "Infosys is looking for high-caliber coders with competitive programming chops to drive complex digital transformations for Fortune 500 accounts.",
    responsibilities: "Build algorithmic architectures, solve high-throughput system bottlenecks, design event-driven systems using Kafka/RabbitMQ.",
    requiredSkills: "Advanced Java, C++, Python, DSA, Graph Algorithms, Dynamic Programming",
    location: "Bengaluru / Hyderabad", workMode: "Hybrid", jobType: "Full-Time", experience: "0 - 2 Years",
    salary: "INR 9.5 - 11.5 LPA", eligibleBatch: "2025 / 2026 Batch", deadline: "2026-12-15", status: "ACTIVE"
  }
];

document.addEventListener('DOMContentLoaded', () => {
  const params = new URLSearchParams(window.location.search);
  const jobId = parseInt(params.get('id') || '1');

  // 1. Instant render with fallback if matching
  const match = fallbackJobs.find(j => j.id === jobId) || fallbackJobs[0];
  if (match) {
    currentJob = match;
    renderDetails(match);
  }

  // 2. Fetch live data
  loadJobDetails(jobId);

  document.getElementById('applyHeaderBtn')?.addEventListener('click', () => triggerApply());
  document.getElementById('applySidebarBtn')?.addEventListener('click', () => triggerApply());
  document.getElementById('saveJobDetailsBtn')?.addEventListener('click', () => toggleSaveJob());
  document.getElementById('applyJobForm')?.addEventListener('submit', handleApplySubmission);
});

async function loadJobDetails(jobId) {
  try {
    const res = await API.get(`/jobs/${jobId}`);
    if (res.ok && res.data) {
      currentJob = res.data;
      renderDetails(currentJob);
    }
  } catch (e) {
    console.log("Using cached job details");
  }
}

function renderDetails(job) {
  document.getElementById('jobTitle').innerText = job.title;
  document.getElementById('jobCompany').innerText = job.companyName;
  document.getElementById('jobCompanyLogo').src = job.companyLogo || 'https://images.unsplash.com/photo-1516321318423-f06f85e504b3?w=120';
  document.getElementById('metaSalary').innerText = job.salary;
  document.getElementById('metaLocation').innerText = job.location;
  document.getElementById('metaWorkMode').innerText = job.workMode;
  document.getElementById('metaExp').innerText = job.experience;
  document.getElementById('metaBatch').innerText = job.eligibleBatch;
  document.getElementById('metaDeadline').innerText = job.deadline ? new Date(job.deadline).toLocaleDateString('en-US', { month: 'short', day: 'numeric', year: 'numeric' }) : 'Open until filled';

  document.getElementById('jobDescriptionText').innerText = job.description;
  document.getElementById('jobResponsibilitiesText').innerText = job.responsibilities || 'Collaborate with engineering teams to design, develop, test, and maintain enterprise application features adhering to agile processes.';

  const skillsContainer = document.getElementById('jobSkillsList');
  if (skillsContainer && job.requiredSkills) {
    skillsContainer.innerHTML = job.requiredSkills.split(',').map(s => `<span class="badge badge-primary" style="font-size: 0.85rem; padding: 0.4rem 0.8rem;">${s.trim()}</span>`).join('');
  }

  // Update Bookmark icon
  const saveBtn = document.getElementById('saveJobDetailsBtn');
  if (saveBtn) {
    const icon = saveBtn.querySelector('i');
    if (job.isSaved || job.saved) {
      icon.className = 'fas fa-bookmark';
      icon.style.color = 'var(--primary)';
    } else {
      icon.className = 'far fa-bookmark';
      icon.style.color = '';
    }
  }

  // Check Application Status
  if (job.hasApplied || job.applicationStatus) {
    const status = job.applicationStatus || 'APPLIED';
    ['applyHeaderBtn', 'applySidebarBtn'].forEach(id => {
      const btn = document.getElementById(id);
      if (btn) {
        btn.className = 'btn btn-success';
        btn.disabled = true;
        btn.innerHTML = `<i class="fas fa-check-circle"></i> Applied (${status})`;
      }
    });
  }
}

function triggerApply() {
  const user = API.getUser();
  if (!user) {
    showToast('Please sign in to submit your job application.', 'error');
    setTimeout(() => {
      window.location.href = `login.html?redirect=${encodeURIComponent(window.location.pathname + window.location.search)}`;
    }, 800);
    return;
  }

  if (!currentJob) return;

  document.getElementById('modalJobId').value = currentJob.id;
  document.getElementById('applyModalJobTitle').innerText = `${currentJob.title} (${currentJob.companyName})`;

  document.getElementById('applyApplicantName').value = user.name || '';
  document.getElementById('applyApplicantEmail').value = user.email || '';
  document.getElementById('applyApplicantCollege').value = user.college || '';
  document.getElementById('applyApplicantBranch').value = user.branch || '';

  openModal('applyJobModal');
}

async function handleApplySubmission(e) {
  e.preventDefault();
  if (!currentJob) return;

  const resumeUrl = document.getElementById('applyResumeUrl').value.trim();
  const coverLetter = document.getElementById('applyCoverLetter').value.trim();

  const res = await API.post(`/jobs/${currentJob.id}/apply`, {
    jobId: currentJob.id,
    resumeUrl,
    coverLetter
  });

  if (res.ok && res.data.success) {
    closeModal('applyJobModal');
    showToast('🎉 Application submitted successfully!', 'success');
    currentJob.hasApplied = true;
    currentJob.applicationStatus = 'PENDING';
    renderDetails(currentJob);
  } else {
    showToast(res.data.message || 'Failed to submit application.', 'error');
  }
}

async function toggleSaveJob() {
  const user = API.getUser();
  if (!user) {
    showToast('Please sign in to bookmark positions.', 'info');
  }

  if (!currentJob) return;

  const saveBtn = document.getElementById('saveJobDetailsBtn');
  const icon = saveBtn.querySelector('i');
  const isSaved = icon.classList.contains('fas');

  if (isSaved) {
    icon.className = 'far fa-bookmark';
    icon.style.color = '';
    showToast('Job removed from saved list.', 'info');
  } else {
    icon.className = 'fas fa-bookmark';
    icon.style.color = 'var(--primary)';
    showToast('Job saved to your dashboard!', 'success');
  }

  if (user) {
    await API.post(`/jobs/${currentJob.id}/save`, {});
  }
}
