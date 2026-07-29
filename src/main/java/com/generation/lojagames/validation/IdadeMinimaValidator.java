package com.generation.lojagames.validation;

import java.time.LocalDate;
import java.time.Period;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

// A CORREÇÃO ESTÁ AQUI NESTA LINHA ABAIXO:
public class IdadeMinimaValidator implements ConstraintValidator<IdadeMinima, LocalDate> {

    private int idadeMinima;

    @Override
    public void initialize(IdadeMinima constraintAnnotation) {
        this.idadeMinima = constraintAnnotation.valor();
    }

    @Override
    public boolean isValid(LocalDate dataNascimento, ConstraintValidatorContext context) {
        if (dataNascimento == null) {
            return false; // Deixa o @NotNull (se houver) tratar isso, ou barra direto
        }
        
        // Calcula a diferença em anos entre o nascimento e a data de hoje
        int idade = Period.between(dataNascimento, LocalDate.now()).getYears();
        
        return idade >= idadeMinima;
    }
}