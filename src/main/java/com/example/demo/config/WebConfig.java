package com.example.demo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Paths;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String uploadPath = Paths.get(System.getProperty("user.dir"), "uploads")//获取当前 Java 程序运行时的工作目录并再拼接一个 uploads 子目录
                .toAbsolutePath()//把路径转成绝对路径
                .toUri()//把文件路径转成 URI 格式
                .toString();

        registry.addResourceHandler("/uploads/**")//凡是浏览器访问路径以 /uploads/ 开头的请求，都交给这个资源处理器来处理
                .addResourceLocations(uploadPath);//把上面URL 规则，映射到真实的磁盘目录
    }
}
