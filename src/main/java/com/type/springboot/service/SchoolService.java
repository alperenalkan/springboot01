package com.type.springboot.service;

import com.type.springboot.entity.School;
import com.type.springboot.repository.SchoolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * SCHOOL SERVICE SINIFI
 * 
 * Bu sınıf, School entity'si için iş mantığı katmanını sağlar.
 * Controller ile Repository arasında köprü görevi görür.
 * 
 * @Service: Spring'e bu sınıfın bir servis olduğunu belirtir
 * @Autowired: Dependency injection ile repository'yi enjekte eder
 */
@Service
public class SchoolService {
    
    /**
     * SCHOOL REPOSITORY
     * 
     * @Autowired: Spring tarafından otomatik olarak enjekte edilir
     * Veri erişim işlemleri için kullanılır
     */
    @Autowired
    private SchoolRepository schoolRepository;

    /**
     * OKUL KAYDETME/GÜNCELLEME
     * 
     * @param school Kaydedilecek/güncellenecek okul
     * @return Kaydedilen/güncellenen okul
     */
    public School saveSchool(School school) {
        return schoolRepository.save(school);
    }

    /**
     * TÜM OKULLARI LİSTELEME
     * 
     * @return Veritabanındaki tüm okullar
     */
    public List<School> findAll() {
        return schoolRepository.findAll();
    }

    /**
     * ID'YE GÖRE OKUL BULMA
     * 
     * @param id Aranacak okul ID'si
     * @return Bulunan okul, bulunamazsa null
     */
    public School findById(int id) {
        return schoolRepository.findById(id).orElse(null);
    }
} 