/**
 * CareerForge DSA Sheet Operations
 */

let dsaTopics = [
  { id: 1, name: "Arrays" },
  { id: 2, name: "Strings" },
  { id: 3, name: "Linked List" },
  { id: 4, name: "Stack & Queues" },
  { id: 5, name: "Searching & Sorting" },
  { id: 6, name: "Recursion & Backtracking" },
  { id: 7, name: "Binary Trees" },
  { id: 8, name: "Binary Search Trees (BST)" },
  { id: 9, name: "Greedy Algorithms" },
  { id: 10, name: "Dynamic Programming" },
  { id: 11, name: "Graph Algorithms" },
  { id: 12, name: "Heaps & Priority Queues" },
  { id: 13, name: "Trie (Prefix Tree)" },
  { id: 14, name: "Bit Manipulation" },
  { id: 15, name: "Sliding Window & Two Pointers" },
  { id: 16, name: "System Design Basics" },
  { id: 17, name: "Math & Number Theory" },
  { id: 18, name: "Placement Mock Coding" }
];

let dsaProblems = [
  { id: 1, topicId: 1, topicName: "Arrays", title: "Two Sum", difficulty: "Easy", companyTags: "TCS, Infosys, Amazon, Google", problemUrl: "https://leetcode.com/problems/two-sum/", description: "Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.", solutionApproach: "Use a HashMap to store (value -> index). For each element x, check if target - x exists in the map in O(1) time. Overall O(N) time and O(N) space.", status: "NOT_STARTED" },
  { id: 2, topicId: 1, topicName: "Arrays", title: "Maximum Subarray (Kadane's Algorithm)", difficulty: "Medium", companyTags: "Infosys, Wipro, Microsoft, Amazon", problemUrl: "https://leetcode.com/problems/maximum-subarray/", description: "Given an integer array nums, find the subarray with the largest sum, and return its sum.", solutionApproach: "Iterate through array maintaining current_sum and max_sum. current_sum = max(nums[i], current_sum + nums[i]). Update max_sum. Runs in O(N) time and O(1) space.", status: "NOT_STARTED" },
  { id: 3, topicId: 1, topicName: "Arrays", title: "Best Time to Buy and Sell Stock", difficulty: "Easy", companyTags: "TCS, Cognizant, Amazon, Goldman Sachs", problemUrl: "https://leetcode.com/problems/best-time-to-buy-and-sell-stock/", description: "Find maximum profit you can achieve from buying and selling a single stock on different days.", solutionApproach: "Track minimum buying price seen so far. At each day, calculate profit = price[i] - min_price and update max_profit. O(N) time, O(1) space.", status: "NOT_STARTED" },
  { id: 4, topicId: 1, topicName: "Arrays", title: "Contains Duplicate", difficulty: "Easy", companyTags: "Accenture, TCS, Adobe", problemUrl: "https://leetcode.com/problems/contains-duplicate/", description: "Given an integer array nums, return true if any value appears at least twice in the array.", solutionApproach: "Insert elements into a HashSet. If an element already exists, return true immediately. O(N) time and O(N) space.", status: "NOT_STARTED" },
  { id: 5, topicId: 1, topicName: "Arrays", title: "Merge Intervals", difficulty: "Medium", companyTags: "Google, Microsoft, Infosys Power Programmer", problemUrl: "https://leetcode.com/problems/merge-intervals/", description: "Given an array of intervals where intervals[i] = [start_i, end_i], merge all overlapping intervals.", solutionApproach: "Sort intervals by start time. Iterate through sorted intervals; if current starts before previous ends, merge by updating end time to max(prev.end, curr.end). O(N log N) time.", status: "NOT_STARTED" },
  { id: 6, topicId: 2, topicName: "Strings", title: "Valid Anagram", difficulty: "Easy", companyTags: "TCS, Capgemini, Amazon", problemUrl: "https://leetcode.com/problems/valid-anagram/", description: "Given two strings s and t, return true if t is an anagram of s, and false otherwise.", solutionApproach: "Use a frequency array of size 26. Increment count for chars in s and decrement for chars in t. Check if all counts return zero. O(N) time and O(1) space.", status: "NOT_STARTED" },
  { id: 7, topicId: 2, topicName: "Strings", title: "Valid Palindrome", difficulty: "Easy", companyTags: "Accenture, Cognizant, Microsoft", problemUrl: "https://leetcode.com/problems/valid-palindrome/", description: "A phrase is a palindrome if, after converting all uppercase letters into lowercase and removing non-alphanumeric characters, it reads the same forward and backward.", solutionApproach: "Two-pointer approach from both ends. Skip non-alphanumeric characters. Compare lowercase characters. O(N) time, O(1) space.", status: "NOT_STARTED" },
  { id: 8, topicId: 2, topicName: "Strings", title: "Longest Substring Without Repeating Characters", difficulty: "Medium", companyTags: "Infosys, Wipro, Amazon, Uber", problemUrl: "https://leetcode.com/problems/longest-substring-without-repeating-characters/", description: "Given a string s, find the length of the longest substring without duplicate characters.", solutionApproach: "Sliding window with HashMap tracking last seen index of each char. When a duplicate is encountered inside the current window, move left pointer to prev_index + 1. O(N) time.", status: "NOT_STARTED" },
  { id: 9, topicId: 2, topicName: "Strings", title: "Longest Palindromic Substring", difficulty: "Medium", companyTags: "Deloitte, TCS Digital, Amazon", problemUrl: "https://leetcode.com/problems/longest-palindromic-substring/", description: "Given a string s, return the longest palindromic substring in s.", solutionApproach: "Expand around center for each index (both odd and even length centers). Track and update max length substring. O(N^2) time, O(1) space.", status: "NOT_STARTED" },
  { id: 10, topicId: 3, topicName: "Linked List", title: "Reverse Linked List", difficulty: "Easy", companyTags: "TCS, Infosys, Wipro, Microsoft", problemUrl: "https://leetcode.com/problems/reverse-linked-list/", description: "Given the head of a singly linked list, reverse the list, and return the reversed list.", solutionApproach: "Iterative 3-pointer technique (prev, curr, next). Point curr.next to prev and advance pointers. O(N) time, O(1) space.", status: "NOT_STARTED" },
  { id: 11, topicId: 3, topicName: "Linked List", title: "Detect Cycle in Linked List", difficulty: "Easy", companyTags: "Cognizant, Capgemini, Amazon", problemUrl: "https://leetcode.com/problems/linked-list-cycle/", description: "Given head, the head of a linked list, determine if the linked list has a cycle in it.", solutionApproach: "Floyd's Tortoise and Hare algorithm with slow and fast pointers. If slow == fast, cycle exists. O(N) time, O(1) space.", status: "NOT_STARTED" },
  { id: 12, topicId: 3, topicName: "Linked List", title: "Merge Two Sorted Lists", difficulty: "Easy", companyTags: "Accenture, TCS, Google", problemUrl: "https://leetcode.com/problems/merge-two-sorted-lists/", description: "Merge the two sorted lists into one sorted list by splicing together the nodes of the first two lists.", solutionApproach: "Use a dummy head node. Compare node values from l1 and l2, appending smaller node to merged list until one list is exhausted. O(N + M) time.", status: "NOT_STARTED" },
  { id: 13, topicId: 4, topicName: "Stack & Queues", title: "Valid Parentheses", difficulty: "Easy", companyTags: "TCS, Infosys, Amazon, Meta", problemUrl: "https://leetcode.com/problems/valid-parentheses/", description: "Given a string s containing just the characters '(', ')', '{', '}', '[' and ']', determine if the input string is valid.", solutionApproach: "Push opening brackets onto stack. For closing bracket, check if top matches corresponding opening bracket. Stack must be empty at end. O(N) time and space.", status: "NOT_STARTED" },
  { id: 14, topicId: 4, topicName: "Stack & Queues", title: "Min Stack Implementation", difficulty: "Medium", companyTags: "Infosys DSE, Deloitte, Bloomberg", problemUrl: "https://leetcode.com/problems/min-stack/", description: "Design a stack that supports push, pop, top, and retrieving the minimum element in constant time.", solutionApproach: "Use two stacks or store pairs of (val, current_min) in a single stack. All operations run in O(1) time.", status: "NOT_STARTED" },
  { id: 15, topicId: 5, topicName: "Searching & Sorting", title: "Binary Search", difficulty: "Easy", companyTags: "TCS, Wipro, Cognizant", problemUrl: "https://leetcode.com/problems/binary-search/", description: "Given an array of integers nums which is sorted in ascending order, and an integer target, search target in nums.", solutionApproach: "Set low=0, high=n-1. Mid = low + (high-low)/2. Halve the search space based on comparison. O(log N) time.", status: "NOT_STARTED" },
  { id: 16, topicId: 5, topicName: "Searching & Sorting", title: "Search in Rotated Sorted Array", difficulty: "Medium", companyTags: "Infosys Power Programmer, Microsoft, Google", problemUrl: "https://leetcode.com/problems/search-in-rotated-sorted-array/", description: "Given the array nums after the possible rotation and an integer target, return the index of target if it is in nums.", solutionApproach: "Modified binary search. Identify which half (left or right) is strictly sorted, then determine if target lies in that sorted range. O(log N) time.", status: "NOT_STARTED" },
  { id: 17, topicId: 6, topicName: "Recursion & Backtracking", title: "Subsets (Power Set)", difficulty: "Medium", companyTags: "Accenture, TCS Digital, Amazon", problemUrl: "https://leetcode.com/problems/subsets/", description: "Given an integer array nums of unique elements, return all possible subsets (the power set).", solutionApproach: "Backtracking recursion: at each element, choose to include or exclude it, or loop from current index. Generates 2^N subsets in O(N * 2^N) time.", status: "NOT_STARTED" },
  { id: 18, topicId: 7, topicName: "Binary Trees", title: "Maximum Depth of Binary Tree", difficulty: "Easy", companyTags: "TCS, Capgemini, Microsoft", problemUrl: "https://leetcode.com/problems/maximum-depth-of-binary-tree/", description: "Given the root of a binary tree, return its maximum depth.", solutionApproach: "Recursive DFS: depth = 1 + max(maxDepth(root.left), maxDepth(root.right)). Base case root==null returns 0. O(N) time.", status: "NOT_STARTED" },
  { id: 19, topicId: 7, topicName: "Binary Trees", title: "Level Order Traversal (BFS)", difficulty: "Medium", companyTags: "Infosys, Wipro, Amazon, Meta", problemUrl: "https://leetcode.com/problems/binary-tree-level-order-traversal/", description: "Given the root of a binary tree, return the level order traversal of its nodes values.", solutionApproach: "Use a Queue for BFS. Iterate level-by-level using queue size at start of each loop. O(N) time and O(N) space.", status: "NOT_STARTED" },
  { id: 20, topicId: 10, topicName: "Dynamic Programming", title: "Climbing Stairs", difficulty: "Easy", companyTags: "TCS, Infosys, Amazon, Apple", problemUrl: "https://leetcode.com/problems/climbing-stairs/", description: "You are climbing a staircase. It takes n steps to reach the top. Each time you can climb 1 or 2 steps. How many distinct ways can you climb to the top?", solutionApproach: "Fibonacci pattern: dp[i] = dp[i-1] + dp[i-2]. Can be optimized to O(1) space with two variables. O(N) time.", status: "NOT_STARTED" },
  { id: 21, topicId: 10, topicName: "Dynamic Programming", title: "Coin Change (Minimum Coins)", difficulty: "Medium", companyTags: "Infosys Power Programmer, TCS Digital, Amazon", problemUrl: "https://leetcode.com/problems/coin-change/", description: "Return the fewest number of coins that you need to make up that amount. If that amount of money cannot be made up, return -1.", solutionApproach: "1D DP array of size amount+1 initialized to infinity. dp[i] = min(dp[i], 1 + dp[i - coin]) for all coins <= i. O(amount * n) time.", status: "NOT_STARTED" },
  { id: 22, topicId: 11, topicName: "Graph Algorithms", title: "Number of Islands", difficulty: "Medium", companyTags: "Amazon, Google, Microsoft, Infosys", problemUrl: "https://leetcode.com/problems/number-of-islands/", description: "Given an m x n 2D binary grid grid which represents a map of '1's (land) and '0's (water), return the number of islands.", solutionApproach: "Traverse grid. Whenever '1' is found, increment count and trigger DFS/BFS to sink all connected '1's to '0' (visited). O(M * N) time.", status: "NOT_STARTED" }
];

