package com.esgiG5.library_api.repository;

import com.esgiG5.library_api.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    @Override
    @EntityGraph(attributePaths = "books")
    List<Category> findAll();

    @Override
    @EntityGraph(attributePaths = "books")
    Optional<Category> findById(Long id);
}