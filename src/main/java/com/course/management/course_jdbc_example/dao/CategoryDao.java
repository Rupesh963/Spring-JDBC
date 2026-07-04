package com.course.management.course_jdbc_example.dao;

import com.course.management.course_jdbc_example.entities.Category;
import com.course.management.course_jdbc_example.uits.CategoryRowMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CategoryDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;
    private Category category;

    //create table
    @PostConstruct
    public void init () {

        String createTableQuery = "create table if not exists categories(id int primary key, title varchar(100) not null, description varchar(500))";
        jdbcTemplate.update(createTableQuery);
        System.out.println("Table created:");
    }


    //save category
    public Category save(Category category) {
        //parameterised query
        String query = "insert into categories(id, title, description) values (?,?,?)";

        int rows = jdbcTemplate.update(
                query,
                category.getId(),
                category.getTitle(),
                category.getDescription()
        );
        System.out.println(rows + "affected");
        return category;
    }


    //update category
    public Category update(int categoryId, Category newCat){
        String query = "update categories set title = ?, description = ? WHERE id = ?";

        int update = jdbcTemplate.update(
                query,
                newCat.getTitle(),
                newCat.getDescription(),
                categoryId
        );
        System.out.println(update + "update");
        newCat.setId(categoryId);
        return newCat;
    }


    //get all category
    public  List<Category> getAll() {
        String query = "select * from categories";
        //List<Category> categories = jdbcTemplate.queryForList(query, Category.class);
        List<Category> categories = jdbcTemplate.query(query, new CategoryRowMapper());
        return categories;
    }


    //get single category by id
    public Category get(int categoryId) {
        String query = "select * from categories WHERE id = ?";
        return jdbcTemplate.queryForObject(
                query,
                Category.class,
                categoryId);
    };


    //delete category
    public void  delete(int categoryId) {
        String query = "delete from categories WHERE id = ?";
        jdbcTemplate.update(query, categoryId);
    };



}
