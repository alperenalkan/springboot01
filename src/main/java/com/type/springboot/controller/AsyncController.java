package com.type.springboot.controller;

import com.type.springboot.service.AsyncService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

/**
 * ASYNC CONTROLLER SINIFI
 * 
 * Bu controller, asenkron işlemlerin nasıl çağrıldığını ve sonuçlarının
 * nasıl beklendiğini gösterir.
 * 
 * @RestController: REST API endpoint'leri sağlar
 * @RequestMapping: Tüm endpoint'lerin /api/async ile başlamasını sağlar
 */
@RestController
@RequestMapping("/api/async")
public class AsyncController {

    @Autowired
    private AsyncService asyncService;

    /**
     * ASENKRON İŞLEM TEST ENDPOINT'İ
     * 
     * Bu endpoint hem senkron hem asenkron işlemi aynı anda çalıştırır.
     * 
     * Çalışma Sırası:
     * 1. Ana thread'de senkron işlem başlar
     * 2. Asenkron işlem farklı thread'de başlar
     * 3. Ana thread asenkron işlemin sonucunu bekler
     * 4. Her iki sonuç da döndürülür
     * 
     * @param studentName Öğrenci adı
     * @return Senkron ve asenkron işlem sonuçları
     */
    @GetMapping("/process/{studentName}")
    public String processStudentAsync(@PathVariable String studentName) {
        // Ana thread'in adını yazdır
        System.out.println("Ana Thread: " + Thread.currentThread().getName());
        
        // ASENKRON İŞLEM BAŞLAT
        // Bu satır hemen döner, işlem arka planda devam eder
        CompletableFuture<String> future = asyncService.processStudentAsync(studentName);
        
        // SENKRON İŞLEM YAP
        // Bu satır ana thread'i bloklar, işlem bitene kadar bekler
        String syncResult = asyncService.processStudentSync(studentName);
        
        try {
            // ASENKRON İŞLEMİN SONUCUNU BEKLE
            // .get() metodu asenkron işlem bitene kadar bekler
            String asyncResult = future.get();
            
            return "Senkron: " + syncResult + " | Asenkron: " + asyncResult;
            
        } catch (InterruptedException | ExecutionException e) {
            return "Hata: " + e.getMessage();
        }
    }

    /**
     * ÇOKLU ASENKRON İŞLEM TEST ENDPOINT'İ
     * 
     * Bu endpoint birden fazla asenkron işlemi aynı anda çalıştırır.
     * 
     * Avantajları:
     * - Tüm işlemler paralel çalışır
     * - Toplam süre en uzun işlemin süresi kadar olur
     * - Thread pool sayesinde kaynaklar verimli kullanılır
     * 
     * @return Tüm asenkron işlemlerin sonuçları
     */
    @GetMapping("/process-multiple")
    public String processMultipleStudents() {
        System.out.println("Ana Thread: " + Thread.currentThread().getName());
        
        // BİRDEN FAZLA ASENKRON İŞLEM BAŞLAT
        // Bu işlemler aynı anda farklı thread'lerde çalışır
        CompletableFuture<String> future1 = asyncService.processStudentAsync("Alperen");
        CompletableFuture<String> future2 = asyncService.processStudentAsync("Veli");
        CompletableFuture<String> future3 = asyncService.processStudentAsync("Ayşe");
        
        // EMAIL GÖNDERİMİ (VOID ASENKRON METOD)
        // Bu metodlar sonuç döndürmez, sadece işlem yapar
        asyncService.sendEmailAsync("alperen@email.com", "Hoş geldin!");
        asyncService.sendEmailAsync("veli@email.com", "Hoş geldin!");
        
        try {
            // TÜM İŞLEMLERİN TAMAMLANMASINI BEKLE
            // Her .get() çağrısı ilgili işlemin bitmesini bekler
            String result1 = future1.get();
            String result2 = future2.get();
            String result3 = future3.get();
            
            return "Sonuçlar: " + result1 + " | " + result2 + " | " + result3;
            
        } catch (InterruptedException | ExecutionException e) {
            return "Hata: " + e.getMessage();
        }
    }
} 