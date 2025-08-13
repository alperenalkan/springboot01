package com.type.springboot.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

/**
 * ASYNC SERVICE SINIFI
 * 
 * Bu sınıf, asenkron işlemlerin nasıl yapıldığını gösterir.
 * 
 * @Service: Spring'e bu sınıfın bir servis olduğunu belirtir
 * @Async: Metodları farklı thread'lerde çalıştırır
 */
@Service
public class AsyncService {

    /**
     * ASENKRON METOD - FARKLI THREAD'DE ÇALIŞIR
     * 
     * @Async("taskExecutor"): 
     * - Bu metodun "taskExecutor" thread pool'unda çalışacağını belirtir
     * - Metod çağrıldığında ana thread bloklanmaz
     * - İşlem arka planda devam eder
     * 
     * CompletableFuture<String>:
     * - Asenkron işlemin sonucunu temsil eder
     * - .get() ile sonucu bekleyebilirsin
     * - .thenAccept(), .thenApply() ile zincirleme işlemler yapabilirsin
     * 
     * @param studentName Öğrenci adı
     * @return İşlem sonucu
     */
    @Async("taskExecutor")
    public CompletableFuture<String> processStudentAsync(String studentName) {
        try {
            // Simüle edilmiş uzun süren işlem (3 saniye)
            // Gerçek hayatta: API çağrısı, dosya işleme, veritabanı sorgusu olabilir
            Thread.sleep(3000);
            
            // Hangi thread'de çalıştığını görmek için
            System.out.println("Thread: " + Thread.currentThread().getName() + 
                             " - Öğrenci işleniyor: " + studentName);
            
            // İşlem tamamlandı, sonucu döndür
            return CompletableFuture.completedFuture("Öğrenci " + studentName + " işlendi!");
            
        } catch (InterruptedException e) {
            // Thread kesintiye uğrarsa
            Thread.currentThread().interrupt();
            return CompletableFuture.completedFuture("Hata: " + e.getMessage());
        }
    }

    /**
     * ASENKRON VOID METOD
     * 
     * Bu metod sonuç döndürmez, sadece işlem yapar.
     * Örnek: Email gönderme, log yazma, cache temizleme
     * 
     * @param email Email adresi
     * @param message Mesaj içeriği
     */
    @Async("taskExecutor")
    public void sendEmailAsync(String email, String message) {
        try {
            // Email gönderme simülasyonu (2 saniye)
            Thread.sleep(2000);
            
            System.out.println("Thread: " + Thread.currentThread().getName() + 
                             " - Email gönderiliyor: " + email);
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * SENKRON METOD - ANA THREAD'DE ÇALIŞIR
     * 
     * Bu metod @Async anotasyonu olmadığı için ana thread'de çalışır.
     * Metod çağrıldığında ana thread bloklanır.
     * 
     * @param studentName Öğrenci adı
     * @return İşlem sonucu
     */
    public String processStudentSync(String studentName) {
        System.out.println("Thread: " + Thread.currentThread().getName() + 
                         " - Senkron işlem: " + studentName);
        return "Senkron işlem tamamlandı: " + studentName;
    }
} 