package com.codeCraftHub.codeCraftHub.service;







import com.codeCraftHub.codeCraftHub.model.Course;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.springframework.stereotype.Service;

import java.io.*;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseService {
    private final String FILE_PATH = "courses.json";
    // Create Gson instance with "Pretty Printing" so the file looks nice
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    private List<Course> loadCourses() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) return new ArrayList<>();

            // Read all text from the file
            String content = new String(Files.readAllBytes(Paths.get(FILE_PATH)));

            // Tell Gson we want a List of Courses
            Type listType = new TypeToken<ArrayList<Course>>(){}.getType();
            List<Course> courses = gson.fromJson(content, listType);

            return courses != null ? courses : new ArrayList<>();
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    private void saveCourses(List<Course> courses) {
        try (FileWriter writer = new FileWriter(FILE_PATH)) {
            // Convert the List to JSON string and write to file
            gson.toJson(courses, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<Course> getAllCourses() {
        return loadCourses();
    }

    public Course addCourse(Course course) {
        List<Course> courses = loadCourses();
        courses.add(course);
        saveCourses(courses);
        return course;
    }

    public Course updateCourse(String id, Course updatedCourse) {
        List<Course> courses = loadCourses();
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equals(id)) {
                updatedCourse.setId(id); // Keep the original ID
                courses.set(i, updatedCourse);
                saveCourses(courses);
                return updatedCourse;
            }
        }
        return null;
    }

    public void deleteCourse(String id) {
        List<Course> courses = loadCourses().stream()
                .filter(c -> !c.getId().equals(id))
                .collect(Collectors.toList());
        saveCourses(courses);
    }
}