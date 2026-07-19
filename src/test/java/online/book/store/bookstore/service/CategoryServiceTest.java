package online.book.store.bookstore.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import java.util.List;
import java.util.Optional;
import online.book.store.bookstore.dto.category.CategoryDto;
import online.book.store.bookstore.dto.category.CreateCategoryRequestDto;
import online.book.store.bookstore.exception.EntityNotFoundException;
import online.book.store.bookstore.mapper.CategoryMapper;
import online.book.store.bookstore.model.Category;
import online.book.store.bookstore.repository.category.CategoryRepository;
import online.book.store.bookstore.service.impl.CategoryServiceImpl;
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

@ExtendWith(MockitoExtension.class)
class CategoryServiceTest {
    private static final Long CATEGORY_ID = 1L;

    @Mock
    private CategoryRepository categoryRepository;

    @Mock
    private CategoryMapper categoryMapper;

    @InjectMocks
    private CategoryServiceImpl categoryService;

    private Category category;
    private CategoryDto categoryDto;
    private CreateCategoryRequestDto requestDto;

    @BeforeEach
    void setUp() {
        category = new Category();
        category.setId(CATEGORY_ID);
        category.setName("Fantasy");
        category.setDescription("Fantasy books");

        categoryDto = new CategoryDto();
        categoryDto.setId(CATEGORY_ID);
        categoryDto.setName(category.getName());
        categoryDto.setDescription(category.getDescription());

        requestDto = new CreateCategoryRequestDto();
        requestDto.setName(category.getName());
        requestDto.setDescription(category.getDescription());
    }

    @Test
    @DisplayName("Find all categories")
    void findAll_PageableIsCorrect_ReturnsCategoryDtoPage() {
        Pageable pageable = Pageable.unpaged();
        Page<Category> categoryPage = new PageImpl<>(List.of(category));
        when(categoryRepository.findAll(pageable)).thenReturn(categoryPage);
        when(categoryMapper.toCategoryDto(category)).thenReturn(categoryDto);

        Page<CategoryDto> actual = categoryService.findAll(pageable);

        assertThat(actual.getContent()).containsExactly(categoryDto);
        verify(categoryRepository).findAll(pageable);
        verify(categoryMapper).toCategoryDto(category);
    }

    @Test
    @DisplayName("Get category by id")
    void getById_IdIsCorrect_ReturnsCategoryDto() {
        when(categoryRepository.findById(CATEGORY_ID)).thenReturn(Optional.of(category));
        when(categoryMapper.toCategoryDto(category)).thenReturn(categoryDto);

        CategoryDto actual = categoryService.getById(CATEGORY_ID);

        assertThat(actual).isEqualTo(categoryDto);
        verify(categoryRepository).findById(CATEGORY_ID);
        verify(categoryMapper).toCategoryDto(category);
    }

    @Test
    @DisplayName("Throw exception when category is not found by id")
    void getById_IdIsNotCorrect_ThrowsException() {
        when(categoryRepository.findById(CATEGORY_ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> categoryService.getById(CATEGORY_ID))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessage("Category not found with id: " + CATEGORY_ID);

        verify(categoryRepository).findById(CATEGORY_ID);
    }

    @Test
    @DisplayName("Save category")
    void save_ValidRequestDto_ReturnsCategoryDto() {
        when(categoryMapper.toCategory(requestDto)).thenReturn(category);
        when(categoryRepository.save(category)).thenReturn(category);
        when(categoryMapper.toCategoryDto(category)).thenReturn(categoryDto);

        CategoryDto actual = categoryService.save(requestDto);

        assertThat(actual).isEqualTo(categoryDto);
        verify(categoryMapper).toCategory(requestDto);
        verify(categoryRepository).save(category);
        verify(categoryMapper).toCategoryDto(category);
    }

    @Test
    @DisplayName("Update category by id")
    void update_IdIsCorrect_ReturnsUpdatedCategoryDto() {
        when(categoryRepository.findById(CATEGORY_ID)).thenReturn(Optional.of(category));
        when(categoryRepository.save(category)).thenReturn(category);
        when(categoryMapper.toCategoryDto(category)).thenReturn(categoryDto);

        CategoryDto actual = categoryService.update(CATEGORY_ID, requestDto);

        assertThat(actual).isEqualTo(categoryDto);
        verify(categoryRepository).findById(CATEGORY_ID);
        verify(categoryMapper).updateCategoryFromDto(requestDto, category);
        verify(categoryRepository).save(category);
        verify(categoryMapper).toCategoryDto(category);
    }

    @Test
    @DisplayName("Delete category by id")
    void deleteById_IdIsCorrect_DeletesCategory() {
        categoryService.deleteById(CATEGORY_ID);

        verify(categoryRepository).deleteById(CATEGORY_ID);
    }
}
