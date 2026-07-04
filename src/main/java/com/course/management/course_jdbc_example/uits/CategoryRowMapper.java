package com.course.management.course_jdbc_example.uits;

import com.course.management.course_jdbc_example.entities.Category;
import org.jspecify.annotations.Nullable;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class CategoryRowMapper implements RowMapper {

    //logic to convert table row to category object
    @Override
    public @Nullable Object mapRow(ResultSet rs, int rowNum) throws SQLException {
        //object category blank
        Category category = new Category();

        //table se data nikalna hai or category me set karna hai
        category.setId(rs.getInt("id"));
        category.setTitle(rs.getString("title"));
        category.setDescription(rs.getString("description"));

        return category;
    }
}
