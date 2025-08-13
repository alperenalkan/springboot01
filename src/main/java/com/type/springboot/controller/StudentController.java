package com.type.springboot.controller;

import com.type.springboot.entity.Student;
import com.type.springboot.service.StudentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * STUDENT CONTROLLER SINIFI
 * 
 * Bu sınıf, Student entity'si için REST API endpoint'lerini sağlar.
 * HTTP isteklerini karşılar ve uygun yanıtları döndürür.
 * 
 * @RestController: REST API controller olduğunu belirtir
 * @RequestMapping: Tüm endpoint'lerin /api/students ile başlamasını sağlar
 */
@RestController
@RequestMapping("/api/students")
public class StudentController {
    
    /**
     * STUDENT SERVICE
     * 
     * Constructor injection ile enjekte edilir
     * İş mantığı işlemleri için kullanılır
     */
    private final StudentService studentService;

    /**
     * CONSTRUCTOR
     * 
     * @param studentService Student service'i dependency injection ile alır
     */
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    /**
     * TÜM ÖĞRENCİLERİ GETİRME ENDPOINT'İ
     * 
     * HTTP GET /api/students
     * 
     * @return Veritabanındaki tüm öğrenciler listesi
     */
    @GetMapping
    public List<Student> getStudent() {
       return studentService.findAll();
    }

    /**
     * ID'YE GÖRE ÖĞRENCİ GETİRME ENDPOINT'İ
     * 
     * HTTP GET /api/students/{id}
     * 
     * @param id Öğrenci ID'si (path variable)
     * @return Belirtilen ID'deki öğrenci
     */
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id) {
        return studentService.findById(id);
    }

    /**
     * OKULA GÖRE ÖĞRENCİLERİ GETİRME ENDPOINT'İ
     * 
     * HTTP GET /api/students/school/{schoolId}
     * 
     * @param schoolId Okul ID'si (path variable)
     * @return Belirtilen okuldaki öğrenciler listesi
     */
    @GetMapping("/school/{schoolId}")
    public List<Student> getStudentsBySchool(@PathVariable int schoolId) {
        return studentService.findBySchoolId(schoolId);
    }

    /**
     * YENİ ÖĞRENCİ EKLEME ENDPOINT'İ
     * 
     * HTTP POST /api/students
     * 
     * @param student Request body'den gelen öğrenci bilgileri
     * @return Kaydedilen öğrenci
     */
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    /**
     * ÖĞRENCİ SİLME ENDPOINT'İ
     * 
     * HTTP DELETE /api/students/{id}
     * 
     * @param id Silinecek öğrenci ID'si (path variable)
     */
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable int id) {
        studentService.deleteById(id);
    }

    /**
     * ÖĞRENCİ GÜNCELLEME ENDPOINT'İ
     * 
     * HTTP PUT /api/students/{id}
     * 
     * @param id Güncellenecek öğrenci ID'si (path variable)
     * @param student Request body'den gelen yeni öğrenci bilgileri
     * @return Güncellenen öğrenci, bulunamazsa null
     */
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable int id, @RequestBody Student student) {
        Student existing = studentService.findById(id);
        if (existing != null) {
            existing.setName(student.getName());
            existing.setGrade(student.getGrade());
            existing.setSchool(student.getSchool());
            return studentService.saveStudent(existing);
        }
        return null;
    }
} 