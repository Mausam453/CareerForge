/**
 * CareerForge Preparation Hub Operations
 */

let allNotes = [
  {
    id: 1, categoryId: 1, categorySlug: "aptitude", topicName: "Time, Speed and Distance",
    summary: "Time, Speed and Distance forms the cornerstone of quantitative aptitude rounds in TCS, Infosys, and Cognizant.",
    keyFormulas: "1. Speed = Distance / Time\n2. Average Speed = Total Distance / Total Time\n3. If two equal distances covered at x and y: Avg Speed = (2xy) / (x + y)\n4. km/h to m/s: Multiply by 5/18\n5. Relative Speed: Same direction = (u - v); Opposite direction = (u + v)",
    exampleProblems: "Example 1:\nA train 150m long is running at 54 km/h. How long does it take to pass a pole?\nSolution:\nSpeed in m/s = 54 * (5/18) = 15 m/s.\nTime = Distance / Speed = 150 / 15 = 10 seconds.",
    interviewTips: "Watch out for unit mismatch between km/h and m/s! Convert everything to standard SI units before solving.",
    faq: "Q: What is the relative speed formula?\nA: For opposite direction = S1 + S2; For same direction = |S1 - S2|."
  },
  {
    id: 2, categoryId: 1, categorySlug: "aptitude", topicName: "Work, Wages and Pipes & Cisterns",
    summary: "Work done is inversely proportional to the time taken. If a person completes a job in N days, 1 day's work is 1/N.",
    keyFormulas: "1. If A takes X days and B takes Y days: (A+B) 1-day work = (1/X) + (1/Y)\n2. Total days for (A+B) together = (X * Y) / (X + Y)\n3. Work = Efficiency * Time",
    exampleProblems: "Example 1:\nA can do a piece of work in 10 days and B in 15 days. Working together, how many days will they take?\nSolution:\nTotal units of work = LCM(10, 15) = 30 units.\nA efficiency = 3 units/day, B efficiency = 2 units/day.\nTotal efficiency = 5 units/day.\nDays = 30 / 5 = 6 days.",
    interviewTips: "Always use the LCM Unit Method instead of fraction addition—it eliminates fractions and prevents arithmetic errors.",
    faq: "Q: How do negative work problems like leakages work?\nA: Treat inlet pipes as positive efficiency and outlet pipes as negative efficiency."
  },
  {
    id: 3, categoryId: 2, categorySlug: "dsa", topicName: "Arrays & Two-Pointer Patterns",
    summary: "Arrays store contiguous elements. Two-pointer patterns solve searching, sorting, and subarray optimization problems in linear time.",
    keyFormulas: "1. Two Pointers: Left=0, Right=N-1 for sorted arrays.\n2. Sliding Window: [start, end] with dynamic window resizing.\n3. Kadane's Algorithm: max_current = max(nums[i], max_current + nums[i]).",
    exampleProblems: "Two Sum Sorted Array:\nGiven sorted array [2, 7, 11, 15] and target=9.\nLeft=2, Right=15 (Sum=17 > 9 -> Move Right leftwards).\nLeft=2, Right=7 (Sum=9 == Target -> Return [0, 1]).",
    interviewTips: "Always state the Time and Space complexity before writing code. O(N) time with O(1) auxiliary space is the gold standard.",
    faq: "Q: When should I use Two Pointers vs HashMap?\nA: If the array is sorted, Two Pointers gives O(1) space. If unsorted, HashMap gives O(N) time with O(N) space."
  },
  {
    id: 4, categoryId: 3, categorySlug: "technical", topicName: "Core Java & OOPs Concepts",
    summary: "Object-Oriented Programming (OOP) is the foundation of modern enterprise software development.",
    keyFormulas: "4 Pillars of OOP:\n1. Encapsulation: Bundling data and methods with private fields and public getters/setters.\n2. Abstraction: Hiding internal implementation using Abstract classes & Interfaces.\n3. Inheritance: Reusability via 'extends' and 'implements'.\n4. Polymorphism: Method Overloading (Compile-time) & Method Overriding (Runtime).",
    exampleProblems: "Runtime Polymorphism Example:\nParent obj = new Child();\nobj.display(); // Calls Child display() at runtime dynamically.",
    interviewTips: "Explain real-world analogies: Car steering wheel is Abstraction; Bank account balance with deposit/withdraw methods is Encapsulation.",
    faq: "Q: Why does Java not support multiple inheritance with classes?\nA: To prevent the Diamond Problem of ambiguity. Java allows multiple inheritance through Interfaces."
  },
  {
    id: 5, categoryId: 4, categorySlug: "hr", topicName: "Master the 'Tell Me About Yourself' Question",
    summary: "The opening question sets the tone for your entire interview. Structure your answer using the Present-Past-Future Framework.",
    keyFormulas: "Present-Past-Future Formula:\n1. Present: Current degree, college, and core technical strengths.\n2. Past: Academic projects, internships, leadership roles, problem-solving stats.\n3. Future: Why this company and role excite you.",
    exampleProblems: "Sample Pitch:\n'Good morning. I am Aarav Sharma, currently in my final year of B.Tech CSE. I have a strong foundation in Java, Data Structures, and Web Development. Recently, I built a full-stack career portal and solved 300+ LeetCode problems. I am eager to contribute my engineering skills to your digital transformation team.'",
    interviewTips: "Keep your self-introduction between 60 to 90 seconds. Speak with confidence and avoid reciting your resume word-for-word.",
    faq: "Q: How long should your answer be?\nA: 60-90 seconds is optimal."
  }
];

