package com.example.web_yl241.service;


import com.example.web_yl241.Dao.CategoryDao;
import com.example.web_yl241.bean.Category;

import java.util.List;

public class CategoryService {
    CategoryDao categoryDao;

    public CategoryService() {
        super();
        categoryDao = new CategoryDao();
    }

    public List<Category> AllCategory() {
        return categoryDao.AllCategory();
    }

    public int AddCategory(Category c) {
        return categoryDao.AddCategory(c);
    }
    public int DeleteCategoryById(Category c) {
        return categoryDao.DeleteCategoryById(c);
    }
    public int UpdateCategoryById(Category c) {
        return categoryDao.UpdateCategoryById(c);
    }
}
