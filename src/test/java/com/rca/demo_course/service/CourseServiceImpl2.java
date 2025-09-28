package com.rca.demo_course.service;

import com.rca.demo_course.domain.Course;
import com.rca.demo_course.exception.ValidationException;
import com.rca.demo_course.repository.CourseRepository;
import com.rca.demo_course.service.impl.CourseServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(SpringExtension.class)
public class CourseServiceImpl2 {

    @InjectMocks
    private CourseServiceImpl courseService;

    @Mock
    private CourseRepository courseRepository;

    @Test
    void givenValidCourse_whenCreateCourse_thenReturnSavedCourse() {
        // arrange
        Course course = new Course();
        course.setCode("CS102");
        course.setName("Introduction to Computer Science");
        course.setCredits(3);

        Course savedCourse = new Course();
        savedCourse.setCode("CS102");
        savedCourse.setName("Introduction to Computer Science");
        savedCourse.setCredits(3);

        // mock behavior
        when(courseRepository.existsByCode("CS102")).thenReturn(false);
        when(courseRepository.save(course)).thenReturn(savedCourse);

        // act
        Course createdCourse = courseService.create(course);

        // assert
        assertEquals(savedCourse.getCode(), createdCourse.getCode());
        assertEquals(savedCourse.getName(), createdCourse.getName());
        assertEquals(savedCourse.getCredits(), createdCourse.getCredits());
    }


    @Test
    void givenNullCode_whenCreateCourse_thenThrowValidationException() {
        // arrange
        Course course = new Course();
        course.setCode(null);
        course.setName("Some Course");
        course.setCredits(3);

        // act & assert
        assertThrows(ValidationException.class, () -> courseService.create(course));
    }

    @Test
    void givenEmptyCode_whenCreateCourse_thenThrowValidationException() {
        // arrange
        Course course = new Course();
        course.setCode(" ");  // invalid (empty after trim)
        course.setName("Some Course");
        course.setCredits(3);

        // act & assert
        assertThrows(ValidationException.class, () -> courseService.create(course));
    }
}
