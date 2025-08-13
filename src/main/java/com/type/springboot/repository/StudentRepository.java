package com.type.springboot.repository;

import com.type.springboot.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * STUDENT REPOSITORY INTERFACE
 * 
 * Bu interface, Student entity'si için veri erişim katmanını sağlar.
 * Spring Data JPA ile otomatik implementasyon oluşturulur.
 * 
 * @Repository: Spring'e bu sınıfın repository olduğunu belirtir
 * JpaRepository: Temel CRUD işlemleri için hazır metodlar sağlar
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    
    /**
     * OKULA GÖRE ÖĞRENCİLERİ BUL
     * 
     * Spring Data JPA otomatik olarak bu metodu implement eder.
     * Method name'den SQL sorgusu oluşturur.
     * 
     * Sorgu: SELECT * FROM students WHERE school_id = ?
     * 
     * @param schoolId Okul ID'si
     * @return Belirtilen okuldaki öğrenciler listesi
     */
    List<Student> findBySchoolId(int schoolId);
} 