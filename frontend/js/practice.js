/**
 * CareerForge Practice & Quiz Runner Logic
 */

let quizQuestions = [
  {
    id: 1, categorySlug: "aptitude", topic: "Time, Speed & Distance", difficulty: "Easy",
    questionText: "A train 150 meters long is running at a speed of 54 km/h. How many seconds will it take to pass a telegraph post?",
    explanation: "Speed = 54 * (5/18) = 15 m/s. Time = Distance / Speed = 150 / 15 = 10 seconds.",
    options: [
      { optionLetter: "A", optionText: "8 seconds", isCorrect: false },
      { optionLetter: "B", optionText: "10 seconds", isCorrect: true },
      { optionLetter: "C", optionText: "12 seconds", isCorrect: false },
      { optionLetter: "D", optionText: "15 seconds", isCorrect: false }
    ]
  },
  {
    id: 2, categorySlug: "aptitude", topic: "Work & Wages", difficulty: "Easy",
    questionText: "A can complete a work in 12 days and B can complete the same work in 24 days. Working together, in how many days will they finish the work?",
    explanation: "Total work = LCM(12, 24) = 24 units. A's rate = 2 units/day, B's rate = 1 unit/day. Combined rate = 3 units/day. Days = 24 / 3 = 8 days.",
    options: [
      { optionLetter: "A", optionText: "6 days", isCorrect: false },
      { optionLetter: "B", optionText: "7 days", isCorrect: false },
      { optionLetter: "C", optionText: "8 days", isCorrect: true },
      { optionLetter: "D", optionText: "10 days", isCorrect: false }
    ]
  },
  {
    id: 3, categorySlug: "dsa", topic: "Arrays & Searching", difficulty: "Easy",
    questionText: "What is the average and worst-case time complexity of searching an element in a balanced Binary Search Tree (BST)?",
    explanation: "In a balanced BST with N nodes, the height is O(log N). Thus searching takes O(log N) in both average and worst cases.",
    options: [
      { optionLetter: "A", optionText: "O(1)", isCorrect: false },
      { optionLetter: "B", optionText: "O(log N)", isCorrect: true },
      { optionLetter: "C", optionText: "O(N)", isCorrect: false },
      { optionLetter: "D", optionText: "O(N log N)", isCorrect: false }
    ]
  },
  {
    id: 4, categorySlug: "technical", topic: "Core Java & OOPs", difficulty: "Medium",
    questionText: "Which of the following statements is TRUE regarding Java memory management?",
    explanation: "Objects are created in the Heap memory, while method call frames and primitive local variables reside on the Stack.",
    options: [
      { optionLetter: "A", optionText: "All objects and primitive local variables are stored in Stack", isCorrect: false },
      { optionLetter: "B", optionText: "Objects are allocated in Heap memory, while local reference variables live on Stack", isCorrect: true },
      { optionLetter: "C", optionText: "Garbage Collector explicitly deletes Stack frames", isCorrect: false },
      { optionLetter: "D", optionText: "Static variables are allocated anew for every class instance", isCorrect: false }
    ]
  },
  {
    id: 5, categorySlug: "hr", topic: "Behavioral & STAR", difficulty: "Easy",
    questionText: "What does the STAR framework stand for in behavioral interview evaluation?",
    explanation: "STAR stands for Situation, Task, Action, and Result — the structured method for answering behavioral interview questions.",
    options: [
      { optionLetter: "A", optionText: "Strategy, Target, Ability, Reward", isCorrect: false },
      { optionLetter: "B", optionText: "Situation, Task, Action, Result", isCorrect: true },
      { optionLetter: "C", optionText: "System, Technology, Architecture, Roadmap", isCorrect: false },
      { optionLetter: "D", optionText: "Skills, Teamwork, Attitude, Reliability", isCorrect: false }
    ]
  }
];

let currentIndex = 0;
let userAnswers = [];
let isSubmitted = false;

document.addEventListener('DOMContentLoaded', () => {
  initUrlParams();
  
  // 1. Instant render fallback questions
  renderCurrentQuestion();

  // 2. Load live questions
  loadQuestions();

  document.getElementById('startNewQuizBtn')?.addEventListener('click', () => {
    loadQuestions();
  });
});

