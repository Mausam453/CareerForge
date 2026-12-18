-- ==========================================================
-- CareerForge Relational Database Schema
-- Compatible with MySQL 8.0+ and SQL ANSI Standards
-- ==========================================================

CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    salt VARCHAR(64) NOT NULL,
    phone VARCHAR(20),
    college VARCHAR(150),
    degree VARCHAR(100),
    branch VARCHAR(100),
    grad_year INT,
    skills TEXT,
    role VARCHAR(20) DEFAULT 'STUDENT',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS admins (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    department VARCHAR(100) DEFAULT 'Placements & Careers',
    access_level VARCHAR(50) DEFAULT 'SUPER_ADMIN',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_admin_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS companies (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    logo_url VARCHAR(255),
    industry VARCHAR(100) NOT NULL,
    website VARCHAR(255),
    careers_url VARCHAR(255),
    description TEXT,
    headquarters VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS jobs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    company_id INT,
    company_name VARCHAR(100) NOT NULL,
    title VARCHAR(150) NOT NULL,
    description TEXT NOT NULL,
    responsibilities TEXT,
    required_skills TEXT,
    location VARCHAR(100) NOT NULL,
    work_mode VARCHAR(50) NOT NULL, -- In-Office, Hybrid, Remote
    job_type VARCHAR(50) NOT NULL,  -- Full-Time, Internship, Contract
    experience VARCHAR(50) NOT NULL,
    salary VARCHAR(100) NOT NULL,
    eligible_batch VARCHAR(100) NOT NULL,
    deadline DATE,
    status VARCHAR(20) DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_job_company FOREIGN KEY (company_id) REFERENCES companies(id) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS applications (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    job_id INT NOT NULL,
    status VARCHAR(50) DEFAULT 'APPLIED', -- APPLIED, UNDER_REVIEW, SHORTLISTED, REJECTED
    resume_link VARCHAR(255),
    cover_note TEXT,
    applied_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_app_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_app_job FOREIGN KEY (job_id) REFERENCES jobs(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS saved_jobs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    job_id INT NOT NULL,
    saved_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_saved_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_saved_job FOREIGN KEY (job_id) REFERENCES jobs(id) ON DELETE CASCADE,
    CONSTRAINT uq_user_job UNIQUE (user_id, job_id)
);

CREATE TABLE IF NOT EXISTS preparation_categories (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    slug VARCHAR(50) NOT NULL UNIQUE,
    icon VARCHAR(50),
    description TEXT
);

CREATE TABLE IF NOT EXISTS notes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    category_id INT NOT NULL,
    topic_name VARCHAR(150) NOT NULL,
    easy_explanation TEXT NOT NULL,
    important_concepts TEXT NOT NULL,
    examples TEXT,
    interview_tips TEXT,
    faqs TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_note_cat FOREIGN KEY (category_id) REFERENCES preparation_categories(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS dsa_topics (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    order_index INT DEFAULT 0
);

CREATE TABLE IF NOT EXISTS dsa_problems (
    id INT AUTO_INCREMENT PRIMARY KEY,
    topic_id INT NOT NULL,
    title VARCHAR(150) NOT NULL,
    difficulty VARCHAR(20) NOT NULL, -- Easy, Medium, Hard
    company_tags VARCHAR(255),
    problem_url VARCHAR(255),
    description TEXT,
    solution_approach TEXT,
    CONSTRAINT fk_dsa_topic FOREIGN KEY (topic_id) REFERENCES dsa_topics(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS user_dsa_progress (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    problem_id INT NOT NULL,
    status VARCHAR(30) DEFAULT 'NOT_STARTED', -- NOT_STARTED, IN_PROGRESS, SOLVED
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_prog_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_prog_problem FOREIGN KEY (problem_id) REFERENCES dsa_problems(id) ON DELETE CASCADE,
    CONSTRAINT uq_user_problem UNIQUE (user_id, problem_id)
);

CREATE TABLE IF NOT EXISTS practice_questions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    category_slug VARCHAR(50) NOT NULL,
    topic VARCHAR(100) NOT NULL,
    company_id INT,
    difficulty VARCHAR(20) DEFAULT 'Medium',
    question_text TEXT NOT NULL,
    explanation TEXT NOT NULL,
    CONSTRAINT fk_question_comp FOREIGN KEY (company_id) REFERENCES companies(id) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS question_options (
    id INT AUTO_INCREMENT PRIMARY KEY,
    question_id INT NOT NULL,
    option_letter CHAR(1) NOT NULL,
    option_text TEXT NOT NULL,
    is_correct BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT fk_opt_question FOREIGN KEY (question_id) REFERENCES practice_questions(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS practice_attempts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    category_slug VARCHAR(50) NOT NULL,
    total_questions INT NOT NULL,
    correct_answers INT NOT NULL,
    score_percentage DECIMAL(5,2) NOT NULL,
    attempted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_attempt_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS user_prep_progress (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    note_id INT NOT NULL,
    is_completed BOOLEAN DEFAULT FALSE,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_user_note_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_user_note_note FOREIGN KEY (note_id) REFERENCES notes(id) ON DELETE CASCADE,
    CONSTRAINT uq_user_note UNIQUE (user_id, note_id)
);

CREATE TABLE IF NOT EXISTS bookmarks (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    note_id INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_bm_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_bm_note FOREIGN KEY (note_id) REFERENCES notes(id) ON DELETE CASCADE,
    CONSTRAINT uq_user_bm UNIQUE (user_id, note_id)
);

CREATE TABLE IF NOT EXISTS company_hiring_process (
    id INT AUTO_INCREMENT PRIMARY KEY,
    company_id INT NOT NULL,
    round_number INT NOT NULL,
    round_name VARCHAR(100) NOT NULL,
    round_type VARCHAR(50) NOT NULL, -- Online Assessment, Technical Interview, HR Interview
    description TEXT NOT NULL,
    CONSTRAINT fk_proc_comp FOREIGN KEY (company_id) REFERENCES companies(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS company_exam_pattern (
    id INT AUTO_INCREMENT PRIMARY KEY,
    company_id INT NOT NULL,
    section_name VARCHAR(100) NOT NULL,
    question_count INT NOT NULL,
    duration_minutes INT NOT NULL,
    marks INT NOT NULL,
    negative_marking VARCHAR(50) DEFAULT 'No',
    difficulty VARCHAR(50) DEFAULT 'Medium',
    CONSTRAINT fk_pat_comp FOREIGN KEY (company_id) REFERENCES companies(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS company_eligibility (
    id INT AUTO_INCREMENT PRIMARY KEY,
    company_id INT NOT NULL,
    degree VARCHAR(150) NOT NULL,
    branch VARCHAR(255) NOT NULL,
    batch VARCHAR(100) NOT NULL,
    min_cgpa VARCHAR(50) NOT NULL,
    max_backlogs VARCHAR(50) NOT NULL,
    gap_criteria VARCHAR(100) NOT NULL,
    CONSTRAINT fk_elig_comp FOREIGN KEY (company_id) REFERENCES companies(id) ON DELETE CASCADE
);
