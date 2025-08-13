package com.type.springboot.entity;

import jakarta.persistence.*;
import java.util.List;

/**
 * SCHOOL ENTITY SINIFI
 * 
 * Bu sınıf, veritabanındaki "schools" tablosunu temsil eder.
 * Student entity'si ile OneToMany ilişkisi kurar.
 * 
 * @Entity: Bu sınıfın bir JPA entity'si olduğunu belirtir
 * @Table: Veritabanı tablo adını belirtir
 */
@Entity
@Table(name = "schools")
public class School {
    
    /**
     * OKUL ID'Sİ
     * 
     * @Id: Bu alanın primary key olduğunu belirtir
     * @GeneratedValue: ID'nin otomatik artmasını sağlar
     * @Column: Veritabanı kolon adını belirtir
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "school_id")
    private int id;

    /**
     * OKUL ADI
     * Veritabanında varchar(255) olarak saklanır
     */
    private String name;

    /**
     * ÖĞRENCİLER LİSTESİ (ONE TO MANY)
     * 
     * @OneToMany: Bir okulda birden fazla öğrenci olabilir
     * mappedBy: Student entity'sindeki school alanını referans alır
     * 
     * İlişki: School -> Student (One to Many)
     * Bir okulda birden fazla öğrenci bulunabilir
     */
    @OneToMany(mappedBy = "school")
    private List<Student> students;

    /**
     * VARSILAN CONSTRUCTOR
     * JPA için gerekli
     */
    public School() {}

    /**
     * PARAMETRELİ CONSTRUCTOR
     * 
     * @param name Okul adı
     */
    public School(String name) {
        this.name = name;
    }

    // GETTER VE SETTER METODLARI
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }
} 