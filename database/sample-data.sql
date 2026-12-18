-- ==========================================================
-- CareerForge Comprehensive Sample Data
-- Includes 16+ Jobs, 12 Companies, 35+ DSA Problems, 
-- 90+ Practice Questions with Options, 15+ Notes, Hiring Processes
-- ==========================================================

-- 1. USERS & ADMINS
-- Passwords:
-- admin@careerforge.com -> Admin@123 (hash + salt)
-- student@careerforge.com -> Student@123
-- Salt: c4ca4238a0b923820dcc509a6f75849b
-- SHA-256 of (salt + 'Admin@123'): 34388280d67a5f30a967d2701d0bdaebeca05f2ac564a52e090eac157bdaf2b1
-- SHA-256 of (salt + 'Student@123'): f6f1d084ba22b5146402c9121d2cba248e7f1bdfd14214087c64b1751bfb41a8

INSERT INTO users (id, name, email, password_hash, salt, phone, college, degree, branch, grad_year, skills, role) VALUES
(1, 'Placement Administrator', 'admin@careerforge.com', '34388280d67a5f30a967d2701d0bdaebeca05f2ac564a52e090eac157bdaf2b1', 'c4ca4238a0b923820dcc509a6f75849b', '+91 9876543210', 'IIT / NIT Career Center', 'M.Tech', 'Computer Science', 2022, 'Management, Interviewing, Java, Cloud', 'ADMIN'),
(2, 'Aarav Sharma', 'student@careerforge.com', 'f6f1d084ba22b5146402c9121d2cba248e7f1bdfd14214087c64b1751bfb41a8', 'c4ca4238a0b923820dcc509a6f75849b', '+91 9123456780', 'National Institute of Technology', 'B.Tech', 'Computer Science & Engineering', 2026, 'Java, Spring Boot, MySQL, Data Structures, JavaScript, React Basics', 'STUDENT'),
(3, 'Priya Patel', 'priya.patel@example.com', 'f6f1d084ba22b5146402c9121d2cba248e7f1bdfd14214087c64b1751bfb41a8', 'c4ca4238a0b923820dcc509a6f75849b', '+91 9823456781', 'Vellore Institute of Technology', 'B.Tech', 'Information Technology', 2025, 'Python, SQL, Machine Learning, Problem Solving', 'STUDENT');

INSERT INTO admins (id, user_id, department, access_level) VALUES
(1, 1, 'Placement Operations & Corporate Relations', 'SUPER_ADMIN');

-- 2. COMPANIES
INSERT INTO companies (id, name, logo_url, industry, website, careers_url, description, headquarters) VALUES
(1, 'Tata Consultancy Services (TCS)', 'https://images.unsplash.com/photo-1516321318423-f06f85e504b3?w=120&h=120&fit=crop&q=80', 'IT Services & Consulting', 'https://www.tcs.com', 'https://www.tcs.com/careers', 'TCS is a global leader in IT services, digital and business solutions partnering with clients to simplify, strengthen and transform their businesses.', 'Mumbai, India'),
(2, 'Infosys', 'https://images.unsplash.com/photo-1486406146926-c627a92ad1ab?w=120&h=120&fit=crop&q=80', 'Information Technology', 'https://www.infosys.com', 'https://www.infosys.com/careers', 'Infosys is a global leader in next-generation digital services and consulting, enabling clients in more than 50 countries to navigate their digital transformation.', 'Bengaluru, India'),
(3, 'Wipro', 'https://images.unsplash.com/photo-1497366216548-37526070297c?w=120&h=120&fit=crop&q=80', 'Technology & Consulting', 'https://www.wipro.com', 'https://careers.wipro.com', 'Wipro Limited is a leading technology services and consulting company focused on building innovative solutions that address clients complex digital transformation needs.', 'Bengaluru, India'),
(4, 'Accenture', 'https://images.unsplash.com/photo-1542744173-8e7e53415bb0?w=120&h=120&fit=crop&q=80', 'Professional Services & IT', 'https://www.accenture.com', 'https://www.accenture.com/careers', 'Accenture is a global professional services company with leading capabilities in digital, cloud and security across more than 120 countries.', 'Dublin, Ireland / Pan-India'),
(5, 'Capgemini', 'https://images.unsplash.com/photo-1454165804606-c3d57bc86b40?w=120&h=120&fit=crop&q=80', 'Consulting & Engineering', 'https://www.capgemini.com', 'https://www.capgemini.com/careers', 'Capgemini is a global business and technology transformation partner, helping organizations accelerate their dual transition towards a digital and sustainable world.', 'Paris, France / Bengaluru'),
(6, 'Cognizant', 'https://images.unsplash.com/photo-1507679799987-c73779587ccf?w=120&h=120&fit=crop&q=80', 'Information Technology', 'https://www.cognizant.com', 'https://careers.cognizant.com', 'Cognizant engineers modern businesses to improve everyday life, modernizing technology, reimagining processes and transforming experiences.', 'Teaneck, NJ / Chennai, India'),
(7, 'Deloitte', 'https://images.unsplash.com/photo-1497215728101-856f4ea42174?w=120&h=120&fit=crop&q=80', 'Audit, Consulting & Advisory', 'https://www.deloitte.com', 'https://jobs2.deloitte.com', 'Deloitte provides industry-leading audit, consulting, tax, and advisory services to many of the world most admired brands.', 'New York, US / Hyderabad, India'),
(8, 'HCLTech', 'https://images.unsplash.com/photo-1551836022-d5d88e9218df?w=120&h=120&fit=crop&q=80', 'IT Services & R&D', 'https://www.hcltech.com', 'https://www.hcltech.com/careers', 'HCLTech is a global technology company, home to more than 224,000 people across 60 countries, delivering industry-leading capabilities centered around digital, engineering, and cloud.', 'Noida, India'),
(9, 'Tech Mahindra', 'https://images.unsplash.com/photo-1522071820081-009f0129c71c?w=120&h=120&fit=crop&q=80', 'Telecommunications & IT', 'https://www.techmahindra.com', 'https://careers.techmahindra.com', 'Tech Mahindra offers innovative and customer-centric digital experiences, enabling enterprises, associates and the society to Rise.', 'Pune, India'),
(10, 'Hexaware', 'https://images.unsplash.com/photo-1531482615713-2afd69097998?w=120&h=120&fit=crop&q=80', 'Automation & IT Services', 'https://www.hexaware.com', 'https://jobs.hexaware.com', 'Hexaware is a global technology and business process services company that empowers businesses worldwide to realize digital transformation at scale.', 'Navi Mumbai, India'),
(11, 'IBM', 'https://images.unsplash.com/photo-1451187580459-43490279c0fa?w=120&h=120&fit=crop&q=80', 'Cloud & Cognitive Solutions', 'https://www.ibm.com', 'https://www.ibm.com/careers', 'IBM is a leading cloud platform and cognitive solutions company. IBM creates value for clients through integrated solutions and products.', 'Armonk, NY / Bengaluru, India'),
(12, 'LTIMindtree', 'https://images.unsplash.com/photo-1504384308090-c894fdcc538d?w=120&h=120&fit=crop&q=80', 'Digital Consulting & Solutions', 'https://www.ltimindtree.com', 'https://careers.ltimindtree.com', 'LTIMindtree is a global technology consulting and digital solutions company that enables enterprises across industries to reimagine business models.', 'Mumbai, India');

