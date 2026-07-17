INSERT INTO books (id, title, author, isbn, price, description, cover_image, is_deleted)
VALUES (201, 'Text book first', 'Test author first', '9780000000001', 45.00,
        'Text description first', 'https://example.com/text-book-first.jpg', false),
       (202, 'Text book second', 'Test author second', '9780000000002', 50.00,
        'Text description second', 'https://example.com/text-book-second.jpg', false);

INSERT INTO books_categories (book_id, category_id)
VALUES (201, 101),
       (202, 101);
