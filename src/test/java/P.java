// 路径示例：src/test/java/com/edu/test/PasswordEncoderTest.java
//package com.edu.test;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class P {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String rawPassword = "123456"; // 要加密的明文密码
        String encodedPassword = encoder.encode(rawPassword);
        System.out.println("加密后的密码：" + encodedPassword); // 复制此结果到数据库


    }


}