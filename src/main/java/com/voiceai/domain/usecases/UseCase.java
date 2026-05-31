package com.voiceai.domain.usecases;

import org.springframework.stereotype.Component;

import java.lang.annotation.*;

/**
 * Marca classes como Use Cases da camada de aplicação.
 * Semanticamente equivalente a @Component do Spring.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Component
public @interface UseCase {
}
