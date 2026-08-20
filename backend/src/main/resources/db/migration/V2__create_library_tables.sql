CREATE TABLE books (
    id UUID PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    isbn VARCHAR(20) UNIQUE,
    description TEXT,
    cover_url VARCHAR(500),
    published_year SMALLINT,
    page_count INTEGER,
    CONSTRAINT books_published_year_check CHECK (published_year BETWEEN 1000 AND 9999),
    CONSTRAINT books_page_count_check CHECK (page_count IS NULL OR page_count > 0)
);

CREATE TABLE book_authors (
    book_id UUID NOT NULL REFERENCES books(id) ON DELETE CASCADE,
    author_name VARCHAR(150) NOT NULL,
    author_order INTEGER NOT NULL,
    PRIMARY KEY (book_id, author_order)
);

CREATE TABLE library_entries (
    id UUID PRIMARY KEY,
    book_id UUID NOT NULL UNIQUE REFERENCES books(id) ON DELETE CASCADE,
    status VARCHAR(30) NOT NULL,
    current_page INTEGER NOT NULL DEFAULT 0,
    rating SMALLINT,
    notes TEXT,
    added_at TIMESTAMP WITH TIME ZONE NOT NULL,
    started_at DATE,
    finished_at DATE,
    CONSTRAINT library_entries_status_check CHECK (status IN ('WANT_TO_READ', 'READING', 'FINISHED', 'ABANDONED')),
    CONSTRAINT library_entries_current_page_check CHECK (current_page >= 0),
    CONSTRAINT library_entries_rating_check CHECK (rating IS NULL OR rating BETWEEN 1 AND 5)
);

CREATE TABLE library_entry_tags (
    library_entry_id UUID NOT NULL REFERENCES library_entries(id) ON DELETE CASCADE,
    tag VARCHAR(50) NOT NULL,
    PRIMARY KEY (library_entry_id, tag)
);

CREATE INDEX library_entries_status_idx ON library_entries(status);
CREATE INDEX books_title_idx ON books(title);

