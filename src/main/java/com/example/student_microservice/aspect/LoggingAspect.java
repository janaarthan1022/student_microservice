package com.example.student_microservice.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

	private static Logger log = LoggerFactory.getLogger(LoggingAspect.class);
	private ObjectMapper objectMapper;

	public LoggingAspect(ObjectMapper objectMapper) {
		super();
		this.objectMapper = objectMapper;
	}

	// Pointcut for any REST controller method with Spring's mapping annotations
	@Pointcut("@annotation(org.springframework.web.bind.annotation.GetMapping) || "
			+ "@annotation(org.springframework.web.bind.annotation.PostMapping) || "
			+ "@annotation(org.springframework.web.bind.annotation.PutMapping) || "
			+ "@annotation(org.springframework.web.bind.annotation.DeleteMapping) || "
			+ "@annotation(org.springframework.web.bind.annotation.PatchMapping)")
	public void restControllerMethods() {
	}

	@Before("@annotation(getMapping)")
	public void logBeforeGet(JoinPoint joinPoint, GetMapping getMapping) {
		log.info("📌 [GET] {} called with args: {}", joinPoint.getSignature(), Arrays.toString(joinPoint.getArgs()));
	}

	@Before("@annotation(postMapping)")
	public void logBeforePost(JoinPoint joinPoint, PostMapping postMapping) {
		log.info("📌 [POST] {} called with args: {}", joinPoint.getSignature(), Arrays.toString(joinPoint.getArgs()));
	}

	@Before("@annotation(putMapping)")
	public void logBeforePut(JoinPoint joinPoint, PutMapping putMapping) {
		log.info("📌 [PUT] {} called with args: {}", joinPoint.getSignature(), Arrays.toString(joinPoint.getArgs()));
	}

	@Before("@annotation(patchMapping)")
	public void logBeforePatch(JoinPoint joinPoint, org.springframework.web.bind.annotation.PatchMapping patchMapping) {
	    try {
	        Object[] args = joinPoint.getArgs();
	        String json = objectMapper.writeValueAsString(args);
	        log.info("📌 [PATCH] {} called with args: {}", joinPoint.getSignature(), json);
	    } catch (Exception e) {
	        log.info("📌 [PATCH] {} called with raw args: {}", joinPoint.getSignature(), Arrays.toString(joinPoint.getArgs()));
	    }
	}

	@Before("@annotation(deleteMapping)")
	public void logBeforeDelete(JoinPoint joinPoint, DeleteMapping deleteMapping) {
		log.info("📌 [DELETE] {} called with args: {}", joinPoint.getSignature(), Arrays.toString(joinPoint.getArgs()));
	}

	@AfterReturning(pointcut = "restControllerMethods()", returning = "result")
	public void logAfterReturning(JoinPoint joinPoint, Object result) {
		String jsonResult = "";
		try {
			jsonResult = objectMapper.writeValueAsString(result);
			log.info("✅ Method {} completed. Response: {}", joinPoint.getSignature(), jsonResult);
		} catch (JsonProcessingException e) {
			log.warn("Could not serialize response to JSON for logging: {}", e.getMessage());
			log.info("✅ Method {} completed. Response (fallback): {}", joinPoint.getSignature(), jsonResult);
		}
	}

	@AfterThrowing(pointcut = "restControllerMethods()", throwing = "ex")
	public void logAfterThrowing(JoinPoint joinPoint, Throwable ex) {
		log.error("❌ Exception in {}: {}", joinPoint.getSignature(), ex.getMessage(), ex);
	}

	// --- Pointcut for all service methods ---
	@Pointcut("within(com.example.student_microservice.service..*)")
	public void serviceLayer() {
	}

	// --- Service Layer Logging ---
	@Before("serviceLayer()")
	public void logBeforeService(JoinPoint joinPoint) {
		try {
			String argsJson = objectMapper.writeValueAsString(joinPoint.getArgs());
			log.info("➡️ Entering Service: {} with args {}", joinPoint.getSignature(), argsJson);
		} catch (Exception e) {
			log.info("➡️ Entering Service: {} with raw args {}", joinPoint.getSignature(),
					Arrays.toString(joinPoint.getArgs()));
		}
	}

	@AfterReturning(pointcut = "serviceLayer()", returning = "result")
	public void logAfterService(JoinPoint joinPoint, Object result) {
		try {
			String json = objectMapper.writeValueAsString(result);
			log.info("⬅️ Exiting Service: {} with result {}", joinPoint.getSignature(), json);
		} catch (Exception e) {
			log.info("⬅️ Exiting Service: {} with result {}", joinPoint.getSignature(), result);
		}
	}

	@AfterThrowing(pointcut = "serviceLayer()", throwing = "ex")
	public void logServiceException(JoinPoint joinPoint, Throwable ex) {
		log.error("❌ Exception in Service {}: {}", joinPoint.getSignature(), ex.getMessage(), ex);
	}
	
	// --- Pointcut for Repository layer ---
    @Pointcut("within(com.example.student_microservice.repo..*)")
    public void repositoryLayer() {}

    // --- Before any repository call ---
    @Before("repositoryLayer()")
    public void logBeforeRepository(JoinPoint joinPoint) {
        try {
            String argsJson = objectMapper.writeValueAsString(joinPoint.getArgs());
            log.info("🗄️ Entering Repository: {} with args {}", joinPoint.getSignature(), argsJson);
        } catch (Exception e) {
            log.info("🗄️ Entering Repository: {} with raw args {}", joinPoint.getSignature(), Arrays.toString(joinPoint.getArgs()));
        }
    }

    // --- After successful repository call ---
    @AfterReturning(pointcut = "repositoryLayer()", returning = "result")
    public void logAfterRepository(JoinPoint joinPoint, Object result) {
        try {
            String json = objectMapper.writeValueAsString(result);
            log.info("🗄️ Exiting Repository: {} with result {}", joinPoint.getSignature(), json);
        } catch (Exception e) {
            log.info("🗄️ Exiting Repository: {} with result {}", joinPoint.getSignature(), result);
        }
    }

    // --- If repository throws exception ---
    @AfterThrowing(pointcut = "repositoryLayer()", throwing = "ex")
    public void logRepositoryException(JoinPoint joinPoint, Throwable ex) {
        log.error("❌ Exception in Repository {}: {}", joinPoint.getSignature(), ex.getMessage(), ex);
    }

}
