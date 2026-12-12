package ru.yaropolov.MySecondTestAppSpringBoot.service;

import org.springframework.validation.BindingResult;
import ru.yaropolov.MySecondTestAppSpringBoot.exception.ValidationFailedException;

public interface ValidationService {
    void isValid(BindingResult bindingResult) throws ValidationFailedException;
}