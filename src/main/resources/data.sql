INSERT INTO authors (id, name, email, country) VALUES
(1, 'J. K. Rowling', 'rowling@example.com', 'United Kingdom'),
(2, 'George Orwell', 'orwell@example.com', 'United Kingdom'),
(3, 'Jane Austen', 'austen@example.com', 'United Kingdom'),
(4, 'Mark Twain', 'twain@example.com', 'United States'),
(5, 'R. K. Narayan', 'narayan@example.com', 'India'),
(6, 'Agatha Christie', 'christie@example.com', 'United Kingdom'),
(7, 'Chinua Achebe', 'achebe@example.com', 'Nigeria'),
(8, 'Haruki Murakami', 'murakami@example.com', 'Japan'),
(9, 'Toni Morrison', 'morrison@example.com', 'United States'),
(10, 'Paulo Coelho', 'coelho@example.com', 'Brazil');

INSERT INTO books (id, title, isbn, genre, price, author_id) VALUES
(1, 'Harry Potter and the Philosopher''s Stone', '9780747532699', 'Fantasy', 499.00, 1),
(2, '1984', '9780451524935', 'Dystopian', 299.00, 2),
(3, 'Pride and Prejudice', '9780141439518', 'Classic', 249.00, 3),
(4, 'Adventures of Huckleberry Finn', '9780486280615', 'Adventure', 275.00, 4),
(5, 'The Guide', '9788185986175', 'Fiction', 220.00, 5),
(6, 'Murder on the Orient Express', '9780062693662', 'Mystery', 350.00, 6),
(7, 'Things Fall Apart', '9780385474542', 'Historical Fiction', 325.00, 7),
(8, 'Norwegian Wood', '9780375704024', 'Literary Fiction', 399.00, 8),
(9, 'Beloved', '9781400033416', 'Historical Fiction', 375.00, 9),
(10, 'The Alchemist', '9780061122415', 'Fiction', 280.00, 10);

ALTER TABLE authors ALTER COLUMN id RESTART WITH 11;
ALTER TABLE books ALTER COLUMN id RESTART WITH 11;