function initUrlParams() {
  const params = new URLSearchParams(window.location.search);
  const cat = params.get('cat');
  const companyId = params.get('companyId');

  if (cat) {
    document.getElementById('practiceCategorySelect').value = cat.toLowerCase();
  } else if (companyId) {
    document.getElementById('practiceCategorySelect').value = 'company';
  }
}

async function loadQuestions() {
  const container = document.getElementById('quizContainer');
  const resultBox = document.getElementById('quizResultContainer');
  if (resultBox) resultBox.style.display = 'none';
  if (container) container.style.display = 'block';

  const params = new URLSearchParams(window.location.search);
  const catSelect = document.getElementById('practiceCategorySelect')?.value || 'all';
  const diffSelect = document.getElementById('practiceDifficultySelect')?.value || '';
  const companyId = params.get('companyId');

  let url = `/practice/questions?limit=15`;
  if (catSelect && catSelect !== 'all') url += `&category=${encodeURIComponent(catSelect)}`;
  if (diffSelect) url += `&difficulty=${encodeURIComponent(diffSelect)}`;
  if (companyId) url += `&companyId=${encodeURIComponent(companyId)}`;

  try {
    const res = await API.get(url);
    if (res.ok && Array.isArray(res.data) && res.data.length > 0) {
      quizQuestions = res.data;
      currentIndex = 0;
      userAnswers = [];
      renderCurrentQuestion();
    }
  } catch (e) {
    console.log("Using cached questions");
  }
}

function renderCurrentQuestion() {
  const container = document.getElementById('quizContainer');
  if (!container || quizQuestions.length === 0) return;

  const q = quizQuestions[currentIndex];
  isSubmitted = false;

  const currentSelected = userAnswers[currentIndex]?.selectedOption;

  container.innerHTML = `
    <div class="quiz-card">
      <div class="quiz-meta-bar">
        <div style="display: flex; gap: 0.5rem; align-items: center;">
          <span class="badge badge-primary">${(q.categorySlug || 'TEST').toUpperCase()}</span>
          <span class="badge ${q.difficulty === 'Easy' ? 'badge-success' : q.difficulty === 'Medium' ? 'badge-warning' : 'badge-danger'}">${q.difficulty}</span>
          ${q.topic ? `<span class="badge badge-neutral">${q.topic}</span>` : ''}
        </div>
        <div class="quiz-counter">
          Question ${currentIndex + 1} of ${quizQuestions.length}
        </div>
      </div>

      <h3 class="quiz-question-text">${q.questionText}</h3>

      <div class="quiz-options-list">
        ${q.options.map(opt => `
          <button class="option-btn ${currentSelected === opt.optionLetter ? 'selected' : ''}" onclick="selectOption('${opt.optionLetter}', this)">
            <span class="option-letter">${opt.optionLetter}</span>
            <span>${opt.optionText}</span>
          </button>
        `).join('')}
      </div>

      <div class="explanation-box" id="explanationBox" style="display: none;">
        <h4 style="color: var(--primary); margin-bottom: 0.35rem;"><i class="fas fa-lightbulb"></i> Explanation:</h4>
        <p style="font-size: 0.9rem; color: var(--text-muted); line-height: 1.6;">${q.explanation || 'Review the topic fundamentals to understand the optimal approach.'}</p>
      </div>

      <div class="quiz-nav-footer">
        <button class="btn btn-secondary" onclick="prevQuestion()" ${currentIndex === 0 ? 'disabled' : ''}>
          <i class="fas fa-arrow-left"></i> Previous
        </button>

        <div style="display: flex; gap: 0.5rem;">
          <button class="btn btn-warning" id="checkAnswerBtn" onclick="submitSingleAnswer()">
            <i class="fas fa-check"></i> Check Answer
          </button>
          <button class="btn btn-primary" id="nextQuestionBtn" onclick="nextQuestion()">
            ${currentIndex === quizQuestions.length - 1 ? 'Finish Quiz <i class="fas fa-flag-checkered"></i>' : 'Next <i class="fas fa-arrow-right"></i>'}
          </button>
        </div>
      </div>
    </div>
  `;
}

function selectOption(letter, btn) {
  if (isSubmitted) return;

  const buttons = document.querySelectorAll('.option-btn');
  buttons.forEach(b => b.classList.remove('selected'));
  btn.classList.add('selected');

  userAnswers[currentIndex] = {
    questionId: quizQuestions[currentIndex].id,
    selectedOption: letter
  };
}

