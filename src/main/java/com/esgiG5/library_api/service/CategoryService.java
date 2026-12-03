package com.esgiG5.library_api.service;

import com.esgiG5.library_api.dto.request.CategoryRequest;
import com.esgiG5.library_api.dto.response.CategoryMsg;
import com.esgiG5.library_api.entity.Category;
import com.esgiG5.library_api.exception.ResourceNotFoundException;
import com.esgiG5.library_api.mapper.CategoryMapper;
import com.esgiG5.library_api.repository.CategoryRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryService(
            CategoryRepository categoryRepository,
            CategoryMapper categoryMapper) {

        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }

    public List<CategoryMsg> findAll() {

        return categoryRepository.findAll()
                .stream()
                .map(categoryMapper::toMsg)
                .toList();
    }

    public CategoryMsg findById(Long id) {

        Category category = getCategoryOrThrow(id);

        return categoryMapper.toMsg(category);
    }

    @Transactional
    public CategoryMsg create(CategoryRequest request) {

        Category category = categoryMapper.toEntity(request);

        Category savedCategory = categoryRepository.save(category);

        return categoryMapper.toMsg(savedCategory);
    }

    @Transactional
    public CategoryMsg update(Long id, CategoryRequest request) {

        Category category = getCategoryOrThrow(id);

        categoryMapper.updateEntity(category, request);

        Category updatedCategory = categoryRepository.save(category);

        return categoryMapper.toMsg(updatedCategory);
    }

    @Transactional
    public void delete(Long id) {

        Category category = getCategoryOrThrow(id);

        categoryRepository.delete(category);
    }

    private Category getCategoryOrThrow(Long id) {

        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Category not found with id: " + id
                ));
    }
}