package com.beyouself.health.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 跨域配置类，允许前端携带Cookie传递Session
 */
@Configuration // 标记为配置类，Spring Boot 启动时自动加载
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // 对所有后端接口生效
                // 重点：替换为你的 Vue3 项目实际运行地址（Vue3 默认启动端口是 5173，不是 8080）
                .allowedOrigins("http://localhost:5173") 
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // 允许的请求方法
                .allowedHeaders("*") // 允许所有请求头
                .allowCredentials(true) // 关键：开启允许携带Cookie（Session 依赖此配置）
                .maxAge(3600); // 预检请求缓存时间，减少重复OPTIONS请求
    }
}