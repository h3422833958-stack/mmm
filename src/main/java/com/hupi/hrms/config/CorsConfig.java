package com.hupi.hrms.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

/**
 * 全局CORS配置类
 * 解决前后端分离项目中的跨域问题
 */
@Configuration
public class CorsConfig {

    @Bean
    public CorsFilter corsFilter() {
        // 1. 创建CORS配置对象
        CorsConfiguration config = new CorsConfiguration();
        
        // 2. 设置允许的源（前端域名）
        config.addAllowedOriginPattern("*"); // 允许所有域名访问
        
        // 3. 设置是否允许发送Cookie
        config.setAllowCredentials(true);
        
        // 4. 设置允许的请求方法
        config.addAllowedMethod("*"); // 允许所有HTTP方法（GET, POST, PUT, DELETE等）
        
        // 5. 设置允许的请求头
        config.addAllowedHeader("*"); // 允许所有请求头
        
        // 6. 设置暴露的响应头（前端可以获取的响应头）
        config.addExposedHeader("token");
        
        // 7. 创建URL映射源
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        
        // 8. 注册CORS配置，对所有URL生效
        source.registerCorsConfiguration("/**", config);
        
        // 9. 返回CORS过滤器
        return new CorsFilter(source);
    }
}