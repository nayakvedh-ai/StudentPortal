package com.example.JavaDemoWorkshop.Controller;

import com.example.JavaDemoWorkshop.Entity.StudentEntity;
import com.example.JavaDemoWorkshop.Service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public List<StudentEntity> getAll() {
        return studentService.getAll();
    }

    @GetMapping("/{usn}")
    public ResponseEntity<StudentEntity> getById(@PathVariable String usn) {
        return ResponseEntity.ok(studentService.getByUsn(usn));
    }

    @PostMapping
    public StudentEntity create(@RequestBody StudentEntity student) {
        return studentService.save(student);
    }

    @PutMapping("/{usn}")
    public ResponseEntity<StudentEntity> updateStudent(@PathVariable String usn, @RequestBody StudentEntity studentDetails)
    {
        StudentEntity updatedStudent = studentService.updateStudentByUsn(usn,studentDetails);
        return ResponseEntity.ok(updatedStudent);
    }

    @DeleteMapping("/{usn}")
    public ResponseEntity<String> deleteStudent(@PathVariable String usn)
    {
        studentService.deleteStudentByUsn(usn);
        return ResponseEntity.ok("Student with USN: "+ usn+ " Delete successfully");
    }
}