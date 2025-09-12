package com.example.javasilverquiz.config;

// Supabase設定は後で実装
// import io.supabase.SupabaseClient;
// import io.supabase.GoTrueClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SupabaseConfig {
    
    @Value("${supabase.url:}")
    private String supabaseUrl;
    
    @Value("${supabase.anon.key:}")
    private String supabaseAnonKey;
    
    @Value("${supabase.service.key:}")
    private String supabaseServiceKey;
    
    // Supabaseクライアントは後で実装
    /*
    @Bean
    public SupabaseClient supabaseClient() {
        return SupabaseClient.builder(supabaseUrl, supabaseAnonKey).build();
    }
    
    @Bean
    public SupabaseClient supabaseServiceClient() {
        return SupabaseClient.builder(supabaseUrl, supabaseServiceKey).build();
    }
    
    @Bean
    public GoTrueClient goTrueClient() {
        return GoTrueClient.builder(supabaseUrl, supabaseAnonKey).build();
    }
    */
}
