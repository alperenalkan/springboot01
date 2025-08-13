package com.type.springboot.repository;

import com.type.springboot.entity.School;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * SCHOOL REPOSITORY INTERFACE
 * 
 * Bu interface, School entity'si için veri erişim katmanını sağlar.
 * Spring Data JPA ile otomatik implementasyon oluşturulur.
 * 
 * @Repository: Spring'e bu sınıfın repository olduğunu belirtir
 * JpaRepository: Temel CRUD işlemleri için hazır metodlar sağlar
 * 
 * Hazır metodlar:
 * - save(School school): Kaydetme/güncelleme
 * - findById(Integer id): ID'ye göre bulma
 * - findAll(): Tüm okulları listeleme
 * - deleteById(Integer id): ID'ye göre silme
 * - count(): Toplam okul sayısı
 */
@Repository
public interface SchoolRepository extends JpaRepository<School, Integer> {
    // Özel sorgular buraya eklenebilir
    // Örnek: findByCity(String city), findByNameContaining(String name)
} 