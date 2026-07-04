package com.course.management.course_jdbc_example;

import com.course.management.course_jdbc_example.dao.CategoryDao;
import com.course.management.course_jdbc_example.dao.CourseDao;
import com.course.management.course_jdbc_example.entities.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class CourseJdbcExampleApplication implements CommandLineRunner {

	@Autowired
	private CategoryDao categoryDao;

	public static void main(String[] args) {

		SpringApplication.run(CourseJdbcExampleApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Application started");

		//category create karne ja rahe hai

        Category category = new Category();

		category.setId(103);
		category.setTitle("Live Btaches");
		category.setDescription("This is Live Batch Category. ");

		Category savedCategory = categoryDao.save(category);
		System.out.println("category created with id "+savedCategory.getId());
	}
}
