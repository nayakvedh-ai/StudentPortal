package com.example.JavaDemoWorkshop.Repository;

import com.example.JavaDemoWorkshop.Entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface StudentRepository extends JpaRepository<StudentEntity, Long> {

    // Custom query to find by USN string instead of the Long ID
    Optional<StudentEntity> findByUsn(String usn);
}