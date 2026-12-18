/**
 * CareerForge Job Portal Operations
 */

let allJobs = [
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
  },
  {
    id: 4, companyId: 2, companyName: "Infosys",
    companyLogo: "https://images.unsplash.com/photo-1486406146926-c627a92ad1ab?w=120&h=120&fit=crop&q=80",
    title: "Digital Specialist Engineer (DSE)",
    description: "Work on high-impact technology domains such as Full Stack Web, Cloud Infrastructure, and AI/ML Engineering.",
    responsibilities: "Develop modern web interfaces, implement secure REST APIs, integrate databases, and monitor build pipelines.",
    requiredSkills: "Java, Spring Boot, Angular/React or JavaScript, MySQL, Git",
    location: "Pune / Bengaluru", workMode: "Hybrid", jobType: "Full-Time", experience: "Fresher",
    salary: "INR 6.25 - 6.8 LPA", eligibleBatch: "2025 / 2026 Batch", deadline: "2026-11-20", status: "ACTIVE"
  },
  {
    id: 5, companyId: 4, companyName: "Accenture",
    companyLogo: "https://images.unsplash.com/photo-1542744173-8e7e53415bb0?w=120&h=120&fit=crop&q=80",
    title: "Associate Software Engineer (ASE)",
    description: "Join Accenture Technology to build innovative software solutions that solve real-world problems for global industry leaders.",
    responsibilities: "Design, build, assemble, and configure application components using modern programming languages and platforms.",
    requiredSkills: "Java, Python, C#, HTML, CSS, JavaScript, Problem Solving",
    location: "Bengaluru, Hyderabad, Gurgaon", workMode: "Hybrid", jobType: "Full-Time", experience: "Fresher",
    salary: "INR 4.5 - 5.5 LPA", eligibleBatch: "2025 / 2026 / 2027 Batch", deadline: "2026-10-31", status: "ACTIVE"
  },
  {
    id: 6, companyId: 4, companyName: "Accenture",
    companyLogo: "https://images.unsplash.com/photo-1542744173-8e7e53415bb0?w=120&h=120&fit=crop&q=80",
    title: "Advanced Associate Software Engineer (AASE)",
    description: "Advanced engineering tier focusing on cloud-native solutions, automation testing, and robust microservices.",
    responsibilities: "Deliver full-lifecycle application engineering, deploy cloud containers, conduct code reviews and performance profiling.",
    requiredSkills: "Java 17+, Spring, Microservices, Docker, SQL, REST APIs",
    location: "Gurgaon / Noida", workMode: "Hybrid", jobType: "Full-Time", experience: "0 - 1 Years",
    salary: "INR 6.5 - 7.5 LPA", eligibleBatch: "2025 / 2026 Batch", deadline: "2026-11-15", status: "ACTIVE"
  },
  {
    id: 7, companyId: 3, companyName: "Wipro",
    companyLogo: "https://images.unsplash.com/photo-1497366216548-37526070297c?w=120&h=120&fit=crop&q=80",
    title: "Wipro Elite National Talent Hunt (Project Engineer)",
    description: "Elite NTH is Wipro premier initiative to attract energetic engineering talent across diverse technical disciplines.",
    responsibilities: "Analyze software requirements, execute test scenarios, write modular code, and support production release deployments.",
    requiredSkills: "Java, Python, DBMS, Operating Systems, Linux basics",
    location: "Hyderabad / Chennai", workMode: "In-Office", jobType: "Full-Time", experience: "Fresher",
    salary: "INR 3.5 - 4.0 LPA", eligibleBatch: "2025 / 2026 Batch", deadline: "2026-10-25", status: "ACTIVE"
  },
  {
    id: 8, companyId: 7, companyName: "Deloitte",
    companyLogo: "https://images.unsplash.com/photo-1497215728101-856f4ea42174?w=120&h=120&fit=crop&q=80",
    title: "Analyst - Technology Consulting (USI)",
    description: "Deloitte US-India offices are seeking analytical thinkers to consult on enterprise cloud and ERP transformations.",
    responsibilities: "Analyze business workflows, design custom modules in Salesforce/SAP/Java, interface with international stakeholders.",
    requiredSkills: "Java, Python, SQL, Analytical Reasoning, Communication Skills",
    location: "Hyderabad / Bengaluru / Mumbai", workMode: "Hybrid", jobType: "Full-Time", experience: "Fresher",
    salary: "INR 7.6 - 8.5 LPA", eligibleBatch: "2025 / 2026 Batch", deadline: "2026-11-10", status: "ACTIVE"
  },
  {
    id: 9, companyId: 5, companyName: "Capgemini",
    companyLogo: "https://images.unsplash.com/photo-1454165804606-c3d57bc86b40?w=120&h=120&fit=crop&q=80",
    title: "Analyst Software Engineer",
    description: "Be part of Capgemini dynamic engineering family building next-gen retail, automotive, and banking platforms.",
    responsibilities: "Develop responsive frontend interfaces, connect backend endpoints, optimize SQL queries, conduct unit tests.",
    requiredSkills: "Java, JavaScript, SQL, HTML5, CSS3, OOPs Concepts",
    location: "Noida / Pune / Kolkata", workMode: "In-Office", jobType: "Full-Time", experience: "Fresher",
    salary: "INR 4.25 - 5.75 LPA", eligibleBatch: "2025 / 2026 Batch", deadline: "2026-10-30", status: "ACTIVE"
  },
  {
    id: 10, companyId: 6, companyName: "Cognizant",
    companyLogo: "https://images.unsplash.com/photo-1507679799987-c73779587ccf?w=120&h=120&fit=crop&q=80",
    title: "GenC Elevate Software Developer",
    description: "GenC Elevate targets developers proficient in specific next-generation tech stacks with high coding capability.",
    responsibilities: "Create robust RESTful services, integrate third-party APIs, write clean maintainable code, conduct regression testing.",
    requiredSkills: "Java, Spring, Hibernate, MySQL, JavaScript, Git",
    location: "Chennai / Coimbatore / Pune", workMode: "Hybrid", jobType: "Full-Time", experience: "0 - 1 Years",
    salary: "INR 4.5 - 5.25 LPA", eligibleBatch: "2025 / 2026 Batch", deadline: "2026-11-05", status: "ACTIVE"
  },
  {
    id: 11, companyId: 11, companyName: "IBM",
    companyLogo: "https://images.unsplash.com/photo-1451187580459-43490279c0fa?w=120&h=120&fit=crop&q=80",
    title: "Associate System Engineer - Cloud & AI",
    description: "Work alongside IBM architects to implement enterprise hybrid-cloud solutions using Red Hat OpenShift and Watsonx.",
    responsibilities: "Develop cloud integrations, configure containerized services, automate deployment scripts, assist clients.",
    requiredSkills: "Java, Python, Linux, Cloud Basics, Containerization, Git",
    location: "Bengaluru / Kochi", workMode: "Remote", jobType: "Full-Time", experience: "0 - 1 Years",
    salary: "INR 5.5 - 6.5 LPA", eligibleBatch: "2025 / 2026 Batch", deadline: "2026-12-01", status: "ACTIVE"
  },
  {
    id: 12, companyId: 12, companyName: "LTIMindtree",
    companyLogo: "https://images.unsplash.com/photo-1504384308090-c894fdcc538d?w=120&h=120&fit=crop&q=80",
    title: "Graduate Engineer Trainee - Digital Solutions",
    description: "Accelerate digital journeys for multinational banking, retail, and manufacturing enterprises.",
    responsibilities: "Create secure web applications, implement automated CI/CD checks, write unit tests, adhere to coding guidelines.",
    requiredSkills: "Java, Python, JavaScript, SQL, Problem Solving",
    location: "Mumbai / Pune / Bengaluru", workMode: "Hybrid", jobType: "Full-Time", experience: "Fresher",
    salary: "INR 4.0 - 5.0 LPA", eligibleBatch: "2025 / 2026 Batch", deadline: "2026-11-12", status: "ACTIVE"
  }
];

