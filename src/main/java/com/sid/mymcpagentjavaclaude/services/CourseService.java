package com.sid.mymcpagentjavaclaude.services;


import com.sid.mymcpagentjavaclaude.model.Course;
import jakarta.annotation.PostConstruct;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {
    List<Course> courses = new ArrayList<>();
    @PostConstruct
    public void init() {
        courses.add(new Course("Java Programming Language", "Mobile & Gestion & Web"));
        courses.add(new Course("Python", "Mobile & Gestion & Web & Ai"));
        courses.add(new Course("Flutter", "Mobile"));
        courses.add(new Course("React native", "Mobile Croos-Platform"));
    }
    @Tool(name = "get_all_courses",description = "get all courses")
 public List<Course> getCourses() {
        return courses;
 }
 @Tool(name = "get_course_by_title",description = "get course by title")
 public Course getCourseByTitle(String title) {
       return courses.stream().filter( c->c.title().equals(title)).findFirst().orElse(null);
 }
}
