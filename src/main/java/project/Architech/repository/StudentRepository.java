package project.Architech.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import project.Architech.Entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}