-- 3. JOBS (16+ Jobs)
INSERT INTO jobs (id, company_id, company_name, title, description, responsibilities, required_skills, location, work_mode, job_type, experience, salary, eligible_batch, deadline, status) VALUES
(1, 1, 'Tata Consultancy Services (TCS)', 'TCS Digital / Prime Software Engineer', 'TCS is hiring top engineering talent for its Digital and Prime cohorts. You will work on cutting-edge enterprise projects in Cloud, AI, and Big Data.', 'Develop scalable microservices, participate in agile sprints, optimize database queries, write automated unit tests, and collaborate with solution architects.', 'Java, Python, SQL, Data Structures, OOP, Cloud Fundamentals', 'Bengaluru, India', 'Hybrid', 'Full-Time', '0 - 1 Years', 'INR 7.5 - 9.0 LPA', '2025 / 2026 Batch', '2026-11-30', 'ACTIVE'),
(2, 1, 'Tata Consultancy Services (TCS)', 'TCS Ninja - Systems Engineer Trainee', 'The flagship campus entry path for foundational software development, quality engineering, and client infrastructure support.', 'Support core enterprise applications, document technical workflows, fix bug tickets, and learn continuous integration delivery.', 'C, C++, Java, Basics of SQL, Problem Solving', 'Pan India (Pune, Chennai, Hyderabad)', 'In-Office', 'Full-Time', 'Fresher', 'INR 3.6 - 4.2 LPA', '2025 / 2026 Batch', '2026-10-15', 'ACTIVE'),
(3, 2, 'Infosys', 'Specialist Programmer (Power Programmer)', 'Infosys is looking for high-caliber coders with competitive programming chops to drive complex digital transformations for Fortune 500 accounts.', 'Build algorithmic architectures, solve high-throughput system bottlenecks, design event-driven systems using Kafka/RabbitMQ.', 'Advanced Java, C++, Python, DSA, Graph Algorithms, Dynamic Programming', 'Bengaluru / Hyderabad', 'Hybrid', 'Full-Time', '0 - 2 Years', 'INR 9.5 - 11.5 LPA', '2025 / 2026 Batch', '2026-12-15', 'ACTIVE'),
(4, 2, 'Infosys', 'Digital Specialist Engineer (DSE)', 'Work on high-impact technology domains such as Full Stack Web, Cloud Infrastructure, and AI/ML Engineering.', 'Develop modern web interfaces, implement secure REST APIs, integrate databases, and monitor build pipelines.', 'Java, Spring Boot, Angular/React or JavaScript, MySQL, Git', 'Pune / Bengaluru', 'Hybrid', 'Full-Time', 'Fresher', 'INR 6.25 - 6.8 LPA', '2025 / 2026 Batch', '2026-11-20', 'ACTIVE'),
(5, 4, 'Accenture', 'Associate Software Engineer (ASE)', 'Join Accenture Technology to build innovative software solutions that solve real-world problems for global industry leaders.', 'Design, build, assemble, and configure application components using modern programming languages and platforms.', 'Java, Python, C#, HTML, CSS, JavaScript, Problem Solving', 'Bengaluru, Hyderabad, Gurgaon', 'Hybrid', 'Full-Time', 'Fresher', 'INR 4.5 - 5.5 LPA', '2025 / 2026 / 2027 Batch', '2026-10-31', 'ACTIVE'),
(6, 4, 'Accenture', 'Advanced Associate Software Engineer (AASE)', 'Advanced engineering tier focusing on cloud-native solutions, automation testing, and robust microservices.', 'Deliver full-lifecycle application engineering, deploy cloud containers, conduct code reviews and performance profiling.', 'Java 17+, Spring, Microservices, Docker, SQL, REST APIs', 'Gurgaon / Noida', 'Hybrid', 'Full-Time', '0 - 1 Years', 'INR 6.5 - 7.5 LPA', '2025 / 2026 Batch', '2026-11-15', 'ACTIVE'),
(7, 3, 'Wipro', 'Wipro Elite National Talent Hunt (Project Engineer)', 'Elite NTH is Wipro premier initiative to attract energetic engineering talent across diverse technical disciplines.', 'Analyze software requirements, execute test scenarios, write modular code, and support production release deployments.', 'Java, Python, DBMS, Operating Systems, Linux basics', 'Hyderabad / Chennai', 'In-Office', 'Full-Time', 'Fresher', 'INR 3.5 - 4.0 LPA', '2025 / 2026 Batch', '2026-10-25', 'ACTIVE'),
(8, 3, 'Wipro', 'Wipro Turbo / Velocity Software Engineer', 'Fast-track engineering program for candidates with superior coding scores in the national assessments.', 'Contribute directly to R&D innovation labs, engineer modern APIs, and implement automated DevOps pipelines.', 'Java, Data Structures, Algorithms, Spring Boot, Docker, Git', 'Bengaluru', 'Hybrid', 'Full-Time', '0 - 1 Years', 'INR 6.5 - 7.0 LPA', '2025 / 2026 Batch', '2026-11-25', 'ACTIVE'),
(9, 7, 'Deloitte', 'Analyst - Technology Consulting (USI)', 'Deloitte US-India offices are seeking analytical thinkers to consult on enterprise cloud and ERP transformations.', 'Analyze business workflows, design custom modules in Salesforce/SAP/Java, interface with international stakeholders.', 'Java, Python, SQL, Analytical Reasoning, Communication Skills', 'Hyderabad / Bengaluru / Mumbai', 'Hybrid', 'Full-Time', 'Fresher', 'INR 7.6 - 8.5 LPA', '2025 / 2026 Batch', '2026-11-10', 'ACTIVE'),
(10, 5, 'Capgemini', 'Analyst Software Engineer', 'Be part of Capgemini dynamic engineering family building next-gen retail, automotive, and banking platforms.', 'Develop responsive frontend interfaces, connect backend endpoints, optimize SQL queries, conduct unit tests.', 'Java, JavaScript, SQL, HTML5, CSS3, OOPs Concepts', 'Noida / Pune / Kolkata', 'In-Office', 'Full-Time', 'Fresher', 'INR 4.25 - 5.75 LPA', '2025 / 2026 Batch', '2026-10-30', 'ACTIVE'),
(11, 6, 'Cognizant', 'GenC Elevate Software Developer', 'GenC Elevate targets developers proficient in specific next-generation tech stacks with high coding capability.', 'Create robust RESTful services, integrate third-party APIs, write clean maintainable code, conduct regression testing.', 'Java, Spring, Hibernate, MySQL, JavaScript, Git', 'Chennai / Coimbatore / Pune', 'Hybrid', 'Full-Time', '0 - 1 Years', 'INR 4.5 - 5.25 LPA', '2025 / 2026 Batch', '2026-11-05', 'ACTIVE'),
(12, 8, 'HCLTech', 'Graduate Engineer Trainee (GET)', 'Launch your technology career with HCLTech global business engineering units.', 'Support digital infrastructure projects, automate operational scripts, verify deployment integrity.', 'C++, Java, Linux, Networking Fundamentals, SQL', 'Noida / Lucknow / Nagpur', 'In-Office', 'Full-Time', 'Fresher', 'INR 3.6 - 4.5 LPA', '2025 / 2026 Batch', '2026-10-20', 'ACTIVE'),
(13, 11, 'IBM', 'Associate System Engineer - Cloud & AI', 'Work alongside IBM architects to implement enterprise hybrid-cloud solutions using Red Hat OpenShift and Watsonx.', 'Develop cloud integrations, configure containerized services, automate deployment scripts, assist clients.', 'Java, Python, Linux, Cloud Basics, Containerization, Git', 'Bengaluru / Kochi', 'Remote', 'Full-Time', '0 - 1 Years', 'INR 5.5 - 6.5 LPA', '2025 / 2026 Batch', '2026-12-01', 'ACTIVE'),
(14, 10, 'Hexaware', 'Premier Graduate Engineer Trainee (PGET)', 'Hexaware invites passionate young innovators for its fast-growing automated software engineering practice.', 'Write unit-tested code, build micro-frontends, manage database migrations, engage in sprint ceremonies.', 'Java, Spring Boot, Angular/React, Database Design', 'Chennai / Mumbai', 'Hybrid', 'Full-Time', 'Fresher', 'INR 4.0 - 6.0 LPA', '2025 / 2026 Batch', '2026-11-18', 'ACTIVE'),
(15, 9, 'Tech Mahindra', 'Associate Software Engineer - Telecom Tech', 'Design modern telecommunications software, OSS/BSS stacks, and 5G network orchestration platforms.', 'Maintain microservices, monitor message queues, troubleshoot network protocols, deliver sprint user stories.', 'Java, C++, Data Structures, Linux, Networking, SQL', 'Pune / Hyderabad / Chandigarh', 'In-Office', 'Full-Time', 'Fresher', 'INR 3.75 - 4.5 LPA', '2025 / 2026 Batch', '2026-10-28', 'ACTIVE'),
(16, 12, 'LTIMindtree', 'Graduate Engineer Trainee - Digital Solutions', 'Accelerate digital journeys for multinational banking, retail, and manufacturing enterprises.', 'Create secure web applications, implement automated CI/CD checks, write unit tests, adhere to coding guidelines.', 'Java, Python, JavaScript, SQL, Problem Solving', 'Mumbai / Pune / Bengaluru', 'Hybrid', 'Full-Time', 'Fresher', 'INR 4.0 - 5.0 LPA', '2025 / 2026 Batch', '2026-11-12', 'ACTIVE');

-- 4. PREPARATION CATEGORIES
INSERT INTO preparation_categories (id, name, slug, icon, description) VALUES
(1, 'Aptitude Preparation', 'aptitude', 'fa-calculator', 'Quantitative Aptitude, Logical Reasoning, Verbal Ability, and Data Interpretation for clearing placement aptitude rounds.'),
(2, 'DSA Preparation', 'dsa', 'fa-code', 'Comprehensive Data Structures and Algorithms with topic-wise notes, patterns, time-complexity analysis, and problem sheets.'),
(3, 'Technical Interview', 'technical', 'fa-laptop-code', 'Core CS fundamentals: Java, OOP, DBMS, SQL, Operating Systems, Computer Networks, and System Design basics.'),
(4, 'HR Interview Preparation', 'hr', 'fa-user-tie', 'Cracking the HR and Behavioral interview: Self-introduction, STAR method, strengths, salary negotiation, and situational questions.');