document.addEventListener('DOMContentLoaded', () => {
  // 1. Render immediately so page is never empty
  updateProgressBanner();
  renderTopicsAndProblems(dsaProblems);

  // 2. Fetch live data from backend
  loadDsaData();

  document.getElementById('dsaSearchInput')?.addEventListener('input', () => filterProblems());
  document.getElementById('dsaDifficultyFilter')?.addEventListener('change', () => filterProblems());
  document.getElementById('dsaStatusFilter')?.addEventListener('change', () => filterProblems());
  document.getElementById('dsaResetBtn')?.addEventListener('click', () => {
    document.getElementById('dsaSearchInput').value = '';
    document.getElementById('dsaDifficultyFilter').value = '';
    document.getElementById('dsaStatusFilter').value = '';
    filterProblems();
  });
});

async function loadDsaData() {
  try {
    const [topicRes, probRes] = await Promise.all([
      API.get('/dsa/topics'),
      API.get('/dsa/problems')
    ]);

    if (topicRes.ok && Array.isArray(topicRes.data) && topicRes.data.length > 0) {
      dsaTopics = topicRes.data;
    }
    if (probRes.ok && Array.isArray(probRes.data) && probRes.data.length > 0) {
      dsaProblems = probRes.data;
    }

    updateProgressBanner();
    renderTopicsAndProblems(dsaProblems);
  } catch (e) {
    console.log("Using cached DSA data:", e);
    updateProgressBanner();
    renderTopicsAndProblems(dsaProblems);
  }
}

