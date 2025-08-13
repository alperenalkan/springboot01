package com.type.springboot.component;

import com.type.springboot.entity.Student;
import com.type.springboot.entity.School;
import com.type.springboot.service.StudentService;
import com.type.springboot.service.SchoolService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * STUDENT RUNNER COMPONENT SINIFI
 * 
 * Bu sınıf, uygulama başladığında çalışacak başlangıç kodlarını içerir.
 * CommandLineRunner interface'ini implement eder.
 * 
 * @Component: Spring'e bu sınıfın bir component olduğunu belirtir
 * CommandLineRunner: Uygulama başladıktan sonra çalışacak kodları tanımlar
 */
@Component
public class StudentRunner implements CommandLineRunner {
    
    /**
     * STUDENT SERVICE
     * 
     * Constructor injection ile enjekte edilir
     * Öğrenci işlemleri için kullanılır
     */
    StudentService studentService;
    
    /**
     * SCHOOL SERVICE
     * 
     * Constructor injection ile enjekte edilir
     * Okul işlemleri için kullanılır
     */
    SchoolService schoolService;

    /**
     * CONSTRUCTOR
     * 
     * @param studentService Student service'i dependency injection ile alır
     * @param schoolService School service'i dependency injection ile alır
     */
    public StudentRunner(StudentService studentService, SchoolService schoolService) {
        this.studentService = studentService;
        this.schoolService = schoolService;
    }

    /**
     * UYGULAMA BAŞLANGIÇ METODU
     * 
     * Bu metod, Spring Boot uygulaması tamamen başladıktan sonra çalışır.
     * Örnek veriler oluşturur ve konsola yazdırır.
     * 
     * @param args Komut satırı argümanları
     * @throws Exception Herhangi bir hata durumunda
     */
    @Override
    public void run(String... args) throws Exception {

        // OKUL OLUŞTURMA
        System.out.println("=== OKULLAR OLUŞTURULUYOR ===");
        School school01 = new School("Atatürk İlkokulu");
        School school02 = new School("Cumhuriyet Ortaokulu");

        schoolService.saveSchool(school01);
        schoolService.saveSchool(school02);
        System.out.println("Okullar başarıyla oluşturuldu!");

        // ÖĞRENCİLERİ OLUŞTURMA VE OKULLARLA İLİŞKİLENDİRME
        System.out.println("\n=== ÖĞRENCİLER OLUŞTURULUYOR ===");
        
        Student student01 = new Student();
        student01.setId(1);
        student01.setName("Alperen");
        student01.setGrade(40);
        student01.setSchool(school01);  // Atatürk İlkokulu'na ata

        Student student02 = new Student();
        student02.setId(2);
        student02.setName("Veli");
        student02.setGrade(70);
        student02.setSchool(school01);  // Atatürk İlkokulu'na ata

        Student student03 = new Student();
        student03.setId(3);
        student03.setName("Ayşe");
        student03.setGrade(85);
        student03.setSchool(school02);  // Cumhuriyet Ortaokulu'na ata

        studentService.saveStudent(student01);
        studentService.saveStudent(student02);
        studentService.saveStudent(student03);
        System.out.println("Öğrenciler başarıyla oluşturuldu!");

        // ÖĞRENCİ BULMA TESTİ
        System.out.println("\n=== ÖĞRENCİ BULMA TESTİ ===");
        Student foundStudent = studentService.findById(1);
        System.out.println("Bulunan öğrenci: " + foundStudent.getName());

        // TÜM ÖĞRENCİLERİ KONSOLA YAZDIRMA
        System.out.println("\n=== TÜM ÖĞRENCİLER ===");
        studentService.findAll().forEach(student ->
                System.out.println("Student: " + student.getId() + " - " + student.getName() + 
                                 " (School: " + student.getSchool().getName() + ")")
        );

        // OKULLARI VE ÖĞRENCİLERİNİ YAZDIRMA
        System.out.println("\n=== OKULLAR VE ÖĞRENCİLERİ ===");
        schoolService.findAll().forEach(school -> {
            System.out.println("School: " + school.getName());
            school.getStudents().forEach(student ->
                    System.out.println("  - " + student.getName() + " (Grade: " + student.getGrade() + ")")
            );
        });

        System.out.println("\n=== UYGULAMA BAŞLANGIÇ İŞLEMLERİ TAMAMLANDI ===");
    }
} 