package online.book.store.bookstore.repository.book;

import static org.assertj.core.api.Assertions.assertThat;
import java.math.BigDecimal;
import java.util.Set;
import online.book.store.bookstore.model.Book;
import online.book.store.bookstore.model.Category;
import online.book.store.bookstore.repository.category.CategoryRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    @DisplayName("Find all books by category id")
    void findAllByCategoryId_IdisCorrect_ReturnsBooks() {
        Category fantasyCategory = createCategory("Fantasy", "Fantasy books");
        Category scienceCategory = createCategory("Science", "Science books");
        Book firstFantasyBook = createBook("Text book first", "Test author first",
                "9780000000001", fantasyCategory);
        Book secondFantasyBook = createBook("Text book second",
                "Test author second", "9780000000002", fantasyCategory);
        createBook("Text book third", "Test author third",
                "9780000000003", scienceCategory);

        categoryRepository.flush();
        bookRepository.flush();

        Page<Book> actual = bookRepository.findAllByCategoryId(
                fantasyCategory.getId(), Pageable.unpaged());

        assertThat(actual.getContent())
                .hasSize(2)
                .extracting(Book::getId)
                .containsExactlyInAnyOrder(firstFantasyBook.getId(), secondFantasyBook.getId());
    }

    private Category createCategory(String name, String description) {
        Category category = new Category();
        category.setName(name);
        category.setDescription(description);
        return categoryRepository.save(category);
    }

    private Book createBook(String title, String author, String isbn, Category category) {
        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setIsbn(isbn);
        book.setPrice(BigDecimal.TEN);
        book.setCategories(Set.of(category));
        return bookRepository.save(book);
    }
}
