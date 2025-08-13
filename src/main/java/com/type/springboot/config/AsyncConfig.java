package com.type.springboot.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;

/**
 * ASYNC CONFIGURATION SINIFI
 * 
 * Bu sınıf Spring'de asenkron işlemler için thread pool'ları yönetir.
 * 
 * @EnableAsync: Spring'e asenkron işlemleri aktif etmesini söyler
 * @Configuration: Bu sınıfın Spring konfigürasyon sınıfı olduğunu belirtir
 */
@Configuration
@EnableAsync
public class AsyncConfig {

    /**
     * THREAD POOL TASK EXECUTOR BEAN'I
     * 
     * Bu metod, asenkron işlemler için kullanılacak thread pool'u oluşturur.
     * 
     * Thread Pool Nedir?
     * - Hazır thread'lerin bulunduğu bir havuz
     * - Yeni thread oluşturmak yerine hazır thread'leri kullanır
     * - Performans artışı sağlar
     * 
     * @return Thread pool executor
     */
    @Bean(name = "taskExecutor")
    public Executor taskExecutor() {
        // ThreadPoolTaskExecutor: Spring'in thread pool implementasyonu
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        
        // CORE POOL SIZE (2)
        // - Minimum thread sayısı
        // - Uygulama başladığında 2 thread hazır olur
        // - Bu thread'ler sürekli aktif kalır
        executor.setCorePoolSize(2);
        
        // MAX POOL SIZE (4)
        // - Maksimum thread sayısı
        // - Yük altında 4 thread'e kadar çıkabilir
        // - Yük azaldığında core pool size'a döner
        executor.setMaxPoolSize(4);
        
        // QUEUE CAPACITY (100)
        // - Thread'ler meşgul olduğunda gelen işler kuyruğa alınır
        // - Kuyruk dolduğunda yeni thread'ler oluşturulur
        // - 100 iş kuyrukta bekleyebilir
        executor.setQueueCapacity(100);
        
        // THREAD NAME PREFIX
        // - Thread'lerin isimlerinin başına eklenir
        // - Debugging için faydalı
        // - Örnek: "AsyncThread-1", "AsyncThread-2"
        executor.setThreadNamePrefix("AsyncThread-");
        
        // Thread pool'u başlat
        executor.initialize();
        
        return executor;
    }
} 