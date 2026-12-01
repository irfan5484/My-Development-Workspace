
package com.coders.springaop.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class StudentAop {


	Logger logger = LoggerFactory.getLogger(StudentAop.class);
//	@Before("execution(public void com.coders.springaop.service.StudenttService.insertStudent(com.coders.springaop.model.Student))")
    @Before("execution(public * com.coders.springaop.service.*.*(..))")
    public void display(JoinPoint point) {
//    	logger.info("Student insertion started... ❤️❤️❤️");
//    	logger.error("Student insertion started... ❤️❤️❤️");
//    	logger.warn("Student insertion started... ❤️❤️❤️");
        System.out.println("Student insertion started... ❤️❤️❤️");
        System.out.println(point.getSignature().getName());
    }
    
    @AfterThrowing("execution(public void com.coders.springaop.service.StudenttService.insertStudent(com.coders.springaop.model.Student))")
    public void execeptionMethod() {
        System.out.println("we are getting execption.......❌❌❌❌❌");
    } 
    
}