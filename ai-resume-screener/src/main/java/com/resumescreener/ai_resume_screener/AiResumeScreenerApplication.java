package com.resumescreener.ai_resume_screener;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AiResumeScreenerApplication {

	public static void main(String[] args) {
		SpringApplication.run(AiResumeScreenerApplication.class, args);
	}

}
//com.resumescreener/
//        ├── config/          ← Security, JWT, CORS, WebClient config
//├── controller/      ← REST endpoints
//├── service/         ← Business logic
//├── repository/      ← JPA interfaces
//├── model/           ← Entity classes (DB tables)
//├── dto/             ← Request/Response objects
//├── security/        ← JWT filter, UserDetails
//└── exception/       ← Global error handling