/**
 * CareerForge Company Details Logic
 */

const fallbackCompanyData = {
  1: {
    id: 1, name: "Tata Consultancy Services (TCS)",
    industry: "IT Services & Consulting", headquarters: "Mumbai, India",
    logoUrl: "https://images.unsplash.com/photo-1516321318423-f06f85e504b3?w=120&h=120&fit=crop&q=80",
    description: "TCS is a global leader in IT services, digital and business solutions partnering with clients to simplify, strengthen and transform their businesses.",
    website: "https://www.tcs.com", careersUrl: "https://www.tcs.com/careers",
    hiringProcess: [
      { roundNumber: 1, roundName: "TCS NQT / Online Assessment", roundType: "ONLINE_TEST", description: "Numerical Ability, Verbal Ability, Reasoning Ability, Advanced Quantitative & Advanced Coding (2 Questions in C/C++/Java/Python)." },
      { roundNumber: 2, roundName: "Technical Interview", roundType: "TECHNICAL_INTERVIEW", description: "Core Java/Python, OOPs Concepts, DBMS/SQL Queries, Data Structures (Arrays, Strings, Linked Lists) and Final Year Project." },
      { roundNumber: 3, roundName: "Managerial & HR Interview", roundType: "HR_INTERVIEW", description: "Situational questions, adaptability, relocation willingness, communication clarity, and career goals." }
    ],
    examPatterns: [
      { sectionName: "Numerical Ability", questionCount: 20, durationMinutes: 25, negativeMarking: "No Negative Marking", syllabusTopics: "Time & Work, Speed Distance, Profit Loss, Percentages, Ratio, Number System" },
      { sectionName: "Verbal Ability", questionCount: 25, durationMinutes: 25, negativeMarking: "No Negative Marking", syllabusTopics: "Reading Comprehension, Sentence Completion, Error Spotting, Para Jumbles" },
      { sectionName: "Reasoning Ability", questionCount: 20, durationMinutes: 25, negativeMarking: "No Negative Marking", syllabusTopics: "Data Sufficiency, Blood Relations, Coding Decoding, Syllogisms, Seating Arrangement" },
      { sectionName: "Advanced Coding Round", questionCount: 2, durationMinutes: 45, negativeMarking: "No Negative Marking", syllabusTopics: "Array Manipulation, String Algorithms, Matrix Transformations, Recursion" }
    ],
    eligibilityCriteria: [
      { criteriaKey: "Degree & Branches", criteriaValue: "B.Tech / B.E / M.Tech / MCA (All engineering disciplines)" },
      { criteriaKey: "Academic Percentage", criteriaValue: "60% or 6.0 CGPA throughout 10th, 12th, Diploma & Graduation" },
      { criteriaKey: "Active Backlogs", criteriaValue: "Zero active backlogs allowed at the time of appearing" },
      { criteriaKey: "Academic Gap", criteriaValue: "Overall academic gap allowed up to 2 years with valid reasons" }
    ]
  },
  2: {
    id: 2, name: "Infosys",
    industry: "Information Technology", headquarters: "Bengaluru, India",
    logoUrl: "https://images.unsplash.com/photo-1486406146926-c627a92ad1ab?w=120&h=120&fit=crop&q=80",
    description: "Infosys is a global leader in next-generation digital services and consulting, enabling clients across 50+ countries.",
    website: "https://www.infosys.com", careersUrl: "https://www.infosys.com/careers",
    hiringProcess: [
      { roundNumber: 1, roundName: "Infosys Online Assessment", roundType: "ONLINE_TEST", description: "Reasoning Ability, Technical Ability (Mathematical), Verbal Ability, Pseudocode, and Puzzle Solving." },
      { roundNumber: 2, roundName: "Technical & HR Interview", roundType: "TECHNICAL_INTERVIEW", description: "Discussion on projects, Java / Python fundamentals, DBMS & SQL, problem-solving mindset, and cultural fit." }
    ],
    examPatterns: [
      { sectionName: "Reasoning Ability", questionCount: 15, durationMinutes: 25, negativeMarking: "No Negative Marking", syllabusTopics: "Data Interpretation, Syllogisms, Seating Arrangement, Visual Reasoning" },
      { sectionName: "Technical Ability (Maths)", questionCount: 10, durationMinutes: 35, negativeMarking: "No Negative Marking", syllabusTopics: "Permutations, Probability, Logarithms, Series, Geometry" },
      { sectionName: "Pseudocode & Code Debugging", questionCount: 5, durationMinutes: 10, negativeMarking: "No Negative Marking", syllabusTopics: "C / C++ / Java execution trace, loops, condition blocks" }
    ],
    eligibilityCriteria: [
      { criteriaKey: "Academic Criteria", criteriaValue: "65% or 6.5 CGPA in Graduation and 60% in 10th & 12th" },
      { criteriaKey: "Eligible Streams", criteriaValue: "B.E. / B.Tech / M.E. / M.Tech / MCA / M.Sc" }
    ]
  }
};

