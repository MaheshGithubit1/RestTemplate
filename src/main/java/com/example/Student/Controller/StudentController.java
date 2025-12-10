package com.example.Student.Controller;

import ch.qos.logback.core.net.SyslogOutputStream;
import com.example.Student.Entity.Marks;
import com.example.Student.Entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class StudentController {
    @Autowired
    private  RestTemplate restTemplate;

    public StudentController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping("/student/{id}")
    public Student getStudentById(@PathVariable ("id") String id){

        Student student  = new Student("1", "mahesh", "1006");
        Marks marks= restTemplate.getForObject("http://localhost:8081/marks/1",Marks.class);

       student.setMarks(marks);

       return  student;
    }
    public Student studentServiceFallBack(Exception exception){

        return new Student("1","mahesh","1006");
    }
}
