/**
 * CareerForge Companies Directory Logic
 */

let allCompanies = [
  { id: 1, name: "Tata Consultancy Services (TCS)", logoUrl: "https://images.unsplash.com/photo-1516321318423-f06f85e504b3?w=120&h=120&fit=crop&q=80", industry: "IT Services & Consulting", activeJobCount: 2, description: "TCS is a global leader in IT services, digital and business solutions partnering with clients to simplify, strengthen and transform their businesses." },
  { id: 2, name: "Infosys", logoUrl: "https://images.unsplash.com/photo-1486406146926-c627a92ad1ab?w=120&h=120&fit=crop&q=80", industry: "Information Technology", activeJobCount: 2, description: "Infosys is a global leader in next-generation digital services and consulting, enabling clients in more than 50 countries to navigate their digital transformation." },
  { id: 3, name: "Wipro", logoUrl: "https://images.unsplash.com/photo-1497366216548-37526070297c?w=120&h=120&fit=crop&q=80", industry: "Technology & Consulting", activeJobCount: 2, description: "Wipro Limited is a leading technology services and consulting company focused on building innovative solutions." },
  { id: 4, name: "Accenture", logoUrl: "https://images.unsplash.com/photo-1542744173-8e7e53415bb0?w=120&h=120&fit=crop&q=80", industry: "Professional Services & IT", activeJobCount: 2, description: "Accenture is a global professional services company with leading capabilities in digital, cloud and security across more than 120 countries." },
  { id: 5, name: "Capgemini", logoUrl: "https://images.unsplash.com/photo-1454165804606-c3d57bc86b40?w=120&h=120&fit=crop&q=80", industry: "Consulting & Engineering", activeJobCount: 1, description: "Capgemini is a global business and technology transformation partner, helping organizations accelerate their dual transition towards digital." },
  { id: 6, name: "Cognizant", logoUrl: "https://images.unsplash.com/photo-1507679799987-c73779587ccf?w=120&h=120&fit=crop&q=80", industry: "Information Technology", activeJobCount: 1, description: "Cognizant engineers modern businesses to improve everyday life, modernizing technology and transforming client experiences." },
  { id: 7, name: "Deloitte", logoUrl: "https://images.unsplash.com/photo-1497215728101-856f4ea42174?w=120&h=120&fit=crop&q=80", industry: "Audit, Consulting & Advisory", activeJobCount: 1, description: "Deloitte provides industry-leading audit, consulting, tax, and advisory services to many of the world most admired brands." },
  { id: 8, name: "HCLTech", logoUrl: "https://images.unsplash.com/photo-1551836022-d5d88e9218df?w=120&h=120&fit=crop&q=80", industry: "IT Services & R&D", activeJobCount: 1, description: "HCLTech is a global technology company delivering industry-leading capabilities centered around digital, engineering, and cloud." },
  { id: 9, name: "Tech Mahindra", logoUrl: "https://images.unsplash.com/photo-1522071820081-009f0129c71c?w=120&h=120&fit=crop&q=80", industry: "Telecommunications & IT", activeJobCount: 1, description: "Tech Mahindra offers innovative and customer-centric digital experiences, enabling enterprises to Rise." },
  { id: 10, name: "Hexaware", logoUrl: "https://images.unsplash.com/photo-1531482615713-2afd69097998?w=120&h=120&fit=crop&q=80", industry: "Automation & IT Services", activeJobCount: 1, description: "Hexaware is a global technology company that empowers businesses worldwide to realize digital transformation at scale." },
  { id: 11, name: "IBM", logoUrl: "https://images.unsplash.com/photo-1451187580459-43490279c0fa?w=120&h=120&fit=crop&q=80", industry: "Cloud & Cognitive Solutions", activeJobCount: 1, description: "IBM is a leading cloud platform and cognitive solutions company creating value through integrated products." },
  { id: 12, name: "LTIMindtree", logoUrl: "https://images.unsplash.com/photo-1504384308090-c894fdcc538d?w=120&h=120&fit=crop&q=80", industry: "Digital Consulting & Solutions", activeJobCount: 1, description: "LTIMindtree is a global technology consulting and digital solutions company that enables enterprises to reimagine business models." }
];

document.addEventListener('DOMContentLoaded', () => {
  // 1. Instant render
  renderCompanies(allCompanies);

  // 2. Fetch live data
  loadCompanies();

  document.getElementById('companySearchInput')?.addEventListener('input', (e) => {
    filterCompanies(e.target.value.trim());
  });
});

async function loadCompanies() {
  try {
    const res = await API.get('/companies');
    if (res.ok && Array.isArray(res.data) && res.data.length > 0) {
      allCompanies = res.data;
      renderCompanies(allCompanies);
    }
  } catch (e) {
    console.log("Using cached company data");
  }
}

function renderCompanies(list) {
  const container = document.getElementById('companiesGrid');
  if (!container) return;

  if (list.length === 0) {
    container.innerHTML = `<p style="grid-column: 1/-1; text-align: center; padding: 3rem;">No companies match your search term.</p>`;
    return;
  }

  container.innerHTML = list.map(c => `
    <div class="card company-card">
      <img src="${c.logoUrl || 'https://images.unsplash.com/photo-1486406146926-c627a92ad1ab?w=120'}" alt="${c.name}" class="company-card-logo">
      <h3 class="company-card-title">${c.name}</h3>
      <p class="company-card-industry"><i class="fas fa-briefcase"></i> ${c.industry}</p>
      <div style="margin-bottom: 1.25rem;">
        <span class="badge badge-primary">${c.activeJobCount || 1} Open Roles</span>
      </div>
      <p style="font-size: 0.82rem; color: var(--text-muted); margin-bottom: 1.25rem; display: -webkit-box; -webkit-line-clamp: 2; -webkit-box-orient: vertical; overflow: hidden;">
        ${c.description}
      </p>
      <div style="width: 100%; display: flex; flex-direction: column; gap: 0.5rem; margin-top: auto;">
        <a href="company-details.html?id=${c.id}" class="btn btn-primary btn-sm" style="width: 100%;">
          View Hiring Blueprint <i class="fas fa-arrow-right"></i>
        </a>
        <a href="practice.html?companyId=${c.id}" class="btn btn-secondary btn-sm" style="width: 100%;">
          <i class="fas fa-pencil-alt"></i> Practice Questions
        </a>
      </div>
    </div>
  `).join('');
}

function filterCompanies(query) {
  const q = query.toLowerCase();
  const filtered = allCompanies.filter(c =>
    c.name.toLowerCase().includes(q) ||
    c.industry.toLowerCase().includes(q) ||
    (c.description && c.description.toLowerCase().includes(q))
  );
  renderCompanies(filtered);
}
