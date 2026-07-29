package com.generation.lojagames.validation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = IdadeMinimaValidator.class) // Aponta para a classe do próximo passo
public @interface IdadeMinima {
    
    String message() default "O usuário deve ter pelo menos 18 anos";
    Class[] groups() default {};
    Class[] payload() default {};
    
    int valor() default 18; // Permite mudar a idade se precisar no futuro
}