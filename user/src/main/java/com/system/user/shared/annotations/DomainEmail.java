package com.system.user.shared.annotations;
import com.system.user.config.security.EmailValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = EmailValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface DomainEmail {
    String message() default "Email deve terminar com @zune.com.br";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}