document.addEventListener('DOMContentLoaded', () => {
  const params = new URLSearchParams(window.location.search);
  const companyId = parseInt(params.get('id') || '1');

  // 1. Instant render fallback
  const fallback = fallbackCompanyData[companyId] || fallbackCompanyData[1];
  renderCompany(fallback);

  // 2. Fetch live data
  loadCompany(companyId);
});

async function loadCompany(id) {
  try {
    const res = await API.get(`/companies/${id}`);
    if (res.ok && res.data) {
      renderCompany(res.data);
    }
  } catch (e) {
    console.log("Using cached company data");
  }
}

function renderCompany(company) {
  document.getElementById('companyName').innerText = company.name;
  document.getElementById('companyMeta').innerText = `${company.industry} • Headquarters: ${company.headquarters || 'Global'}`;
  document.getElementById('companyLogo').src = company.logoUrl || 'https://images.unsplash.com/photo-1486406146926-c627a92ad1ab?w=120';
  document.getElementById('companyDescription').innerText = company.description || 'Global technology enterprise pioneering digital transformation across diverse client sectors.';

  if (company.website) {
    document.getElementById('companyWebsiteLink').href = company.website;
  }
  if (company.careersUrl) {
    document.getElementById('companyCareersLink').href = company.careersUrl;
  }

  document.getElementById('prepareCompanyBtn').href = `practice.html?companyId=${company.id}`;

  // 1. Render Hiring Process Rounds
  const roundsContainer = document.getElementById('hiringRoundsContainer');
  const rounds = company.hiringProcess || [];
  document.getElementById('roundsCountBadge').innerText = `${rounds.length} Rounds`;

  if (rounds.length > 0) {
    roundsContainer.innerHTML = rounds.map(r => `
      <div class="round-step">
        <div class="round-bubble">${r.roundNumber}</div>
        <div style="flex: 1;">
          <div style="display: flex; gap: 0.5rem; align-items: center; margin-bottom: 0.35rem;">
            <h4 style="font-size: 1.1rem; color: var(--text-main); margin: 0;">${r.roundName}</h4>
            <span class="badge badge-primary">${r.roundType}</span>
          </div>
          <p style="color: var(--text-muted); font-size: 0.9rem; line-height: 1.7;">
            ${r.description}
          </p>
        </div>
      </div>
    `).join('');
  }

  // 2. Render Exam Pattern
  const examTable = document.getElementById('examPatternTableBody');
  const patterns = company.examPatterns || [];
  if (patterns.length > 0) {
    examTable.innerHTML = patterns.map(p => `
      <tr>
        <td><strong>${p.sectionName}</strong></td>
        <td>${p.questionCount} Questions</td>
        <td>${p.durationMinutes} Minutes</td>
        <td><span class="badge badge-neutral">${p.negativeMarking}</span></td>
        <td style="font-size: 0.85rem; color: var(--text-muted);">${p.syllabusTopics}</td>
      </tr>
    `).join('');
  }

  // 3. Render Eligibility Criteria
  const eligContainer = document.getElementById('eligibilityCriteriaGrid');
  const criteria = company.eligibilityCriteria || [];
  if (criteria.length > 0) {
    eligContainer.innerHTML = criteria.map(c => `
      <div class="card" style="padding: 1.25rem;">
        <h4 style="font-size: 0.95rem; color: var(--text-muted); margin-bottom: 0.25rem;">${c.criteriaKey}</h4>
        <p style="font-size: 1.05rem; font-weight: 700; color: var(--text-main); margin: 0;">${c.criteriaValue}</p>
      </div>
    `).join('');
  }
}
