-- DROP TABLES IN CORRECT ORDER (To avoid FK constraints errors)
DROP TABLE IF EXISTS transactions;
DROP TABLE IF EXISTS notif_settings;
DROP TABLE IF EXISTS notifications;
DROP TABLE IF EXISTS savings_goals;
DROP TABLE IF EXISTS categories;
DROP TABLE IF EXISTS accounts;
DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS articles;

-- 1. USERS
CREATE TABLE users (
    id UNIQUEIDENTIFIER PRIMARY KEY DEFAULT NEWID(),
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255),
    password_hash VARCHAR(255),
    phone VARCHAR(50),
    dob DATE,
    pin VARCHAR(10)
);

-- 2. ACCOUNTS
CREATE TABLE accounts (
    id UNIQUEIDENTIFIER PRIMARY KEY DEFAULT NEWID(),
    user_id UNIQUEIDENTIFIER NOT NULL,
    name VARCHAR(255),
    type VARCHAR(255),
    balance DECIMAL(19, 2),
    currency VARCHAR(10),
    created_at DATETIME2,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

-- 3. NOTIF SETTINGS
CREATE TABLE notif_settings (
    user_id UNIQUEIDENTIFIER PRIMARY KEY,
    general_notif BIT,
    email VARCHAR(255),
    budget_alert BIT,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

-- 4. NOTIFICATIONS
CREATE TABLE notifications (
    id UNIQUEIDENTIFIER PRIMARY KEY DEFAULT NEWID(),
    user_id UNIQUEIDENTIFIER NOT NULL,
    title VARCHAR(255),
    message VARCHAR(MAX),
    is_read BIT DEFAULT 0,
    timestamp DATETIME2,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

-- 5. CATEGORIES
CREATE TABLE categories (
    id UNIQUEIDENTIFIER PRIMARY KEY DEFAULT NEWID(),
    account_id UNIQUEIDENTIFIER,
    name VARCHAR(255),
    type VARCHAR(50),
    icon VARCHAR(255),
    FOREIGN KEY (account_id) REFERENCES accounts(id)
);

-- 6. SAVINGS GOALS
CREATE TABLE savings_goals (
    id UNIQUEIDENTIFIER PRIMARY KEY DEFAULT NEWID(),
    account_id UNIQUEIDENTIFIER,
    title VARCHAR(255),
    target_amount DECIMAL(19, 2),
    saved_amount DECIMAL(19, 2),
    deadline DATETIME2,
    status VARCHAR(50),
    color_code VARCHAR(20),
    created_at DATETIME2,
    FOREIGN KEY (account_id) REFERENCES accounts(id)
);

-- 7. TRANSACTIONS
CREATE TABLE transactions (
    id UNIQUEIDENTIFIER PRIMARY KEY DEFAULT NEWID(),
    account_id UNIQUEIDENTIFIER NOT NULL,
    category_id UNIQUEIDENTIFIER,
    savings_goal_id UNIQUEIDENTIFIER,
    amount DECIMAL(19, 2),
    type VARCHAR(50),
    title VARCHAR(255),
    note VARCHAR(MAX),
    date DATETIME2,
    FOREIGN KEY (account_id) REFERENCES accounts(id),
    FOREIGN KEY (category_id) REFERENCES categories(id),
    FOREIGN KEY (savings_goal_id) REFERENCES savings_goals(id)
);

-- 8. ARTICLES
CREATE TABLE articles (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    title VARCHAR(255),
    category VARCHAR(100),
    content VARCHAR(MAX),
    image_url VARCHAR(255), -- This column is missing in your actual DB
    author VARCHAR(255),
    published_at DATETIME2
);