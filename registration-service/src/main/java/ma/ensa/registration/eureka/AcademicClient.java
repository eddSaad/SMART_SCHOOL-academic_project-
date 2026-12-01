package ma.ensa.registration.eureka;

import ma.ensa.registration.dto.AcademicStudent;
import ma.ensa.registration.dto.AcademicCourse;
import ma.ensa.registration.dto.EligibilityResponse;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "academic-service")
public interface AcademicClient {

    @GetMapping("/api/academic/students")
    List<AcademicStudent> getStudents();

    @GetMapping("/api/academic/students/{id}")
    AcademicStudent getStudent(@PathVariable("id") Long id);

    @GetMapping("/api/academic/courses")
    List<AcademicCourse> getCourses();

    @GetMapping("/api/academic/courses/{id}")
    AcademicCourse getCourse(@PathVariable("id") Long id);

    @GetMapping("/api/academic/students/{s}/eligibility/{c}")
    EligibilityResponse checkEligibility(
            @PathVariable("s") Long studentId,
            @PathVariable("c") Long courseId
    );
}