let fallbackCategories = [
  { id: 1, name: "Aptitude Preparation", slug: "aptitude", icon: "fa-calculator", totalNotes: 4, completedNotes: 0 },
  { id: 2, name: "DSA Preparation", slug: "dsa", icon: "fa-code", totalNotes: 4, completedNotes: 0 },
  { id: 3, name: "Technical Interview Preparation", slug: "technical", icon: "fa-laptop-code", totalNotes: 4, completedNotes: 0 },
  { id: 4, name: "HR Interview Preparation", slug: "hr", icon: "fa-user-tie", totalNotes: 3, completedNotes: 0 }
];

let currentCategory = 'all';
let activeNote = null;

document.addEventListener('DOMContentLoaded', () => {
  const params = new URLSearchParams(window.location.search);
  const catParam = params.get('cat');
  if (catParam) {
    currentCategory = catParam.toLowerCase();
  }

  initTabs();
  
  // 1. Instant render
  renderCategories(fallbackCategories);
  renderNotes(allNotes);

  // 2. Live database sync
  loadCategories();
  loadNotes();

  document.getElementById('prepSearchInput')?.addEventListener('input', (e) => {
    filterNotes(e.target.value.trim());
  });

  document.getElementById('modalCompleteBtn')?.addEventListener('click', () => toggleModalNoteCompletion());
  document.getElementById('modalBookmarkBtn')?.addEventListener('click', () => toggleModalNoteBookmark());
  document.getElementById('modalPracticeBtn')?.addEventListener('click', () => {
    if (activeNote) {
      window.location.href = `practice.html?cat=${encodeURIComponent(activeNote.categorySlug)}&topic=${encodeURIComponent(activeNote.topicName)}`;
    }
  });
});

function initTabs() {
  const tabs = document.querySelectorAll('#categoryTabsNav .tab-btn');
  tabs.forEach(tab => {
    const tabCat = tab.dataset.cat;
    if (tabCat === currentCategory) {
      tabs.forEach(t => t.classList.remove('active'));
      tab.classList.add('active');
    }
    tab.addEventListener('click', () => {
      tabs.forEach(t => t.classList.remove('active'));
      tab.classList.add('active');
      currentCategory = tabCat;
      filterCategoryNotes();
    });
  });
}

function renderCategories(cats) {
  const container = document.getElementById('categoryStatsGrid');
  if (!container) return;

  container.innerHTML = cats.map(cat => {
    const total = cat.totalNotes || 4;
    const completed = cat.completedNotes || 0;
    const percent = total > 0 ? Math.round((completed / total) * 100) : 0;

    return `
      <div class="card" style="padding: 1.25rem; cursor: pointer;" onclick="selectCategory('${cat.slug}')">
        <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 0.75rem;">
          <div class="feature-icon" style="width: 42px; height: 42px; font-size: 1.2rem; margin-bottom: 0;">
            <i class="fas ${cat.icon || 'fa-book'}"></i>
          </div>
          <span class="badge ${percent === 100 ? 'badge-success' : 'badge-primary'}">${percent}% Done</span>
        </div>
        <h4 style="font-size: 1.05rem; margin-bottom: 0.25rem;">${cat.name}</h4>
        <p style="font-size: 0.8rem; color: var(--text-muted);">${completed} of ${total} topics completed</p>
        <div class="progress-bar-container">
          <div class="progress-bar-fill" style="width: ${percent}%;"></div>
        </div>
      </div>
    `;
  }).join('');
}

async function loadCategories() {
  try {
    const res = await API.get('/prep/categories');
    if (res.ok && Array.isArray(res.data) && res.data.length > 0) {
      renderCategories(res.data);
    }
  } catch (e) {
    console.log("Using cached category stats");
  }
}

