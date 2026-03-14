package com.imcloud.imcommon.dubbo;

import org.apache.dubbo.config.annotation.DubboReference;
import java.lang.annotation.*;

@DubboReference(version = "1.0.0", group = "im-cloud", timeout = 5000, check = false)
@Target({ElementType.FIELD, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface IMReference {
    String version() default "1.0.0";
    String group() default "im-cloud";
    int timeout() default 5000;
    boolean check() default false;
}
