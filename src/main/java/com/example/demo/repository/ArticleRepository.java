package com.example.demo.repository;

import java.util.List;

import com.example.demo.model.entity.ArticleEntity;

public interface ArticleRepository {

    List<ArticleEntity> getAll();

    ArticleEntity getById(Long id);

    void create(ArticleEntity article);

    void updateById(ArticleEntity article);

    void deleteById(Long id);
}