function updateProgressBanner() {
  const total = dsaProblems.length;
  const solved = dsaProblems.filter(p => p.status === 'SOLVED').length;
  const percent = total > 0 ? Math.round((solved / total) * 100) : 0;

  const easy = dsaProblems.filter(p => p.status === 'SOLVED' && p.difficulty === 'Easy').length;
  const med = dsaProblems.filter(p => p.status === 'SOLVED' && p.difficulty === 'Medium').length;
  const hard = dsaProblems.filter(p => p.status === 'SOLVED' && p.difficulty === 'Hard').length;

  const progText = document.getElementById('dsaProgressText');
  const progFill = document.getElementById('dsaProgressBarFill');
  if (progText) progText.innerText = `${solved} / ${total} Solved (${percent}%)`;
  if (progFill) progFill.style.width = `${percent}%`;

  const easyElem = document.getElementById('easyCount');
  const medElem = document.getElementById('medCount');
  const hardElem = document.getElementById('hardCount');
  if (easyElem) easyElem.innerText = easy;
  if (medElem) medElem.innerText = med;
  if (hardElem) hardElem.innerText = hard;
}

function renderTopicsAndProblems(problems) {
  const container = document.getElementById('dsaTopicContainer');
  if (!container) return;

  if (problems.length === 0) {
    container.innerHTML = `<div class="card" style="text-align: center; padding: 3rem;"><p>No problems found matching your criteria.</p></div>`;
    return;
  }

  // Group problems by topic
  const grouped = {};
  dsaTopics.forEach(t => {
    grouped[t.id] = { topic: t, problems: [] };
  });

  problems.forEach(p => {
    if (!grouped[p.topicId]) {
      grouped[p.topicId] = { topic: { id: p.topicId, name: p.topicName || 'General' }, problems: [] };
    }
    grouped[p.topicId].problems.push(p);
  });

  container.innerHTML = Object.values(grouped).filter(g => g.problems.length > 0).map(g => {
    const t = g.topic;
    const plist = g.problems;
    const tSolved = plist.filter(p => p.status === 'SOLVED').length;
    const tPercent = plist.length > 0 ? Math.round((tSolved / plist.length) * 100) : 0;

    return `
      <div class="topic-accordion">
        <div class="topic-header open" onclick="toggleAccordion(this)">
          <div style="display: flex; align-items: center; gap: 1rem;">
            <i class="fas fa-chevron-down" style="color: var(--text-light); transition: transform 0.2s;"></i>
            <h3 style="font-size: 1.15rem; margin: 0; font-weight: 700;">${t.name}</h3>
            <span class="badge badge-neutral" style="font-size: 0.8rem;">${plist.length} Problems</span>
          </div>
          <div style="display: flex; align-items: center; gap: 1rem;">
            <span style="font-size: 0.85rem; font-weight: 600; color: ${tPercent === 100 ? 'var(--success)' : 'var(--text-muted)'};">
              ${tSolved} / ${plist.length} Solved (${tPercent}%)
            </span>
          </div>
        </div>

        <div class="topic-body open" style="display: block;">
          <div class="table-responsive" style="border: none; border-radius: 0;">
            <table class="table" style="width: 100%; border-collapse: collapse;">
              <thead>
                <tr style="background: #f8fafc; border-bottom: 2px solid #e2e8f0; text-align: left;">
                  <th style="width: 130px; padding: 0.85rem 1rem;">Status</th>
                  <th style="padding: 0.85rem 1rem;">Problem Name</th>
                  <th style="width: 110px; padding: 0.85rem 1rem;">Difficulty</th>
                  <th style="padding: 0.85rem 1rem;">Company Tags</th>
                  <th style="width: 130px; text-align: right; padding: 0.85rem 1rem;">Action</th>
                </tr>
              </thead>
              <tbody>
                ${plist.map(p => `
                  <tr style="border-bottom: 1px solid #f1f5f9;">
                    <td style="padding: 0.85rem 1rem;">
                      <select class="status-select" onchange="changeProblemStatus(${p.id}, this.value, this)" style="
                        ${p.status === 'SOLVED' ? 'background: #dcfce7; color: #166534; border-color: #86efac;' :
                          p.status === 'IN_PROGRESS' ? 'background: #e0e7ff; color: #3730a3; border-color: #a5b4fc;' :
                          'background: #f1f5f9; color: #64748b; border-color: #cbd5e1;'}">
                        <option value="NOT_STARTED" ${p.status === 'NOT_STARTED' ? 'selected' : ''}>○ Todo</option>
                        <option value="IN_PROGRESS" ${p.status === 'IN_PROGRESS' ? 'selected' : ''}>◐ Progress</option>
                        <option value="SOLVED" ${p.status === 'SOLVED' ? 'selected' : ''}>● Solved</option>
                      </select>
                    </td>
                    <td style="padding: 0.85rem 1rem;">
                      <a href="javascript:void(0)" onclick="openApproachModal(${p.id})" style="font-weight: 600; color: #0f172a; display: inline-flex; align-items: center; gap: 0.4rem; text-decoration: none;">
                        ${p.title} <i class="fas fa-info-circle" style="font-size: 0.85rem; color: #4f46e5;"></i>
                      </a>
                    </td>
                    <td style="padding: 0.85rem 1rem;">
                      <span class="badge ${p.difficulty === 'Easy' ? 'badge-success' : p.difficulty === 'Medium' ? 'badge-warning' : 'badge-danger'}">${p.difficulty}</span>
                    </td>
                    <td style="padding: 0.85rem 1rem;">
                      ${p.companyTags ? p.companyTags.split(',').slice(0, 3).map(c => `<span class="badge badge-neutral" style="font-size: 0.72rem; margin-right: 0.25rem;">${c.trim()}</span>`).join('') : '-'}
                    </td>
                    <td style="text-align: right; padding: 0.85rem 1rem;">
                      <a href="${p.problemUrl || '#'}" target="_blank" class="btn btn-secondary btn-sm" style="text-decoration: none;" title="Practice on External Editor">
                        Solve <i class="fas fa-external-link-alt" style="font-size: 0.75rem;"></i>
                      </a>
                    </td>
                  </tr>
                `).join('')}
              </tbody>
            </table>
          </div>
        </div>
      </div>
    `;
  }).join('');
}

