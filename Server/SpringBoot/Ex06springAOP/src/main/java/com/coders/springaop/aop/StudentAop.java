
package com.coders.springaop.aop;

import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class StudentAop {

//	@Before("execution(public void com.coders.springaop.service.StudenttService.insertStudent(com.coders.springaop.model.Student))")
    @Before("execution(public * com.coders.springaop.service.*.*(..))")
    public void display() {
        System.out.println("Student insertion started... ❤️❤️❤️");
    }
    
    @AfterThrowing("execution(public void com.coders.springaop.service.StudenttService.insertStudent(com.coders.springaop.model.Student))")
    public void execeptionMethod() {
        System.out.println("we are getting execption.......❌❌❌❌❌");
    } 
    
}