-- 1. USER
INSERT INTO users (id, name, email, password_hash, phone, dob, pin)
VALUES
('9A570392-8610-4829-92F6-583B95079839', 'Budi Santoso', 'budi@finansee.com', '$2a$10$DUMMY', '08123456789', '1995-05-20', '123456');

-- 2. ACCOUNT (!!! THIS IS THE ID FOR FRONTEND !!!)
-- ID: 3C905599-8137-47D8-BD98-752119106096
INSERT INTO accounts (id, user_id, name, type, balance, currency, created_at)
VALUES
('3C905599-8137-47D8-BD98-752119106096', '9A570392-8610-4829-92F6-583B95079839', 'Dompet Utama', 'CASH', 15000000, 'IDR', GETDATE());

-- 3. CATEGORIES
INSERT INTO categories (id, account_id, name, type, icon)
VALUES ('D718471F-3408-412E-8A52-717D3157B576', '3C905599-8137-47D8-BD98-752119106096', 'Gaji', 'INCOME', 'wallet');

INSERT INTO categories (id, account_id, name, type, icon)
VALUES ('E2325056-5905-4089-B092-23719C281F15', '3C905599-8137-47D8-BD98-752119106096', 'Makan', 'EXPENSE', 'food');

-- 4. TRANSACTIONS
INSERT INTO transactions (id, account_id, category_id, amount, type, title, note, date)
VALUES ('1B668B25-9989-4D6D-9155-2313F2913501', '3C905599-8137-47D8-BD98-752119106096', 'D718471F-3408-412E-8A52-717D3157B576', 15000000, 'INCOME', 'Gaji', 'Bulanan', GETDATE());

INSERT INTO transactions (id, account_id, category_id, amount, type, title, note, date)
VALUES ('55A6701B-2C56-4D30-8041-356066264A72', '3C905599-8137-47D8-BD98-752119106096', 'E2325056-5905-4089-B092-23719C281F15', 50000, 'EXPENSE', 'Makan Siang', 'Enak', DATEADD(day, -1, GETDATE()));