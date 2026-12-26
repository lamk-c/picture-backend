package com.yu.picturebackend;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;


@SpringBootApplication
/*找数据库操作接口*/
@MapperScan("com.yu.picturebackend.mapper")
/*开启 AOP（面向切面编程）*/
@EnableAspectJAutoProxy(exposeProxy = true)
public class PictureBackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(PictureBackendApplication.class, args);
    }

}