function toggleAccordion(header) {
  header.classList.toggle('open');
  const body = header.nextElementSibling;
  if (body) {
    if (body.style.display === 'none') {
      body.style.display = 'block';
    } else {
      body.style.display = 'none';
    }
  }
  const icon = header.querySelector('.fa-chevron-down');
  if (icon) {
    icon.style.transform = (body && body.style.display !== 'none') ? 'rotate(0deg)' : 'rotate(-90deg)';
  }
}

async function changeProblemStatus(problemId, status, selectElem) {
  const user = API.getUser();
  if (!user) {
    showToast('Please sign in to save your DSA problem status permanently.', 'info');
  }

  const prob = dsaProblems.find(p => p.id === problemId);
  if (prob) prob.status = status;

  if (status === 'SOLVED') {
    selectElem.style.background = '#dcfce7';
    selectElem.style.color = '#166534';
    selectElem.style.borderColor = '#86efac';
    showToast('Problem marked as Solved!', 'success');
  } else if (status === 'IN_PROGRESS') {
    selectElem.style.background = '#e0e7ff';
    selectElem.style.color = '#3730a3';
    selectElem.style.borderColor = '#a5b4fc';
    showToast('Problem marked In Progress', 'info');
  } else {
    selectElem.style.background = '#f1f5f9';
    selectElem.style.color = '#64748b';
    selectElem.style.borderColor = '#cbd5e1';
  }

  updateProgressBanner();

  if (user) {
    await API.post('/dsa/status', { problemId, status });
  }
}

