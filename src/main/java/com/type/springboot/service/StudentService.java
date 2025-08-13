package com.type.springboot.service;

import com.type.springboot.entity.Student;
import com.type.springboot.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * STUDENT SERVICE SINIFI
 * 
 * Bu sınıf, Student entity'si için iş mantığı katmanını sağlar.
 * Controller ile Repository arasında köprü görevi görür.
 * 
 * @Service: Spring'e bu sınıfın bir servis olduğunu belirtir
 * @Autowired: Dependency injection ile repository'yi enjekte eder
 */
@Service
public class StudentService {
    
    /**
     * STUDENT REPOSITORY
     * 
     * @Autowired: Spring tarafından otomatik olarak enjekte edilir
     * Veri erişim işlemleri için kullanılır
     */
    @Autowired
    private StudentRepository studentRepository;

    /**
     * ÖĞRENCİ KAYDETME/GÜNCELLEME
     * 
     * @param student Kaydedilecek/güncellenecek öğrenci
     * @return Kaydedilen/güncellenen öğrenci
     */
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    /**
     * TÜM ÖĞRENCİLERİ LİSTELEME
     * 
     * @return Veritabanındaki tüm öğrenciler
     */
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    /**
     * ID'YE GÖRE ÖĞRENCİ BULMA
     * 
     * @param id Aranacak öğrenci ID'si
     * @return Bulunan öğrenci, bulunamazsa null
     */
    public Student findById(int id) {
        return studentRepository.findById(id).orElse(null);
    }

    /**
     * ID'YE GÖRE ÖĞRENCİ SİLME
     * 
     * @param id Silinecek öğrenci ID'si
     */
    public void deleteById(int id) {
        studentRepository.deleteById(id);
    }

    /**
     * OKULA GÖRE ÖĞRENCİLERİ BULMA
     * 
     * @param schoolId Okul ID'si
     * @return Belirtilen okuldaki öğrenciler listesi
     */
    public List<Student> findBySchoolId(int schoolId) {
        return studentRepository.findBySchoolId(schoolId);
    }
} 