function selectCategory(slug) {
  currentCategory = slug;
  const tabs = document.querySelectorAll('#categoryTabsNav .tab-btn');
  tabs.forEach(t => {
    if (t.dataset.cat === slug) t.classList.add('active');
    else t.classList.remove('active');
  });
  filterCategoryNotes();
}

function filterCategoryNotes() {
  if (currentCategory === 'all') {
    renderNotes(allNotes);
  } else {
    const filtered = allNotes.filter(n => n.categorySlug === currentCategory);
    renderNotes(filtered);
  }
}

async function loadNotes() {
  let url = '/prep/notes';
  if (currentCategory !== 'all') {
    url += `?category=${encodeURIComponent(currentCategory)}`;
  }

  try {
    const res = await API.get(url);
    if (res.ok && Array.isArray(res.data) && res.data.length > 0) {
      allNotes = res.data;
      filterCategoryNotes();
    }
  } catch (e) {
    console.log("Using cached notes data");
  }
}

function renderNotes(notes) {
  const container = document.getElementById('prepNotesGrid');
  const countText = document.getElementById('prepTopicCount');
  if (!container) return;

  if (countText) countText.innerText = `${notes.length} Study Guides`;

  if (notes.length === 0) {
    container.innerHTML = `<div class="card" style="grid-column: 1/-1; text-align: center; padding: 3rem;"><p>No revision modules found.</p></div>`;
    return;
  }

  container.innerHTML = notes.map(n => `
    <div class="card note-card" style="display: flex; flex-direction: column;">
      <div style="display: flex; justify-content: space-between; align-items: flex-start; margin-bottom: 0.75rem;">
        <span class="badge badge-primary">${n.categorySlug ? n.categorySlug.toUpperCase() : 'STUDY'}</span>
        <button class="btn btn-secondary btn-icon" onclick="toggleCardBookmark(${n.id}, this)" title="Bookmark Note">
          <i class="${n.bookmarked ? 'fas fa-bookmark' : 'far fa-bookmark'}" style="${n.bookmarked ? 'color: var(--primary);' : ''}"></i>
        </button>
      </div>
      <h3 style="font-size: 1.15rem; margin-bottom: 0.5rem; line-height: 1.4;">${n.topicName}</h3>
      <p style="font-size: 0.85rem; color: var(--text-muted); margin-bottom: 1.25rem; display: -webkit-box; -webkit-line-clamp: 2; -webkit-box-orient: vertical; overflow: hidden; flex: 1;">
        ${n.summary}
      </p>
      <div style="display: flex; gap: 0.5rem; margin-top: auto;">
        <button class="btn btn-primary btn-sm" onclick="openNoteModal(${n.id})" style="flex: 1;">
          Read Module <i class="fas fa-book-open"></i>
        </button>
        <a href="practice.html?cat=${n.categorySlug}" class="btn btn-secondary btn-sm" title="Practice MCQs">
          <i class="fas fa-tasks"></i>
        </a>
      </div>
    </div>
  `).join('');
}

function openNoteModal(noteId) {
  const note = allNotes.find(n => n.id === noteId);
  if (!note) return;

  activeNote = note;
  document.getElementById('modalNoteCategoryBadge').innerText = (note.categorySlug || 'PREP').toUpperCase();
  document.getElementById('modalNoteTitle').innerText = note.topicName;
  document.getElementById('modalNoteSummary').innerText = note.summary || '';
  document.getElementById('modalNoteKeyFormulas').innerText = note.keyFormulas || 'Standard guidelines and patterns.';
  document.getElementById('modalNoteExampleProblems').innerText = note.exampleProblems || 'Key problem walkthroughs.';
  document.getElementById('modalNoteInterviewTips').innerText = note.interviewTips || 'Focus on time management and clear verbal explanation.';
  document.getElementById('modalNoteFaq').innerText = note.faq || 'Key frequently asked placement questions.';

  openModal('noteReaderModal');
}

function toggleCardBookmark(noteId, btn) {
  const icon = btn.querySelector('i');
  if (icon.classList.contains('fas')) {
    icon.className = 'far fa-bookmark';
    icon.style.color = '';
    showToast('Bookmark removed.', 'info');
  } else {
    icon.className = 'fas fa-bookmark';
    icon.style.color = 'var(--primary)';
    showToast('Note bookmarked!', 'success');
  }

  const user = API.getUser();
  if (user) {
    API.post(`/prep/notes/${noteId}/bookmark`, {});
  }
}

function filterNotes(query) {
  const q = query.toLowerCase();
  const filtered = allNotes.filter(n =>
    (currentCategory === 'all' || n.categorySlug === currentCategory) &&
    (n.topicName.toLowerCase().includes(q) || (n.summary && n.summary.toLowerCase().includes(q)))
  );
  renderNotes(filtered);
}