function submitSingleAnswer() {
  const currentAnswer = userAnswers[currentIndex];
  if (!currentAnswer || !currentAnswer.selectedOption) {
    showToast('Please select an option before checking the answer.', 'error');
    return;
  }

  isSubmitted = true;
  const q = quizQuestions[currentIndex];
  const correctOpt = q.options.find(o => o.isCorrect)?.optionLetter;

  const buttons = document.querySelectorAll('.option-btn');
  buttons.forEach(btn => {
    btn.disabled = true;
    const letter = btn.querySelector('.option-letter').innerText.trim();
    if (letter === correctOpt) {
      btn.classList.add('correct');
    } else if (letter === currentAnswer.selectedOption) {
      btn.classList.add('incorrect');
    }
  });

  const expBox = document.getElementById('explanationBox');
  if (expBox) expBox.style.display = 'block';

  document.getElementById('checkAnswerBtn').style.display = 'none';
}

function prevQuestion() {
  if (currentIndex > 0) {
    currentIndex--;
    renderCurrentQuestion();
  }
}

function nextQuestion() {
  if (currentIndex < quizQuestions.length - 1) {
    currentIndex++;
    renderCurrentQuestion();
  } else {
    finishQuiz();
  }
}

function finishQuiz() {
  const container = document.getElementById('quizContainer');
  const resultBox = document.getElementById('quizResultContainer');
  if (container) container.style.display = 'none';
  if (resultBox) resultBox.style.display = 'block';

  let correctCount = 0;
  quizQuestions.forEach((q, idx) => {
    const userOpt = userAnswers[idx]?.selectedOption;
    const rightOpt = q.options.find(o => o.isCorrect)?.optionLetter;
    if (userOpt && userOpt === rightOpt) {
      correctCount++;
    }
  });

  const total = quizQuestions.length;
  const pct = Math.round((correctCount / total) * 100);
  const isPassed = pct >= 60;

  resultBox.innerHTML = `
    <div class="quiz-card" style="text-align: center; padding: 3rem 2rem;">
      <div style="font-size: 3.5rem; color: ${isPassed ? 'var(--success)' : 'var(--warning)'}; margin-bottom: 1rem;">
        <i class="${isPassed ? 'fas fa-trophy' : 'fas fa-medal'}"></i>
      </div>
      <h2 style="font-size: 2.2rem; margin-bottom: 0.5rem;">Quiz Completed!</h2>
      <p style="color: var(--text-muted); margin-bottom: 2rem;">${isPassed ? 'Great performance! You are well-prepared for this section.' : 'Good effort! Review the study notes to strengthen your placement foundation.'}</p>

      <div style="display: flex; justify-content: center; gap: 2.5rem; margin-bottom: 2.5rem; flex-wrap: wrap;">
        <div>
          <h1 style="font-size: 2.75rem; color: var(--primary);">${pct}%</h1>
          <span style="font-size: 0.9rem; color: var(--text-muted); font-weight: 600;">Final Score</span>
        </div>
        <div>
          <h1 style="font-size: 2.75rem; color: var(--success);">${correctCount}</h1>
          <span style="font-size: 0.9rem; color: var(--text-muted); font-weight: 600;">Correct Answers</span>
        </div>
        <div>
          <h1 style="font-size: 2.75rem; color: var(--danger);">${total - correctCount}</h1>
          <span style="font-size: 0.9rem; color: var(--text-muted); font-weight: 600;">Incorrect Answers</span>
        </div>
      </div>

      <div style="display: flex; justify-content: center; gap: 1rem; flex-wrap: wrap;">
        <button class="btn btn-primary btn-lg" onclick="loadQuestions()">
          <i class="fas fa-redo"></i> Retake Quiz
        </button>
        <a href="preparation.html" class="btn btn-secondary btn-lg">
          <i class="fas fa-book-open"></i> Read Study Notes
        </a>
      </div>
    </div>
  `;

  const user = API.getUser();
  if (user) {
    API.post('/practice/submit', {
      categorySlug: document.getElementById('practiceCategorySelect')?.value || 'general',
      answers: quizQuestions.map((q, idx) => ({
        questionId: q.id,
        selectedOption: userAnswers[idx]?.selectedOption || 'NONE'
      }))
    });
  }
}
