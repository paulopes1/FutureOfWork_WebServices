package com.system.user.config.security;
import com.system.user.shared.annotations.DomainEmail;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class EmailValidator implements ConstraintValidator<DomainEmail, String> {

    private static final String DOMAIN = "@domimio.com.br"; // Alterar conforme caso de uso

    @Override
    public boolean isValid(String email, ConstraintValidatorContext context) {
        return email != null && email.endsWith(DOMAIN);
    }
}
