package com.type.springboot.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

/**
 * STUDENT ENTITY SINIFI
 * 
 * Bu sınıf, veritabanındaki "students" tablosunu temsil eder.
 * JPA anotasyonları ile veritabanı mapping'i sağlanır.
 * 
 * @Entity: Bu sınıfın bir JPA entity'si olduğunu belirtir
 * @Table: Veritabanı tablo adını belirtir
 */
@Entity
@Table(name = "students")
public class Student {
    
    /**
     * ÖĞRENCİ ID'Sİ
     * 
     * @Id: Bu alanın primary key olduğunu belirtir
     * @Column: Veritabanı kolon adını belirtir
     */
    @Id
    @Column(name = "student_id")
    private int id;
    
    /**
     * ÖĞRENCİ ADI
     * Veritabanında varchar(255) olarak saklanır
     */
    private String name;
    
    /**
     * ÖĞRENCİ NOTU
     * Veritabanında integer olarak saklanır
     */
    private int grade;

    /**
     * OKUL İLİŞKİSİ (MANY TO ONE)
     * 
     * @ManyToOne: Bir öğrenci bir okula ait olabilir
     * @JoinColumn: Foreign key kolonunu belirtir
     * 
     * İlişki: Student -> School (Many to One)
     * Bir okulda birden fazla öğrenci olabilir
     */
    @ManyToOne
    @JoinColumn(name = "school_id")
    private School school;

    /**
     * VARSILAN CONSTRUCTOR
     * JPA için gerekli
     */
    public Student() {
    }

    /**
     * PARAMETRELİ CONSTRUCTOR
     * 
     * @param id Öğrenci ID'si
     * @param name Öğrenci adı
     * @param grade Öğrenci notu
     */
    public Student(int id, String name, int grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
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

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public School getSchool() {
        return school;
    }

    public void setSchool(School school) {
        this.school = school;
    }

    /**
     * TO STRING METODU
     * 
     * @return Öğrenci bilgilerini string formatında döndürür
     */
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", grade=" + grade +
                '}';
    }
} 