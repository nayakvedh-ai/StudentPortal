package com.example.JavaDemoWorkshop.Service;

import com.example.JavaDemoWorkshop.Entity.StudentEntity;
import com.example.JavaDemoWorkshop.Repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<StudentEntity> getAll() {
        return studentRepository.findAll();
    }

    public StudentEntity getByUsn(String usn) {
        return studentRepository.findByUsn(usn)
                .orElseThrow(() -> new RuntimeException("Student not found in database"));
    }

    public StudentEntity save(StudentEntity student) {
        return studentRepository.save(student);
    }

    public StudentEntity updateStudentByUsn(String usn, StudentEntity updatedStudents)
    {
        StudentEntity existingStudent = studentRepository.findByUsn(usn)
                .orElseThrow(() -> new RuntimeException("Students not found with USN: " +usn));

        existingStudent.setName(updatedStudents.getName());
        existingStudent.setBranch(updatedStudents.getBranch());

        return studentRepository.save(existingStudent);
    }


    public void deleteStudentByUsn(String usn)
    {
        StudentEntity student = studentRepository.findByUsn(usn).orElseThrow(() -> new RuntimeException("Cannot delete. Student not found with USN: " + usn));
        studentRepository.delete(student);
    }
}