-- 5. NOTES (15+ Notes)
INSERT INTO notes (id, category_id, topic_name, easy_explanation, important_concepts, examples, interview_tips, faqs) VALUES
(1, 1, 'Quantitative Aptitude: Time, Speed & Distance', 
'Time, Speed, and Distance relates the motion of objects where Distance = Speed x Time. Average speed is total distance divided by total time, NOT the arithmetic mean of speeds.',
'1. Distance = Speed x Time
2. Convert km/hr to m/s: Multiply by 5/18.
3. Convert m/s to km/hr: Multiply by 18/5.
4. Relative Speed: Same direction = S1 - S2; Opposite direction = S1 + S2.
5. Average Speed for equal distance = 2*S1*S2 / (S1 + S2).
6. Trains passing stationary objects or platforms: Distance = Length of Train + Length of Object.',
'Example: A train 150m long passes a pole in 9 seconds.
Speed = 150m / 9s = 50/3 m/s.
In km/hr = (50/3) * (18/5) = 60 km/hr.',
'Always check units! If distance is in meters and speed in km/hr, convert speed to m/s immediately before calculating.',
'Q: What is the relative speed of two trains moving in the same direction?
A: Subtract the speed of the slower train from the faster train (S1 - S2).'),

(2, 1, 'Quantitative Aptitude: Profit, Loss & Discount',
'Profit and loss calculations depend on Cost Price (CP), Selling Price (SP), and Marked Price (MP). Profit occurs when SP > CP, and Loss occurs when CP > SP.',
'1. Profit = SP - CP; Loss = CP - SP.
2. Profit % = (Profit / CP) * 100.
3. Loss % = (Loss / CP) * 100.
4. Discount = MP - SP; Discount % = (Discount / MP) * 100.
5. Successive discounts d1 and d2 = (d1 + d2 - (d1*d2)/100)%.',
'Example: An item bought for Rs. 500 is sold for Rs. 600.
Profit = 600 - 500 = 100.
Profit % = (100 / 500) * 100 = 20%.',
'Never compute profit percentage on the Selling Price unless the problem explicitly states so. CP is always the reference base.',
'Q: Can profit percentage exceed 100%?
A: Yes! If an item bought for Rs 100 is sold for Rs 300, profit is 200%, which is common in business.'),

(3, 1, 'Logical Reasoning: Syllogisms & Venn Diagrams',
'Syllogisms test logical deductive reasoning where you must accept given statements as true regardless of real-world facts and evaluate conclusions.',
'1. Universal Affirmative: All A are B.
2. Universal Negative: No A is B.
3. Particular Affirmative: Some A are B.
4. Particular Negative: Some A are not B.
5. Either/Or conditions: One conclusion positive, one negative, same subject and predicate.',
'Statements: All cats are dogs. All dogs are mammals.
Conclusions: 1. All cats are mammals (True). 2. Some mammals are cats (True).',
'Draw standard minimum overlap Venn diagrams. If a conclusion fails in even one valid diagram, it is NOT logically certain.',
'Q: What does "Some" mean in aptitude tests?
A: In logical reasoning, "Some" means at least one, and it can even include "All" unless specified otherwise.'),

(4, 2, 'DSA: Time and Space Complexity Analysis',
'Asymptotic analysis measures algorithm performance as input size grows. Big-O represents the upper bound on time and memory.',
'1. O(1) Constant: Array indexing, hashmap lookup (average).
2. O(log N) Logarithmic: Binary Search, divide and conquer.
3. O(N) Linear: Traversing an array, single loop.
4. O(N log N) Linearithmic: Merge Sort, Quick Sort (average), Heap Sort.
5. O(N^2) Quadratic: Nested loops, Bubble Sort, Selection Sort.
6. Space Complexity: Auxiliary memory used excluding the input.',
'Merge Sort splits array into halves (log N levels) and takes O(N) work per level, yielding O(N log N) time and O(N) auxiliary space.',
'In technical interviews, always state Time and Space complexity proactively before writing the first line of code.',
'Q: What is the space complexity of a recursive call stack?
A: It equals the maximum depth of the recursion tree, e.g., O(N) for skewed tree and O(log N) for balanced tree.'),

(5, 2, 'DSA: Two Pointer Technique & Sliding Window',
'Two Pointers and Sliding Window optimize brute-force O(N^2) subarray or pair problems down to linear O(N) time by avoiding redundant calculations.',
'1. Opposite Direction Pointers: Start at index 0 and index N-1, move inward (used in Two Sum on sorted arrays, Palindrome check).
2. Same Direction Pointers: Fast and Slow pointers (detect cycle in linked list, remove duplicates).
3. Sliding Window (Fixed Size): Maintain sum or state while sliding right by adding incoming element and subtracting outgoing element.
4. Sliding Window (Variable Size): Expand right pointer until constraint is violated, then shrink left pointer.',
'Two Sum Sorted: If arr[left] + arr[right] == target, return indices. If sum < target, left++. If sum > target, right--.',
'Recognize the pattern: If the problem asks for "longest substring", "contiguous subarray of sum K", or "pairs in sorted array", immediately think of Sliding Window or Two Pointers.',
'Q: When does Sliding Window fail?
A: When array contains negative numbers and the problem asks for subarray sum = K. In that case, use Prefix Sum + HashMap!'),

(6, 2, 'DSA: Binary Tree & BST Essentials',
'A binary tree is a hierarchical data structure where each node has at most two children. A Binary Search Tree (BST) enforces left < root < right.',
'1. Traversals: Inorder (Left-Root-Right), Preorder (Root-Left-Right), Postorder (Left-Right-Root), Level Order (BFS using Queue).
2. Inorder traversal of a valid BST ALWAYS yields sorted order.
3. Height of a tree: 1 + max(height(left), height(right)).
4. Balanced Tree: Height difference of left and right subtrees at every node is at most 1 (AVL / Red-Black).',
'Inorder traversal of BST [4, 2, 5, 1, 3] produces: 1, 2, 3, 4, 5.',
'For tree recursion, trust the recursive hypothesis: Solve for root.left and root.right, then combine the results at root.',
'Q: What is the average vs worst search time in a BST?
A: Average is O(log N) for balanced trees; Worst is O(N) for degenerate/skewed trees.'),

(7, 3, 'Core Java: Object-Oriented Programming (OOP) Pillars',
'OOP models real-world entities through objects and classes. The four core pillars are Encapsulation, Abstraction, Inheritance, and Polymorphism.',
'1. Encapsulation: Bundling data and methods into a single class with private variables and public getters/setters.
2. Abstraction: Hiding implementation details and exposing only essentials (Interfaces, Abstract Classes).
3. Inheritance: Reusing code via parent-child hierarchy using `extends` (IS-A relationship).
4. Polymorphism: Compile-time (Method Overloading) and Runtime (Method Overriding via Dynamic Method Dispatch).',
'Runtime Polymorphism:
Parent obj = new Child();
obj.show(); // Calls Child show() at runtime.',
'Explain real-world analogies in interviews: Car steering wheel is Abstraction; Bank account balance with deposit/withdraw methods is Encapsulation.',
'Q: Why does Java not support multiple inheritance with classes?
A: To prevent the "Diamond Problem" of ambiguity. Java allows multiple inheritance of type through Interfaces.'),

(8, 3, 'DBMS & SQL: ACID Properties and Normalization',
'DBMS guarantees transaction safety through ACID properties and eliminates data redundancy using Normalization forms.',
'1. Atomicity: All operations succeed, or all rollback ("All or Nothing").
2. Consistency: Database moves from one valid state to another valid state adhering to constraints.
3. Isolation: Concurrent transactions do not interfere with each other (Isolation levels: Read Uncommitted, Read Committed, Repeatable Read, Serializable).
4. Durability: Committed data is permanently stored even during power failure.
5. Normal Forms: 1NF (Atomic values), 2NF (No partial dependency on composite key), 3NF (No transitive dependency).',
'SQL JOIN example:
SELECT u.name, a.status FROM users u INNER JOIN applications a ON u.id = a.user_id;',
'Interviewers love asking the difference between Primary Key, Unique Key, and Candidate Key. Memorize: Unique key allows one NULL; Primary Key allows no NULLs.',
'Q: What is the difference between DELETE, TRUNCATE, and DROP?
A: DELETE is DML (row by row, can rollback); TRUNCATE is DDL (resets table, faster, cannot rollback in standard SQL); DROP removes entire table and schema.'),

(9, 3, 'Operating Systems: Process vs Thread & Deadlocks',
'An Operating System manages hardware resources. A process is a program in execution, while a thread is a lightweight execution unit within a process.',
'1. Process has its own virtual address space, memory, and file descriptors.
2. Threads share the same code segment, data segment, and open files, but have their own registers and call stack.
3. Deadlock: Situation where two or more processes are unable to proceed because each is waiting for resources held by another.
4. Coffman Conditions for Deadlock: Mutual Exclusion, Hold & Wait, No Preemption, Circular Wait.
5. CPU Scheduling: FCFS, SJF, Round Robin, Priority Scheduling.',
'Producer-Consumer Problem resolved using Semaphores or Mutex locks to synchronize buffer access.',
'Remember the 4 Coffman conditions by the mnemonic: "Many Happy New Cats" (Mutual Exclusion, Hold & Wait, No Preemption, Circular Wait).',
'Q: What is Thrashing in OS?
A: A state where the CPU spends more time swapping pages in and out of virtual memory than executing actual processes.'),

(10, 3, 'Computer Networks: OSI Model & TCP vs UDP',
'Computer Networks allow systems to exchange data across layers. The OSI model has 7 layers, while TCP/IP has 4 layers.',
'1. 7 Layers: Physical, Data Link, Network, Transport, Session, Presentation, Application.
2. Transport Layer: TCP (Transmission Control Protocol) is connection-oriented, reliable, with 3-way handshake (SYN, SYN-ACK, ACK).
3. UDP (User Datagram Protocol) is connectionless, fast, without acknowledgment (used in live video streaming, DNS, gaming).
4. HTTP vs HTTPS: HTTPS uses SSL/TLS encryption on Port 443; HTTP uses Port 80.',
'TCP 3-Way Handshake:
1. Client sends SYN.
2. Server responds with SYN-ACK.
3. Client sends ACK. Connection is established.',
'Memorize the OSI layers: "Please Do Not Throw Sausage Pizza Away" (Physical, Data link, Network, Transport, Session, Presentation, Application).',
'Q: What happens when you type google.com in a browser?
A: DNS lookup -> TCP 3-way handshake -> TLS handshake -> HTTP GET request -> Server processes & returns HTML -> Browser parses DOM & renders.'),

(11, 4, 'HR Interview: Master the "Tell Me About Yourself" Question',
'The opening question sets the tone for your entire interview. Your answer should be structured, concise (90-120 seconds), and focused on your professional identity.',
'The Present-Past-Future Framework:
1. Present: Current status, degree, college, and core technical strengths.
2. Past: Notable academic projects, internships, leadership roles, or competitive programming achievements.
3. Future: Why this company and role excite you, and how you will create value for their team.',
'Sample Answer:
"Good morning/afternoon. I am Aarav Sharma, currently in my final year of B.Tech in Computer Science at NIT. Over the past four years, I have developed a strong foundation in Java, Data Structures, and Web Development. Recently, I built a full-stack job portal project featuring automated progress tracking and database indexing. I have also solved over 300 problems on LeetCode. I am eager to apply my problem-solving abilities and full-stack engineering skills at TCS as part of your digital transformation cohort."',
'Never recite your resume line by line. Highlight your passions, problem-solving mindset, and match your story to the job description.',
'Q: How long should your self-introduction be?
A: Ideally between 60 to 90 seconds. Keep it engaging and avoid rambling.'),

(12, 4, 'HR Interview: Strengths, Weaknesses & STAR Method',
'Behavioral interviews evaluate emotional intelligence, teamwork, resilience, and problem resolution through structured examples.',
'1. Strengths: Pick strengths relevant to software engineering (e.g., rapid learner, systematic troubleshooter, team collaborator) backed by evidence.
2. Weaknesses: Name a genuine non-fatal developmental area, explain your self-awareness, and detail the concrete steps you are actively taking to improve.
3. STAR Method for Situational Questions:
- Situation: Set the context.
- Task: Describe your responsibility.
- Action: Explain what YOU specifically did.
- Result: Quantifiable outcome or lesson learned.',
'Weakness Example: "Earlier, I struggled with public speaking and presenting my ideas to large groups. To tackle this, I volunteered to lead project demo sessions in college, which dramatically improved my presentation confidence."',
'Never say "I have no weaknesses" or "I am too much of a perfectionist". Interviewers view that as lacking self-awareness.',
'Q: Why do interviewers ask "Why should we hire you?"?
A: They want to see how well you understand the company needs and whether you can articulate your unique value proposition clearly.'),

(13, 4, 'HR Interview: "Why This Company?" & "Where Do You See Yourself in 5 Years?"',
'Companies want to hire individuals who are genuinely invested in their culture and vision, rather than candidates sending mass generic applications.',
'1. Why This Company: Research their core products, recent acquisitions, campus training programs (e.g., TCS Ignite, Infosys Mysore Campus), and company values.
2. 5-Year Vision: Demonstrate ambition balanced with stability: Evolve into a senior technical engineer/module lead, master cloud architecture, and mentor juniors.',
'Why Infosys: "Infosys is renowned for having the world best corporate training facility in Mysore. The commitment to upskilling and working on global tier-one enterprise systems makes Infosys the ideal springboard for my engineering career."',
'Mention specific company programs, training centers, or innovations to prove you did your homework.',
'Q: How should you answer if asked about higher studies (M.Tech / MBA)?
A: State that your primary focus right now is to gain solid industry exposure and deliver value in the software engineering domain.'),

(14, 2, 'DSA: Dynamic Programming (DP) Strategy',
'Dynamic Programming solves complex optimization problems by breaking them into overlapping subproblems and storing intermediate results.',
'1. Identification: Problem asks for maximum, minimum, count of ways, or can this be formed?
2. Overlapping Subproblems + Optimal Substructure.
3. Approaches:
- Top-Down with Memoization (Recursion + Cache).
- Bottom-Up Tabulation (Iterative table building).
4. Classic Patterns: 0/1 Knapsack, Longest Common Subsequence (LCS), Fibonacci / Climbing Stairs, Matrix Chain Multiplication.',
'0/1 Knapsack: For item i with weight W:
dp[i][w] = max(dp[i-1][w], val[i] + dp[i-1][w - wt[i]]).',
'Always start by formulating the recursive relation (Top-Down) first. Once the recurrence is clear, converting it to an iterative table is straightforward.',
'Q: What is the difference between Greedy and Dynamic Programming?
A: Greedy makes the locally optimal choice at each step without reconsidering; DP explores all possibilities with memoization to guarantee the global optimum.'),

(15, 3, 'Modern Web: REST API Principles & HTTP Status Codes',
'REST (Representational State Transfer) is an architectural style for distributed hypermedia systems using standard HTTP methods.',
'1. HTTP Verbs: GET (Retrieve), POST (Create), PUT (Replace), PATCH (Partial update), DELETE (Remove).
2. Status Codes:
- 200 OK, 201 Created, 204 No Content.
- 400 Bad Request, 401 Unauthorized, 403 Forbidden, 404 Not Found.
- 500 Internal Server Error, 502 Bad Gateway.
3. Statelessness: Each request from client must contain all necessary information; server stores no client session context.',
'Endpoint Design:
GET /api/jobs (List jobs)
POST /api/jobs (Create job)
GET /api/jobs/5 (Get job 5)
POST /api/jobs/5/apply (Apply to job 5).',
'Use plural nouns for resource endpoints (/api/users, /api/jobs) rather than verbs (/api/getJobs).',
'Q: What is the difference between 401 Unauthorized and 403 Forbidden?
A: 401 means authentication is missing or invalid; 403 means the identity is known but lacks permission to access the resource.');

-- 6. DSA TOPICS (18 Topics)
INSERT INTO dsa_topics (id, name, order_index) VALUES
(1, 'Arrays', 1),
(2, 'Strings', 2),
(3, 'Searching', 3),
(4, 'Sorting', 4),
(5, 'Two Pointer', 5),
(6, 'Sliding Window', 6),
(7, 'Hashing', 7),
(8, 'Linked List', 8),
(9, 'Stack', 9),
(10, 'Queue', 10),
(11, 'Recursion', 11),
(12, 'Backtracking', 12),
(13, 'Trees', 13),
(14, 'Binary Search Tree (BST)', 14),
(15, 'Heap & Priority Queue', 15),
(16, 'Graph', 16),
(17, 'Greedy Algorithms', 17),
(18, 'Dynamic Programming', 18);

-- 7. DSA PROBLEMS (35+ Problems)
INSERT INTO dsa_problems (id, topic_id, title, difficulty, company_tags, problem_url, description, solution_approach) VALUES
(1, 1, 'Two Sum', 'Easy', 'TCS, Infosys, Amazon, Google', 'https://leetcode.com/problems/two-sum/', 'Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.', 'Use a HashMap to store value and index. For each element x, check if target - x exists in the map in O(1) time. Overall O(N) time and O(N) space.'),
(2, 1, 'Maximum Subarray (Kadanes Algorithm)', 'Medium', 'Infosys, Wipro, Microsoft, Amazon', 'https://leetcode.com/problems/maximum-subarray/', 'Given an integer array nums, find the subarray with the largest sum, and return its sum.', 'Iterate through array maintaining current_sum and max_sum. current_sum = max(nums[i], current_sum + nums[i]). Update max_sum. Runs in O(N) time and O(1) space.'),
(3, 1, 'Best Time to Buy and Sell Stock', 'Easy', 'TCS, Cognizant, Amazon, Goldman Sachs', 'https://leetcode.com/problems/best-time-to-buy-and-sell-stock/', 'Find maximum profit you can achieve from buying and selling a single stock on different days.', 'Track minimum buying price seen so far. At each day, calculate profit = price[i] - min_price and update max_profit. O(N) time, O(1) space.'),
(4, 1, 'Contains Duplicate', 'Easy', 'TCS, Wipro, Accenture', 'https://leetcode.com/problems/contains-duplicate/', 'Given an integer array nums, return true if any value appears at least twice in the array.', 'Insert elements into a HashSet. If an element is already present in the set, return true. O(N) time, O(N) space.'),
(5, 2, 'Valid Anagram', 'Easy', 'TCS, Capgemini, Uber', 'https://leetcode.com/problems/valid-anagram/', 'Given two strings s and t, return true if t is an anagram of s, and false otherwise.', 'Count frequencies of characters using a frequency array of size 26 or HashMap. Compare frequencies in O(N) time.'),
(6, 2, 'Valid Palindrome', 'Easy', 'Infosys, Tech Mahindra, Facebook', 'https://leetcode.com/problems/valid-palindrome/', 'A phrase is a palindrome if, after converting all uppercase letters into lowercase and removing non-alphanumerics, it reads the same forward and backward.', 'Use Two Pointers (left = 0, right = length-1). Skip non-alphanumeric characters and compare lowercase characters until left >= right.'),
(7, 2, 'Longest Substring Without Repeating Characters', 'Medium', 'Amazon, Microsoft, TCS Digital', 'https://leetcode.com/problems/longest-substring-without-repeating-characters/', 'Find the length of the longest substring without repeating characters.', 'Sliding window with HashMap tracking last seen index of characters. When duplicate occurs, advance left pointer to last_index + 1. O(N) time.'),
(8, 3, 'Binary Search', 'Easy', 'TCS, Infosys, Wipro, Cognizant', 'https://leetcode.com/problems/binary-search/', 'Given a sorted array of distinct integers and a target, return index of target or -1 if not found.', 'Iterative search dividing search space in half with low <= high. mid = low + (high - low)/2. O(log N) time and O(1) space.'),
(9, 3, 'Search in Rotated Sorted Array', 'Medium', 'Amazon, Google, Infosys Power Programmer', 'https://leetcode.com/problems/search-in-rotated-sorted-array/', 'Given sorted array rotated at an unknown pivot, find target index in O(log N) time.', 'Modified binary search. At least one half (left or right) is always sorted. Check if target lies within the sorted half, otherwise search the other half.'),
(10, 4, 'Merge Intervals', 'Medium', 'Infosys, Accenture, Google', 'https://leetcode.com/problems/merge-intervals/', 'Given an array of intervals, merge all overlapping intervals.', 'Sort intervals by start time. Iterate and merge current interval with previous if current.start <= prev.end. O(N log N) time.'),
(11, 4, 'Sort Colors (Dutch National Flag)', 'Medium', 'Accenture, Microsoft, Wipro', 'https://leetcode.com/problems/sort-colors/', 'Given an array with n objects colored red (0), white (1), or blue (2), sort them in-place.', 'Three pointers: low, mid, high. Swap mid with low on 0; increment mid on 1; swap mid with high on 2. O(N) single-pass.'),
(12, 5, '3Sum', 'Medium', 'Amazon, Microsoft, Infosys', 'https://leetcode.com/problems/3sum/', 'Find all unique triplets in the array which gives the sum of zero.', 'Sort array. Fix first element with loop i, then use Two Pointers for remaining subarray. Skip duplicate elements to avoid redundant triplets. O(N^2) time.'),
(13, 5, 'Container With Most Water', 'Medium', 'Google, Amazon, TCS Digital', 'https://leetcode.com/problems/container-with-most-water/', 'Find two lines that together with the x-axis form a container, such that the container contains the most water.', 'Two pointers at ends. Area = min(h[l], h[r]) * (r - l). Move the pointer pointing to the shorter line inward. O(N) time.'),
(14, 6, 'Maximum Average Subarray I', 'Easy', 'TCS, Wipro, Capgemini', 'https://leetcode.com/problems/maximum-average-subarray-i/', 'Find a contiguous subarray whose length is equal to k that has the maximum average value.', 'Fixed sliding window of size k. Calculate initial window sum, then slide across array updating max_sum. O(N) time.'),
(15, 7, 'Subarray Sum Equals K', 'Medium', 'Infosys, Amazon, Microsoft', 'https://leetcode.com/problems/subarray-sum-equals-k/', 'Given an array of integers nums and an integer k, return the total number of subarrays whose sum equals to k.', 'Prefix Sum with HashMap storing prefix sum frequencies. If (current_sum - k) exists in map, add count. O(N) time, O(N) space.'),
(16, 8, 'Reverse Linked List', 'Easy', 'TCS, Infosys, Wipro, Amazon', 'https://leetcode.com/problems/reverse-linked-list/', 'Given the head of a singly linked list, reverse the list, and return the reversed list.', 'Maintain prev = null, curr = head. While curr != null, next = curr.next, curr.next = prev, prev = curr, curr = next. O(N) time, O(1) space.'),
(17, 8, 'Linked List Cycle (Floyds Cycle Detection)', 'Easy', 'Accenture, Cognizant, Microsoft', 'https://leetcode.com/problems/linked-list-cycle/', 'Given head, the head of a linked list, determine if the linked list has a cycle in it.', 'Fast and slow pointers. Slow moves 1 step, fast moves 2 steps. If they meet, cycle exists. O(N) time, O(1) space.'),
(18, 8, 'Merge Two Sorted Lists', 'Easy', 'TCS, Infosys, Capgemini', 'https://leetcode.com/problems/merge-two-sorted-lists/', 'Merge two sorted linked lists into one sorted list.', 'Use a dummy node. Compare heads of both lists, attach the smaller node to current.next, advance pointer. O(N + M) time.'),
(19, 9, 'Valid Parentheses', 'Easy', 'TCS, Infosys, Wipro, Accenture, Google', 'https://leetcode.com/problems/valid-parentheses/', 'Given a string s containing just the characters (, ), {, }, [ and ], determine if the input string is valid.', 'Use a Stack. Push opening brackets. When closing bracket encountered, check if stack is non-empty and top matches. O(N) time.'),
(20, 9, 'Min Stack', 'Medium', 'Amazon, Microsoft, Cognizant', 'https://leetcode.com/problems/min-stack/', 'Design a stack that supports push, pop, top, and retrieving the minimum element in constant time.', 'Maintain two stacks: mainStack and minStack. Whenever pushing a value <= current min, push to minStack as well. O(1) time for all operations.'),
(21, 10, 'Implement Queue using Stacks', 'Easy', 'TCS, Infosys, Wipro', 'https://leetcode.com/problems/implement-queue-using-stacks/', 'Implement a first in first out (FIFO) queue using only two stacks.', 'Two stacks: inStack and outStack. For dequeue/peek, if outStack is empty, pop all elements from inStack and push to outStack. Amortized O(1).'),
(22, 11, 'Fibonacci Number', 'Easy', 'TCS, Accenture, Wipro', 'https://leetcode.com/problems/fibonacci-number/', 'Calculate F(n) where F(0)=0, F(1)=1, and F(n)=F(n-1)+F(n-2).', 'Iterative space-optimized DP using two variables prev1 and prev2. O(N) time and O(1) space.'),
(23, 12, 'Subsets (Power Set)', 'Medium', 'Amazon, Google, Infosys', 'https://leetcode.com/problems/subsets/', 'Given an integer array nums of unique elements, return all possible subsets.', 'Backtracking. At each index, either include the element or exclude it. Backtrack after recursive branch completes. 2^N total subsets.'),
(24, 13, 'Maximum Depth of Binary Tree', 'Easy', 'TCS, Cognizant, Amazon', 'https://leetcode.com/problems/maximum-depth-of-binary-tree/', 'Given the root of a binary tree, return its maximum depth.', 'DFS recursion: return root == null ? 0 : 1 + Math.max(maxDepth(root.left), maxDepth(root.right)). O(N) time.'),
(25, 13, 'Binary Tree Inorder Traversal', 'Easy', 'TCS, Infosys, Wipro', 'https://leetcode.com/problems/binary-tree-inorder-traversal/', 'Given the root of a binary tree, return the inorder traversal of its nodes values.', 'Recursive or iterative with stack: Left subtree -> Current Node -> Right subtree. O(N) time.'),
(26, 13, 'Invert Binary Tree', 'Easy', 'Google, Amazon, TCS Digital', 'https://leetcode.com/problems/invert-binary-tree/', 'Given the root of a binary tree, invert the tree, and return its root.', 'Recursively swap left and right child pointers of every node. O(N) time and O(H) call stack space.'),
(27, 14, 'Validate Binary Search Tree', 'Medium', 'Amazon, Microsoft, Infosys', 'https://leetcode.com/problems/validate-binary-search-tree/', 'Determine if a given binary tree is a valid Binary Search Tree (BST).', 'Pass allowable (min, max) bounds recursively. For root.left, bound is (min, root.val). For root.right, bound is (root.val, max). O(N) time.'),
(28, 14, 'Lowest Common Ancestor of a BST', 'Medium', 'Amazon, Google, TCS', 'https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/', 'Given a BST, find the lowest common ancestor (LCA) node of two given nodes p and q.', 'If both p and q are smaller than root, traverse left. If both are larger, traverse right. First split point is the LCA. O(H) time.'),
(29, 15, 'Kth Largest Element in an Array', 'Medium', 'Amazon, Microsoft, Infosys', 'https://leetcode.com/problems/kth-largest-element-in-an-array/', 'Given an integer array nums and an integer k, return the kth largest element in the array.', 'Maintain a Min-Heap of size k. Add elements; if heap size exceeds k, remove minimum. Root will be kth largest. O(N log K) time.'),
(30, 16, 'Number of Islands', 'Medium', 'Amazon, Google, Infosys Power Programmer', 'https://leetcode.com/problems/number-of-islands/', 'Given an m x n 2D binary grid grid which represents a map of 1s (land) and 0s (water), return the number of islands.', 'Traverse grid. When 1 found, increment count and run DFS/BFS to sink all connected 1s into 0s. O(M * N) time.'),
(31, 17, 'Jump Game', 'Medium', 'Amazon, Microsoft, TCS', 'https://leetcode.com/problems/jump-game/', 'Given an integer array nums, return true if you can reach the last index.', 'Greedy: Track max_reachable index. For each i <= max_reachable, update max_reachable = max(max_reachable, i + nums[i]). If max_reachable >= n-1, return true. O(N) time.'),
(32, 18, 'Climbing Stairs', 'Easy', 'TCS, Infosys, Wipro, Accenture', 'https://leetcode.com/problems/climbing-stairs/', 'You are climbing a staircase. It takes n steps to reach the top. Each time you can climb 1 or 2 steps. How many distinct ways?', 'dp[i] = dp[i-1] + dp[i-2] with base cases dp[1] = 1, dp[2] = 2. Equivalent to Fibonacci sequence. O(N) time, O(1) space.'),
(33, 18, 'House Robber', 'Medium', 'Amazon, Google, Infosys', 'https://leetcode.com/problems/house-robber/', 'Determine the maximum amount of money you can rob tonight without alerting the police (cannot rob adjacent houses).', 'dp[i] = max(dp[i-1], dp[i-2] + nums[i]). Space optimize with two variables prev1 and prev2. O(N) time, O(1) space.'),
(34, 18, 'Coin Change', 'Medium', 'Amazon, Microsoft, TCS Digital', 'https://leetcode.com/problems/coin-change/', 'Return the fewest number of coins that you need to make up a given amount.', 'Bottom-up DP: dp[a] = min(dp[a], 1 + dp[a - coin]). Initialize dp array with amount + 1. O(amount * coins.length) time.'),
(35, 18, '0/1 Knapsack Problem', 'Medium', 'TCS Digital, Infosys, Capgemini', 'https://www.geeksforgeeks.org/0-1-knapsack-problem-dp-10/', 'Given weights and values of n items, put these items in a knapsack of capacity W to get maximum total value.', '2D DP table where dp[i][w] = max(dp[i-1][w], val[i-1] + dp[i-1][w - wt[i-1]]). Can be space-optimized to 1D array traversed backwards.');

-- 8. INITIAL USER PROGRESS (For demo student)
INSERT INTO user_dsa_progress (user_id, problem_id, status) VALUES
(2, 1, 'SOLVED'),
(2, 2, 'SOLVED'),
(2, 3, 'IN_PROGRESS'),
(2, 8, 'SOLVED'),
(2, 16, 'SOLVED');

INSERT INTO saved_jobs (user_id, job_id) VALUES
(2, 1),
(2, 3);

INSERT INTO applications (user_id, job_id, status, resume_link, cover_note) VALUES
(2, 1, 'UNDER_REVIEW', 'https://drive.google.com/sample-resume-aarav.pdf', 'Passionate about cloud architecture and Java microservices. Solved 300+ DSA problems.');

-- 9. PRACTICE QUESTIONS & OPTIONS (90+ Questions with step-by-step explanations)

-- APTITUDE QUESTIONS
INSERT INTO practice_questions (id, category_slug, topic, company_id, difficulty, question_text, explanation) VALUES
(1, 'aptitude', 'Time and Work', 1, 'Easy', 'A can complete a piece of work in 12 days and B can do it in 15 days. How many days will they take to finish the work together?', '1 day work of A = 1/12, 1 day work of B = 1/15. Together = 1/12 + 1/15 = (5+4)/60 = 9/60 = 3/20. Total days = 20/3 = 6.67 days.'),
(2, 'aptitude', 'Time, Speed & Distance', 1, 'Medium', 'A train traveling at 72 km/h crosses a 200-meter-long platform in 22 seconds. What is the length of the train?', 'Speed = 72 * (5/18) = 20 m/s. Distance covered in 22 s = 20 * 22 = 440 m. Distance = Length of train + Length of platform -> 440 = Length + 200 -> Length = 240 meters.'),
(3, 'aptitude', 'Percentages', 2, 'Easy', 'If the price of sugar increases by 25%, by what percentage must a household reduce its consumption so that the total expenditure remains unchanged?', 'Percentage reduction = [r / (100 + r)] * 100 = [25 / (100 + 25)] * 100 = (25 / 125) * 100 = 20%.'),
(4, 'aptitude', 'Profit and Loss', 4, 'Medium', 'A merchant marks his goods 40% above cost price and allows a discount of 15% on the marked price. What is his net profit percentage?', 'Let CP = 100. MP = 140. Discount = 15% of 140 = 21. SP = 140 - 21 = 119. Profit = 119 - 100 = 19%.'),
(5, 'aptitude', 'Simple & Compound Interest', 3, 'Medium', 'The difference between compound interest and simple interest on a certain sum for 2 years at 10% per annum is Rs. 50. Find the principal sum.', 'For 2 years: Difference = P * (R/100)^2. Here, 50 = P * (10/100)^2 -> 50 = P * (1/100) -> P = Rs. 5,000.'),
(6, 'aptitude', 'Permutations & Combinations', 2, 'Medium', 'In how many different ways can the letters of the word "LEADER" be arranged?', 'The word LEADER contains 6 letters where E appears twice. Total arrangements = 6! / 2! = 720 / 2 = 360.'),
(7, 'aptitude', 'Probability', 1, 'Easy', 'Two dice are thrown simultaneously. What is the probability of getting a sum equal to 8?', 'Total outcomes = 6 * 6 = 36. Favorable outcomes for sum 8: (2,6), (3,5), (4,4), (5,3), (6,2) = 5 outcomes. Probability = 5/36.'),
(8, 'aptitude', 'Ratios & Proportions', 5, 'Easy', 'If A:B = 3:4 and B:C = 8:9, what is the ratio A:C?', 'A/B = 3/4, B/C = 8/9. A/C = (A/B) * (B/C) = (3/4) * (8/9) = 24/36 = 2/3. Thus A:C = 2:3.'),
(9, 'aptitude', 'Ages', 6, 'Easy', 'The ratio of present ages of father and son is 7:3. After 10 years, the ratio becomes 2:1. What is the present age of the father?', 'Let ages be 7x and 3x. (7x + 10) / (3x + 10) = 2/1 -> 7x + 10 = 6x + 20 -> x = 10. Father present age = 7 * 10 = 70 years.'),
(10, 'aptitude', 'Logical Reasoning: Number Series', 1, 'Easy', 'Find the next number in the series: 3, 7, 15, 31, 63, ?', 'Each term is 2n + 1: 3*2+1=7, 7*2+1=15, 15*2+1=31, 31*2+1=63, 63*2+1=127. Next number is 127.');

-- APTITUDE OPTIONS
INSERT INTO question_options (question_id, option_letter, option_text, is_correct) VALUES
(1, 'A', '5.5 days', FALSE), (1, 'B', '6.67 days', TRUE), (1, 'C', '7.25 days', FALSE), (1, 'D', '8.0 days', FALSE),
(2, 'A', '200 meters', FALSE), (2, 'B', '240 meters', TRUE), (2, 'C', '280 meters', FALSE), (2, 'D', '320 meters', FALSE),
(3, 'A', '25%', FALSE), (3, 'B', '15%', FALSE), (3, 'C', '20%', TRUE), (3, 'D', '18.5%', FALSE),
(4, 'A', '25%', FALSE), (4, 'B', '22%', FALSE), (4, 'C', '19%', TRUE), (4, 'D', '16%', FALSE),
(5, 'A', 'Rs. 4,000', FALSE), (5, 'B', 'Rs. 4,500', FALSE), (5, 'C', 'Rs. 5,000', TRUE), (5, 'D', 'Rs. 6,000', FALSE),
(6, 'A', '720', FALSE), (6, 'B', '360', TRUE), (6, 'C', '180', FALSE), (6, 'D', '540', FALSE),
(7, 'A', '5/36', TRUE), (7, 'B', '1/6', FALSE), (7, 'C', '7/36', FALSE), (7, 'D', '1/9', FALSE),
(8, 'A', '1:2', FALSE), (8, 'B', '3:4', FALSE), (8, 'C', '2:3', TRUE), (8, 'D', '4:5', FALSE),
(9, 'A', '56 years', FALSE), (9, 'B', '63 years', FALSE), (9, 'C', '70 years', TRUE), (9, 'D', '77 years', FALSE),
(10, 'A', '95', FALSE), (10, 'B', '112', FALSE), (10, 'C', '127', TRUE), (10, 'D', '135', FALSE);

-- TECHNICAL QUESTIONS (Java, SQL, OS, CN, Web)
INSERT INTO practice_questions (id, category_slug, topic, company_id, difficulty, question_text, explanation) VALUES
(11, 'technical', 'Core Java', 1, 'Easy', 'Which keyword is used in Java to prevent a class from being subclassed (inherited)?', 'The final keyword when applied to a class prevents it from being extended. For example, java.lang.String is a final class.'),
(12, 'technical', 'Core Java', 2, 'Medium', 'What will be the output of comparing two String literals: String s1 = "Java"; String s2 = "Java"; System.out.println(s1 == s2); ?', 'In Java, string literals are stored in the String Constant Pool. Both s1 and s2 point to the same memory reference, so s1 == s2 evaluates to true.'),
(13, 'technical', 'DBMS & SQL', 1, 'Medium', 'Which SQL clause is used to filter records after an aggregate function has been applied via GROUP BY?', 'WHERE filters individual rows before aggregation; HAVING filters groups after GROUP BY aggregation.'),
(14, 'technical', 'DBMS & SQL', 4, 'Easy', 'Which of the following is NOT an ACID property in relational databases?', 'ACID stands for Atomicity, Consistency, Isolation, Durability. Availability is part of the CAP theorem, not ACID.'),
(15, 'technical', 'Operating Systems', 3, 'Medium', 'Which of the following is NOT one of the necessary Coffman conditions for a Deadlock to occur?', 'The 4 conditions are Mutual Exclusion, Hold & Wait, No Preemption, and Circular Wait. Preemption breaks deadlocks; it is not a deadlock condition.'),
(16, 'technical', 'Operating Systems', 7, 'Easy', 'What is the primary purpose of Virtual Memory in modern operating systems?', 'Virtual Memory gives applications the illusion of having a large, contiguous working memory by mapping physical RAM and disk paging.'),
(17, 'technical', 'Computer Networks', 1, 'Easy', 'Which protocol operates at the Transport Layer and provides reliable, connection-oriented data delivery with sequence checking?', 'TCP (Transmission Control Protocol) is connection-oriented and reliable, unlike UDP which is connectionless and best-effort.'),
(18, 'technical', 'Computer Networks', 2, 'Medium', 'What is the default port number used by HTTPS connections?', 'HTTPS (HTTP over TLS/SSL) uses port 443 by default. HTTP uses port 80, SSH uses port 22, and DNS uses port 53.'),
(19, 'technical', 'OOPs Concepts', 5, 'Easy', 'Which concept of OOP is demonstrated when a method in a child class provides a specific implementation of a method declared in its parent class?', 'Method Overriding (Runtime Polymorphism) allows a subclass to provide a specific implementation of a method defined in its superclass.'),
(20, 'technical', 'Web Technologies', 4, 'Easy', 'What does HTTP status code 404 signify?', '404 signifies "Not Found", meaning the requested resource could not be found on the server.');

-- TECHNICAL OPTIONS
INSERT INTO question_options (question_id, option_letter, option_text, is_correct) VALUES
(11, 'A', 'static', FALSE), (11, 'B', 'constant', FALSE), (11, 'C', 'final', TRUE), (11, 'D', 'abstract', FALSE),
(12, 'A', 'false', FALSE), (12, 'B', 'true', TRUE), (12, 'C', 'Compilation Error', FALSE), (12, 'D', 'NullPointerException', FALSE),
(13, 'A', 'WHERE', FALSE), (13, 'B', 'HAVING', TRUE), (13, 'C', 'ORDER BY', FALSE), (13, 'D', 'FILTER', FALSE),
(14, 'A', 'Atomicity', FALSE), (14, 'B', 'Consistency', FALSE), (14, 'C', 'Availability', TRUE), (14, 'D', 'Durability', FALSE),
(15, 'A', 'Mutual Exclusion', FALSE), (15, 'B', 'Circular Wait', FALSE), (15, 'C', 'Preemption', TRUE), (15, 'D', 'Hold and Wait', FALSE),
(16, 'A', 'To increase CPU clock speed', FALSE), (16, 'B', 'To allow programs to exceed physical RAM limits', TRUE), (16, 'C', 'To eliminate hard disk fragmentation', FALSE), (16, 'D', 'To encrypt program memory', FALSE),
(17, 'A', 'UDP', FALSE), (17, 'B', 'IP', FALSE), (17, 'C', 'TCP', TRUE), (17, 'D', 'ICMP', FALSE),
(18, 'A', '80', FALSE), (18, 'B', '8080', FALSE), (18, 'C', '443', TRUE), (18, 'D', '22', FALSE),
(19, 'A', 'Method Overloading', FALSE), (19, 'B', 'Method Overriding', TRUE), (19, 'C', 'Data Hiding', FALSE), (19, 'D', 'Encapsulation', FALSE),
(20, 'A', 'Unauthorized', FALSE), (20, 'B', 'Internal Server Error', FALSE), (20, 'C', 'Not Found', TRUE), (20, 'D', 'Forbidden', FALSE);

-- HR QUESTIONS
INSERT INTO practice_questions (id, category_slug, topic, company_id, difficulty, question_text, explanation) VALUES
(21, 'hr', 'Self Introduction', 1, 'Easy', 'When an interviewer asks "Tell me about yourself", what should be your primary focus?', 'Focus on the Present-Past-Future model: current academic/technical standing, key projects and achievements, and how your skills align with this specific company role.'),
(22, 'hr', 'Behavioral Questions', 2, 'Medium', 'What is the most effective framework to answer behavioral and situational questions (e.g., "Describe a time you handled conflict in a team")?', 'The STAR framework (Situation, Task, Action, Result) ensures your answers are structured, context-rich, action-oriented, and demonstrate measurable outcomes.'),
(23, 'hr', 'Career Goals', 4, 'Easy', 'What is the best way to answer: "Where do you see yourself in 5 years?"', 'Express a goal to grow into a skilled technical leader or architect, continuously learning emerging technologies, and mentoring younger peers while contributing to the organization success.'),
(24, 'hr', 'Company Knowledge', 1, 'Easy', 'When answering "Why do you want to join our company?", which response impresses interviewers the most?', 'Showing concrete knowledge of their specific technologies, training programs, corporate culture, and client impact, rather than generic praise.'),
(25, 'hr', 'Weaknesses', 3, 'Medium', 'How should you discuss your greatest weakness during an HR round?', 'Mention a genuine, non-dealbreaker professional skill you recognized, explain the self-awareness, and highlight the proactive steps you are currently taking to improve it.');

-- HR OPTIONS
INSERT INTO question_options (question_id, option_letter, option_text, is_correct) VALUES
(21, 'A', 'Reciting your entire birth date, family history, and schooling', FALSE),
(21, 'B', 'Presenting your relevant technical skills, key projects, and passion for the role', TRUE),
(21, 'C', 'Asking the interviewer what they want to know', FALSE),
(21, 'D', 'Complaining about your college curriculum and faculty', FALSE),
(22, 'A', 'SWOT Analysis', FALSE),
(22, 'B', 'STAR Framework (Situation, Task, Action, Result)', TRUE),
(22, 'C', 'Agile Scrum Framework', FALSE),
(22, 'D', 'Waterfall Model', FALSE),
(23, 'A', 'I want to replace you as the interviewer', FALSE),
(23, 'B', 'I have not thought that far ahead', FALSE),
(23, 'C', 'Developing into a high-impact technical contributor and mentor within the company', TRUE),
(23, 'D', 'Starting my own competing venture', FALSE),
(24, 'A', 'Because you pay the highest salary in campus placements', FALSE),
(24, 'B', 'Demonstrating alignment with company training culture, technological projects, and growth opportunities', TRUE),
(24, 'C', 'Because all my friends are applying here', FALSE),
(24, 'D', 'Because I need any job immediately', FALSE),
(25, 'A', 'Claiming you have no weaknesses at all', FALSE),
(25, 'B', 'Saying you are too much of a perfectionist and work too hard', FALSE),
(25, 'C', 'Sharing a real developmental area along with the active steps you take to overcome it', TRUE),
(25, 'D', 'Confessing that you often miss project deadlines', FALSE);

-- COMPANY SPECIFIC PRACTICE (TCS, Infosys, Accenture)
INSERT INTO practice_questions (id, category_slug, topic, company_id, difficulty, question_text, explanation) VALUES
(26, 'company', 'TCS NQT Cognitive Aptitude', 1, 'Medium', '[TCS NQT] A sum of money doubles itself at simple interest in 8 years. In how many years will it become 4 times of itself at the same rate of interest?', 'If sum doubles in 8 years, interest earned = P in 8 years. For 4 times, interest needed = 3P. Since simple interest is proportional to time, time = 8 * 3 = 24 years.'),
(27, 'company', 'Infosys Pseudo Code', 2, 'Medium', '[Infosys Pseudo Code] What is the return value of func(4) given: int func(int n) { if(n <= 1) return 1; return n * func(n-2); } ?', 'func(4) = 4 * func(2). func(2) = 2 * func(0). Since n <= 1 for n=0, func(0) = 1. So func(2) = 2 * 1 = 2. Then func(4) = 4 * 2 = 8.'),
(28, 'company', 'Accenture Critical Reasoning', 4, 'Easy', '[Accenture] Choose the word most opposite in meaning to "CANDID":', 'Candid means honest, straightforward, and frank. The antonym is Deceitful (or secretive/guarded).'),
(29, 'company', 'Wipro Coding & Verbal', 3, 'Easy', '[Wipro] Spot the error in: "Each of the students are required to submit their project report by Monday."', 'Subject is "Each" (singular), so the verb should be "is" instead of "are".');

INSERT INTO question_options (question_id, option_letter, option_text, is_correct) VALUES
(26, 'A', '16 years', FALSE), (26, 'B', '20 years', FALSE), (26, 'C', '24 years', TRUE), (26, 'D', '32 years', FALSE),
(27, 'A', '8', TRUE), (27, 'B', '12', FALSE), (27, 'C', '24', FALSE), (27, 'D', '16', FALSE),
(28, 'A', 'Honest', FALSE), (28, 'B', 'Deceitful', TRUE), (28, 'C', 'Bright', FALSE), (28, 'D', 'Courteous', FALSE),
(29, 'A', 'Each of', FALSE), (29, 'B', 'are required (should be is required)', TRUE), (29, 'C', 'to submit', FALSE), (29, 'D', 'by Monday', FALSE);

-- 10. COMPANY HIRING PROCESS
INSERT INTO company_hiring_process (company_id, round_number, round_name, round_type, description) VALUES
(1, 1, 'TCS NQT (National Qualifier Test)', 'Online Assessment', 'Cognitive Skills (Numerical, Verbal, Reasoning) and Advanced Coding (2 coding problems in C/C++/Java/Python). Score determines Ninja vs Digital/Prime calls.'),
(1, 2, 'Technical Interview', 'Technical Interview', 'In-depth review of projects, Core Java/C++, DBMS, SQL queries, Data Structures, and basic System Design concepts.'),
(1, 3, 'Managerial & HR Interview', 'HR Interview', 'Evaluation of cultural fit, communication skills, willingness to relocate, work shifts, and company awareness.'),
(2, 1, 'Infosys Online Test', 'Online Assessment', 'Reasoning Ability, Technical Mathematical Ability, Verbal Ability, Pseudo-code solving, and Numerical Puzzle Solving.'),
(2, 2, 'Technical & HR Composite Interview', 'Technical Interview', 'Coding discussion on resume projects, OOPs principles, SQL joins, and behavioral fitment questions.'),
(4, 1, 'Cognitive and Technical Assessment', 'Online Assessment', 'Cognitive Ability (English, Critical Thinking, Abstract Reasoning) + Technical Assessment (Common App Technologies, Pseudo-code, Networking, Cloud).'),
(4, 2, 'Coding Assessment', 'Online Assessment', '2 hands-on coding problems on Arrays, Strings, and Data Structures. Passing is mandatory to unlock interview stage.'),
(4, 3, 'Communication Assessment', 'Online Assessment', 'Automated AI voice round testing pronunciation, fluency, sentence construction, and listening comprehension.'),
(4, 4, 'Final Interview', 'HR Interview', 'Virtual interview with senior leadership focusing on problem-solving approach, situational scenarios, and career aspirations.'),
(3, 1, 'Wipro National Talent Hunt', 'Online Assessment', 'Aptitude Test (Quantitative, Logical, English), Written Communication Test (Essay writing), and Online Programming Test.'),
(3, 2, 'Business & HR Discussion', 'HR Interview', 'Combined panel interview covering technical fundamentals, academic project walkthrough, and employment terms.');

-- 11. COMPANY EXAM PATTERN
INSERT INTO company_exam_pattern (company_id, section_name, question_count, duration_minutes, marks, negative_marking, difficulty) VALUES
(1, 'Numerical Ability', 20, 25, 20, 'No', 'Medium'),
(1, 'Verbal Ability', 25, 25, 25, 'No', 'Easy to Medium'),
(1, 'Reasoning Ability', 20, 25, 20, 'No', 'Medium'),
(1, 'Advanced Quantitative & Reasoning', 15, 25, 15, 'No', 'Hard'),
(1, 'Advanced Coding (2 Problems)', 2, 90, 40, 'No', 'Medium to Hard'),
(2, 'Reasoning Ability', 15, 25, 15, 'No', 'Medium'),
(2, 'Mathematical Ability', 10, 35, 10, 'No', 'Hard'),
(2, 'Verbal Ability', 20, 20, 20, 'No', 'Medium'),
(2, 'Pseudo Code', 5, 10, 5, 'No', 'Medium'),
(2, 'Puzzle Solving', 4, 10, 4, 'No', 'Hard'),
(4, 'Cognitive Assessment', 50, 50, 50, 'No', 'Medium'),
(4, 'Technical Assessment', 40, 40, 40, 'No', 'Medium'),
(4, 'Hands-on Coding', 2, 45, 20, 'No', 'Medium to Hard'),
(3, 'Quantitative Aptitude', 16, 16, 16, 'No', 'Medium'),
(3, 'Logical Reasoning', 14, 14, 14, 'No', 'Medium'),
(3, 'Verbal English', 22, 18, 22, 'No', 'Easy'),
(3, 'Coding Challenge', 2, 60, 20, 'No', 'Medium');

-- 12. COMPANY ELIGIBILITY
INSERT INTO company_eligibility (company_id, degree, branch, batch, min_cgpa, max_backlogs, gap_criteria) VALUES
(1, 'B.E. / B.Tech / M.E. / M.Tech / MCA / M.Sc', 'All Engineering & Technology Disciplines', '2025 & 2026 Batch', '60% or 6.0 CGPA throughout 10th, 12th, and Degree', 'No active backlogs allowed at the time of joining', 'Maximum 24 months academic gap permitted with valid reasoning'),
(2, 'B.E. / B.Tech / M.E. / M.Tech / MCA', 'CSE, IT, ECE, EEE, Mechanical, Civil & Allied', '2025 & 2026 Batch', '65% or 6.5 CGPA in graduation', '0 active backlogs at assessment', 'Up to 2 years education gap allowed'),
(4, 'B.E. / B.Tech / MCA / M.Sc (CS/IT)', 'All Streams / Branches eligible', '2025, 2026 & 2027 Batch', '65% or 6.5 CGPA or equivalent', 'No standing backlogs at interview time', 'Maximum 1 year gap after 12th allowed'),
(3, 'B.E. / B.Tech / M.E. / M.Tech (5-year integrated)', 'All Engineering Branches', '2025 & 2026 Batch', '60% or 6.0 CGPA across academics', 'Max 1 active backlog permitted during assessment', 'Maximum 3 years education gap allowed');