function openApproachModal(problemId) {
  const prob = dsaProblems.find(p => p.id === problemId);
  if (!prob) return;

  document.getElementById('approachModalTitle').innerText = prob.title;
  
  const diffBadge = document.getElementById('approachDifficultyBadge');
  diffBadge.innerText = prob.difficulty;
  diffBadge.className = `badge ${prob.difficulty === 'Easy' ? 'badge-success' : prob.difficulty === 'Medium' ? 'badge-warning' : 'badge-danger'}`;

  document.getElementById('approachTopicBadge').innerText = prob.topicName || 'General';
  document.getElementById('approachProblemDesc').innerText = prob.description || 'Problem statement details available on coding platform.';
  document.getElementById('approachSolutionText').innerText = prob.solutionApproach || 'Optimal approach guidelines.';

  const extLink = document.getElementById('approachExternalLink');
  extLink.href = prob.problemUrl || 'https://leetcode.com';

  openModal('problemApproachModal');
}

function filterProblems() {
  const search = document.getElementById('dsaSearchInput')?.value.toLowerCase().trim() || '';
  const diff = document.getElementById('dsaDifficultyFilter')?.value || '';
  const status = document.getElementById('dsaStatusFilter')?.value || '';

  const filtered = dsaProblems.filter(p => {
    const matchSearch = !search || p.title.toLowerCase().includes(search) || (p.companyTags && p.companyTags.toLowerCase().includes(search));
    const matchDiff = !diff || p.difficulty === diff;
    const matchStatus = !status || p.status === status;
    return matchSearch && matchDiff && matchStatus;
  });

  renderTopicsAndProblems(filtered);
}
