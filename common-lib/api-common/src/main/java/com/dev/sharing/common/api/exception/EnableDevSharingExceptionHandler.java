package com.dev.sharing.common.api.exception;

import com.dev.sharing.common.api.i18n.DevSharingMessageSourceConfig;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.context.annotation.Import;

// The service must provide i18n/messages, i18n/errors and i18n/validations bundles on its classpath
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Import(
    {
        DevSharingMessageSourceConfig.class,
        DevSharingExceptionHandler.class
    }
)
public @interface EnableDevSharingExceptionHandler {

}
