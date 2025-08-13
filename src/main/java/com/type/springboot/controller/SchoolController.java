package com.type.springboot.controller;

import com.type.springboot.entity.School;
import com.type.springboot.service.SchoolService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * SCHOOL CONTROLLER SINIFI
 * 
 * Bu sınıf, School entity'si için REST API endpoint'lerini sağlar.
 * HTTP isteklerini karşılar ve uygun yanıtları döndürür.
 * 
 * @RestController: REST API controller olduğunu belirtir
 * @RequestMapping: Tüm endpoint'lerin /api/schools ile başlamasını sağlar
 */
@RestController
@RequestMapping("/api/schools")
public class SchoolController {
    
    /**
     * SCHOOL SERVICE
     * 
     * Constructor injection ile enjekte edilir
     * İş mantığı işlemleri için kullanılır
     */
    private final SchoolService schoolService;

    /**
     * CONSTRUCTOR
     * 
     * @param schoolService School service'i dependency injection ile alır
     */
    public SchoolController(SchoolService schoolService) {
        this.schoolService = schoolService;
    }

    /**
     * TÜM OKULLARI GETİRME ENDPOINT'İ
     * 
     * HTTP GET /api/schools
     * 
     * @return Veritabanındaki tüm okullar listesi
     */
    @GetMapping
    public List<School> getAllSchools() {
        return schoolService.findAll();
    }

    /**
     * ID'YE GÖRE OKUL GETİRME ENDPOINT'İ
     * 
     * HTTP GET /api/schools/{id}
     * 
     * @param id Okul ID'si (path variable)
     * @return Belirtilen ID'deki okul
     */
    @GetMapping("/{id}")
    public School getSchool(@PathVariable int id) {
        return schoolService.findById(id);
    }

    /**
     * YENİ OKUL EKLEME ENDPOINT'İ
     * 
     * HTTP POST /api/schools
     * 
     * @param school Request body'den gelen okul bilgileri
     * @return Kaydedilen okul
     */
    @PostMapping
    public School addSchool(@RequestBody School school) {
        return schoolService.saveSchool(school);
    }
} 