document.addEventListener('DOMContentLoaded', () => {
  initUrlParams();
  
  // 1. Instant render with initial job listings
  renderInitialJobs();

  // 2. Fetch live database jobs
  loadJobs();

  document.getElementById('applyFiltersBtn')?.addEventListener('click', () => {
    loadJobs();
  });

  document.getElementById('resetFiltersBtn')?.addEventListener('click', () => {
    resetAllFilters();
  });

  document.getElementById('jobSearchInput')?.addEventListener('keyup', (e) => {
    if (e.key === 'Enter') loadJobs();
  });

  document.getElementById('applyJobForm')?.addEventListener('submit', handleApplySubmit);
});

function initUrlParams() {
  const params = new URLSearchParams(window.location.search);
  if (params.get('search')) document.getElementById('jobSearchInput').value = params.get('search');
  if (params.get('location')) document.getElementById('filterLocation').value = params.get('location');
  if (params.get('workMode')) document.getElementById('filterWorkMode').value = params.get('workMode');
  if (params.get('jobType')) document.getElementById('filterJobType').value = params.get('jobType');
  if (params.get('batch')) document.getElementById('filterBatch').value = params.get('batch');
  if (params.get('skills')) document.getElementById('filterSkills').value = params.get('skills');

  if (params.get('saved') === 'true') {
    document.getElementById('savedToggleBanner').style.display = 'block';
    document.getElementById('jobsPageTitle').innerText = 'My Bookmarked Positions';
  }
}

