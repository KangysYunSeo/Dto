package com.example.dto;

import org.h2.tools.Server;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@SpringBootApplication
@EnableJpaAuditing
public class DtoApplication {

    public static void main(String[] args) throws SQLException {

        // 데이터베이스 먼저 생성
        Connection conn = DriverManager.getConnection(
                "jdbc:h2:mem:demo;DB_CLOSE_DELAY=-1",
                "sa",
                "sa1234"
        );

        // H2 TCP 서버 실행
        Server.createTcpServer("-tcp", "-tcpPort", "9092").start();

        // Spring Boot 실행
        SpringApplication.run(DtoApplication.class, args);
    }
}