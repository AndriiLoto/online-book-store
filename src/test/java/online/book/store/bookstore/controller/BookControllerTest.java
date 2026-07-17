package online.book.store.bookstore.controller;

import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.math.BigDecimal;
import java.util.Set;
import online.book.store.bookstore.dto.book.CreateBookRequestDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class BookControllerTest {
    private static final Long BOOK_ID = 201L;
    private static final Long CATEGORY_ID = 101L;

    @Autowired
    private WebApplicationContext webApplicationContext;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .webAppContextSetup(webApplicationContext)
                .apply(springSecurity())
                .build();
        objectMapper = new ObjectMapper();
    }

    @Test
    @WithMockUser
    @Sql(scripts = {
            "classpath:database/add-categories.sql",
            "classpath:database/add-books.sql"
    }, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {
            "classpath:database/remove-books.sql",
            "classpath:database/remove-categories.sql"
    }, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    @DisplayName("Get all books")
    void getAll_BooksExist_ReturnsBookPage() throws Exception {
        mockMvc.perform(get("/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].id").value(BOOK_ID))
                .andExpect(jsonPath("$.content[0].title").value("Text book first"));
    }

    @Test
    @WithMockUser
    @Sql(scripts = {
            "classpath:database/add-categories.sql",
            "classpath:database/add-books.sql"
    }, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {
            "classpath:database/remove-books.sql",
            "classpath:database/remove-categories.sql"
    }, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    @DisplayName("Get book by id")
    void getBookById_BookExists_ReturnsBook() throws Exception {
        mockMvc.perform(get("/books/{id}", BOOK_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(BOOK_ID))
                .andExpect(jsonPath("$.isbn").value("9780000000001"));
    }

    @Test
    @WithMockUser(authorities = "ADMIN")
    @Sql(scripts = "classpath:database/add-categories.sql",
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {
            "classpath:database/remove-books.sql",
            "classpath:database/remove-categories.sql"
    }, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    @DisplayName("Create book")
    void createBook_ValidRequest_ReturnsCreatedBook() throws Exception {
        CreateBookRequestDto requestDto = createBookRequestDto(
                "Text book third", "Test author third", "9780000000003");

        mockMvc.perform(post("/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Text book third"));
    }

    @Test
    @WithMockUser(authorities = "ADMIN")
    @Sql(scripts = {
            "classpath:database/add-categories.sql",
            "classpath:database/add-books.sql"
    }, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {
            "classpath:database/remove-books.sql",
            "classpath:database/remove-categories.sql"
    }, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    @DisplayName("Update book")
    void updateBookById_ValidRequest_ReturnsUpdatedBook() throws Exception {
        CreateBookRequestDto requestDto = createBookRequestDto(
                "Text book updated", "Test author updated", "9780000000003");

        mockMvc.perform(put("/books/{id}", BOOK_ID)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isAccepted())
                .andExpect(jsonPath("$.id").value(BOOK_ID))
                .andExpect(jsonPath("$.title").value("Text book updated"));
    }

    @Test
    @WithMockUser(authorities = "ADMIN")
    @Sql(scripts = {
            "classpath:database/add-categories.sql",
            "classpath:database/add-books.sql"
    }, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {
            "classpath:database/remove-books.sql",
            "classpath:database/remove-categories.sql"
    }, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    @DisplayName("Delete book")
    void deleteBookById_BookExists_ReturnsNoContent() throws Exception {
        mockMvc.perform(delete("/books/{id}", BOOK_ID))
                .andExpect(status().isNoContent());
    }

    private CreateBookRequestDto createBookRequestDto(String title, String author, String isbn) {
        CreateBookRequestDto requestDto = new CreateBookRequestDto();
        requestDto.setTitle(title);
        requestDto.setAuthor(author);
        requestDto.setIsbn(isbn);
        requestDto.setPrice(BigDecimal.valueOf(55));
        requestDto.setDescription("Text book description");
        requestDto.setCoverImage("https://example.com/text-book.jpg");
        requestDto.setCategoryIds(Set.of(CATEGORY_ID));
        return requestDto;
    }
}
