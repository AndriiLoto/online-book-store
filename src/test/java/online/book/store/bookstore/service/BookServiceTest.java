package online.book.store.bookstore.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import online.book.store.bookstore.dto.book.BookDto;
import online.book.store.bookstore.dto.book.BookDtoWithoutCategoryIds;
import online.book.store.bookstore.dto.book.BookSearchParameters;
import online.book.store.bookstore.dto.book.CreateBookRequestDto;
import online.book.store.bookstore.exception.EntityNotFoundException;
import online.book.store.bookstore.mapper.BookMapper;
import online.book.store.bookstore.model.Book;
import online.book.store.bookstore.repository.book.BookRepository;
import online.book.store.bookstore.repository.book.BookSpecificationBuilder;
import online.book.store.bookstore.service.impl.BookServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {
    private static final Long BOOK_ID = 1L;
    private static final Long CATEGORY_ID = 2L;

    @Mock
    private BookRepository bookRepository;

    @Mock
    private BookMapper bookMapper;

    @Mock
    private BookSpecificationBuilder bookSpecificationBuilder;

    @InjectMocks
    private BookServiceImpl bookService;

    private Book book;
    private BookDto bookDto;
    private CreateBookRequestDto requestDto;

    @BeforeEach
    void setUp() {
        book = new Book();
        book.setId(BOOK_ID);
        book.setTitle("Text book first");
        book.setAuthor("Test author first");
        book.setIsbn("9780000000001");
        book.setPrice(BigDecimal.valueOf(45));

        bookDto = new BookDto();
        bookDto.setId(BOOK_ID);
        bookDto.setTitle(book.getTitle());
        bookDto.setAuthor(book.getAuthor());
        bookDto.setIsbn(book.getIsbn());
        bookDto.setPrice(book.getPrice());
        bookDto.setCategoryIds(Set.of(CATEGORY_ID));

        requestDto = new CreateBookRequestDto();
        requestDto.setTitle(book.getTitle());
        requestDto.setAuthor(book.getAuthor());
        requestDto.setIsbn(book.getIsbn());
        requestDto.setPrice(book.getPrice());
        requestDto.setCategoryIds(Set.of(CATEGORY_ID));
    }

    @Test
    @DisplayName("Save book")
    void save_ValidRequestDto_ReturnsBookDto() {
        when(bookMapper.toModel(requestDto)).thenReturn(book);
        when(bookRepository.save(book)).thenReturn(book);
        when(bookMapper.toBookDto(book)).thenReturn(bookDto);

        BookDto actual = bookService.save(requestDto);

        assertThat(actual).isEqualTo(bookDto);
        verify(bookMapper).toModel(requestDto);
        verify(bookRepository).save(book);
        verify(bookMapper).toBookDto(book);
    }

    @Test
    @DisplayName("Find book by id")
    void findById_IdIsCorrect_ReturnsBookDto() {
        when(bookRepository.findById(BOOK_ID)).thenReturn(Optional.of(book));
        when(bookMapper.toBookDto(book)).thenReturn(bookDto);

        BookDto actual = bookService.findById(BOOK_ID);

        assertThat(actual).isEqualTo(bookDto);
        verify(bookRepository).findById(BOOK_ID);
        verify(bookMapper).toBookDto(book);
    }

    @Test
    @DisplayName("Throw exception when book is not found by id")
    void findById_IdIsNotCorrect_ThrowsException() {
        when(bookRepository.findById(BOOK_ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.findById(BOOK_ID))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessage("Book not found with id: " + BOOK_ID);

        verify(bookRepository).findById(BOOK_ID);
    }

    @Test
    @DisplayName("Update book by id")
    void updateById_IdIsCorrect_ReturnsUpdatedBookDto() {
        when(bookRepository.findById(BOOK_ID)).thenReturn(Optional.of(book));
        when(bookRepository.save(book)).thenReturn(book);
        when(bookMapper.toBookDto(book)).thenReturn(bookDto);

        BookDto actual = bookService.updateById(BOOK_ID, requestDto);

        assertThat(actual).isEqualTo(bookDto);
        verify(bookRepository).findById(BOOK_ID);
        verify(bookMapper).updateBookFromDto(requestDto, book);
        verify(bookRepository).save(book);
        verify(bookMapper).toBookDto(book);
    }

    @Test
    @DisplayName("Find all books by category")
    void findByCategory_CategoryIdIsCorrect_ReturnsBookDtoPage() {
        Pageable pageable = Pageable.unpaged();
        Page<Book> bookPage = new PageImpl<>(List.of(book));
        when(bookRepository.findAllByCategoryId(CATEGORY_ID, pageable)).thenReturn(bookPage);
        when(bookMapper.toBookDto(book)).thenReturn(bookDto);

        Page<BookDto> actual = bookService.findByCategory(CATEGORY_ID, pageable);

        assertThat(actual.getContent()).containsExactly(bookDto);
        verify(bookRepository).findAllByCategoryId(CATEGORY_ID, pageable);
        verify(bookMapper).toBookDto(book);
    }

    @Test
    @DisplayName("Find all books without category ids")
    void findAllWithoutCategoryIds_PageableIsCorrect_ReturnsBookDtoPage() {
        Pageable pageable = Pageable.unpaged();
        BookDtoWithoutCategoryIds dtoWithoutCategoryIds = new BookDtoWithoutCategoryIds();
        dtoWithoutCategoryIds.setId(BOOK_ID);
        dtoWithoutCategoryIds.setTitle(book.getTitle());
        Page<Book> bookPage = new PageImpl<>(List.of(book));
        when(bookRepository.findAll(pageable)).thenReturn(bookPage);
        when(bookMapper.toBookDtoWithoutCategoryIds(book)).thenReturn(dtoWithoutCategoryIds);

        Page<BookDtoWithoutCategoryIds> actual = bookService.findAllWithoutCategoryIds(pageable);

        assertThat(actual.getContent()).containsExactly(dtoWithoutCategoryIds);
        verify(bookRepository).findAll(pageable);
        verify(bookMapper).toBookDtoWithoutCategoryIds(book);
    }

    @Test
    @DisplayName("Search books")
    void search_SearchParametersAreCorrect_ReturnsBookDtos() {
        BookSearchParameters searchParameters = new BookSearchParameters(
                new String[] {"Text book first"}, new String[] {"Test author first"});
        Specification<Book> specification = (root, query, criteriaBuilder) -> null;
        when(bookSpecificationBuilder.build(searchParameters)).thenReturn(specification);
        when(bookRepository.findAll(specification)).thenReturn(List.of(book));
        when(bookMapper.toBookDto(book)).thenReturn(bookDto);

        List<BookDto> actual = bookService.search(searchParameters);

        assertThat(actual).containsExactly(bookDto);
        verify(bookSpecificationBuilder).build(searchParameters);
        verify(bookRepository).findAll(specification);
        verify(bookMapper).toBookDto(book);
    }
}