function renderInitialJobs() {
  const container = document.getElementById('jobListingsGrid');
  const counter = document.getElementById('jobsCounterText');
  if (!container) return;

  counter.innerText = `Showing ${allJobs.length} active positions`;
  renderJobCards(allJobs, container);
}

async function loadJobs() {
  const container = document.getElementById('jobListingsGrid');
  const counter = document.getElementById('jobsCounterText');
  const noJobs = document.getElementById('noJobsNotice');
  if (!container) return;

  const params = new URLSearchParams(window.location.search);
  const isSavedMode = params.get('saved') === 'true';

  let endpoint = '/jobs';
  if (isSavedMode) {
    endpoint = '/jobs/saved';
  } else {
    const qParams = [];
    const search = document.getElementById('jobSearchInput')?.value.trim();
    const loc = document.getElementById('filterLocation')?.value;
    const wm = document.getElementById('filterWorkMode')?.value;
    const jt = document.getElementById('filterJobType')?.value;
    const batch = document.getElementById('filterBatch')?.value;
    const skills = document.getElementById('filterSkills')?.value;

    if (search) qParams.push(`search=${encodeURIComponent(search)}`);
    if (loc) qParams.push(`location=${encodeURIComponent(loc)}`);
    if (wm) qParams.push(`workMode=${encodeURIComponent(wm)}`);
    if (jt) qParams.push(`jobType=${encodeURIComponent(jt)}`);
    if (batch) qParams.push(`batch=${encodeURIComponent(batch)}`);
    if (skills) qParams.push(`skills=${encodeURIComponent(skills)}`);

    if (qParams.length > 0) {
      endpoint += `?${qParams.join('&')}`;
    }
  }

  try {
    const res = await API.get(endpoint);
    if (res.ok && Array.isArray(res.data)) {
      allJobs = res.data;
      counter.innerText = `Showing ${allJobs.length} active positions`;

      if (allJobs.length === 0) {
        container.innerHTML = '';
        if (noJobs) noJobs.style.display = 'block';
        return;
      }
      if (noJobs) noJobs.style.display = 'none';
      renderJobCards(allJobs, container);
    }
  } catch (e) {
    console.log("Using cached job list");
  }
}

