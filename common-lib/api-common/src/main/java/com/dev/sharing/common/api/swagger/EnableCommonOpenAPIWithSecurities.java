package com.dev.sharing.common.api.swagger;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.context.annotation.Import;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Import(
    {
        OpenAPIConfig.class,
        OpenAPISecurityProperties.class,
        OpenAPISecurityConfig.class
    }
)
public @interface EnableCommonOpenAPIWithSecurities {

}