function renderJobCards(jobs, container) {
  container.innerHTML = jobs.map(job => {
    const hasApplied = job.hasApplied;
    const isSaved = job.isSaved || job.saved;
    const appStatus = job.applicationStatus || (hasApplied ? 'APPLIED' : null);

    return `
      <div class="card job-card">
        <div class="job-card-header">
          <img src="${job.companyLogo || 'https://images.unsplash.com/photo-1516321318423-f06f85e504b3?w=120'}" alt="${job.companyName}" class="company-logo">
          <div class="job-title-group">
            <h3 class="job-title"><a href="job-details.html?id=${job.id}">${job.title}</a></h3>
            <p class="job-company">${job.companyName}</p>
          </div>
          <button class="btn btn-secondary btn-icon" onclick="toggleSaveJobListing(${job.id}, this)" title="Bookmark Job">
            <i class="${isSaved ? 'fas fa-bookmark' : 'far fa-bookmark'}" style="${isSaved ? 'color: var(--primary);' : ''}"></i>
          </button>
        </div>

        <div class="job-meta-chips">
          <span class="meta-chip"><i class="fas fa-map-marker-alt"></i> ${job.location}</span>
          <span class="meta-chip"><i class="fas fa-building"></i> ${job.workMode}</span>
          <span class="meta-chip"><i class="fas fa-clock"></i> ${job.jobType}</span>
          <span class="meta-chip"><i class="fas fa-user-graduate"></i> ${job.eligibleBatch}</span>
          <span class="meta-chip"><i class="fas fa-briefcase"></i> ${job.experience}</span>
        </div>

        <p style="font-size: 0.85rem; color: var(--text-muted); margin: 0.5rem 0; display: -webkit-box; -webkit-line-clamp: 2; -webkit-box-orient: vertical; overflow: hidden;">
          ${job.description}
        </p>

        <div class="job-skills">
          ${job.requiredSkills ? job.requiredSkills.split(',').slice(0, 4).map(s => `<span class="skill-tag">${s.trim()}</span>`).join('') : ''}
        </div>

        <div class="job-card-footer">
          <div>
            <span class="job-salary"><i class="fas fa-money-bill-wave"></i> ${job.salary}</span>
            ${appStatus ? `<span class="badge badge-success" style="display: block; margin-top: 0.25rem;"><i class="fas fa-check"></i> ${appStatus}</span>` : ''}
          </div>

          <div style="display: flex; gap: 0.5rem;">
            <a href="job-details.html?id=${job.id}" class="btn btn-secondary btn-sm">Details</a>
            ${hasApplied ? `
              <button class="btn btn-success btn-sm" disabled style="opacity: 0.85;">Applied</button>
            ` : `
              <button class="btn btn-primary btn-sm" onclick="triggerApplyModal(${job.id}, '${escapeQuote(job.title)}', '${escapeQuote(job.companyName)}')">
                Apply Now <i class="fas fa-paper-plane"></i>
              </button>
            `}
          </div>
        </div>
      </div>
    `;
  }).join('');
}

function escapeQuote(str) {
  if (!str) return '';
  return str.replace(/'/g, "\\'");
}

async function toggleSaveJobListing(jobId, btn) {
  const user = API.getUser();
  if (!user) {
    showToast('Please sign in to bookmark positions.', 'info');
  }

  const icon = btn.querySelector('i');
  const isCurrentlySaved = icon.classList.contains('fas');

  if (isCurrentlySaved) {
    icon.className = 'far fa-bookmark';
    icon.style.color = '';
    showToast('Job removed from saved list.', 'info');
  } else {
    icon.className = 'fas fa-bookmark';
    icon.style.color = 'var(--primary)';
    showToast('Job saved to your dashboard!', 'success');
  }

  if (user) {
    await API.post(`/jobs/${jobId}/save`, {});
  }
}

function triggerApplyModal(jobId, title, company) {
  const user = API.getUser();
  if (!user) {
    showToast('Please sign in to submit your job application.', 'error');
    setTimeout(() => {
      window.location.href = `login.html?redirect=${encodeURIComponent(window.location.pathname + window.location.search)}`;
    }, 800);
    return;
  }

  document.getElementById('modalJobId').value = jobId;
  document.getElementById('applyModalJobTitle').innerText = `${title} (${company})`;

  document.getElementById('applyApplicantName').value = user.name || '';
  document.getElementById('applyApplicantEmail').value = user.email || '';
  document.getElementById('applyApplicantCollege').value = user.college || '';
  document.getElementById('applyApplicantBranch').value = user.branch || '';

  openModal('applyJobModal');
}

async function handleApplySubmit(e) {
  e.preventDefault();
  const jobId = document.getElementById('modalJobId').value;
  const resumeUrl = document.getElementById('applyResumeUrl').value.trim();
  const coverLetter = document.getElementById('applyCoverLetter').value.trim();

  const res = await API.post(`/jobs/${jobId}/apply`, {
    jobId: parseInt(jobId),
    resumeUrl,
    coverLetter
  });

  if (res.ok && res.data.success) {
    closeModal('applyJobModal');
    showToast('🎉 Application submitted successfully!', 'success');
    loadJobs();
  } else {
    showToast(res.data.message || 'Failed to submit application.', 'error');
  }
}

function resetAllFilters() {
  document.getElementById('jobSearchInput').value = '';
  document.getElementById('filterLocation').value = '';
  document.getElementById('filterWorkMode').value = '';
  document.getElementById('filterJobType').value = '';
  document.getElementById('filterBatch').value = '';
  document.getElementById('filterSkills').value = '';
  loadJobs();
}
