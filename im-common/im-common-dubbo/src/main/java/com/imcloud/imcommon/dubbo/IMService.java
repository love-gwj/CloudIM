package com.imcloud.imcommon.dubbo;

import org.apache.dubbo.config.annotation.DubboService;
import java.lang.annotation.*;

@DubboService(version = "1.0.0", group = "im-cloud", timeout = 5000, retries = 0)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface IMService {
    String version() default "1.0.0";
    String group() default "im-cloud";
    int timeout() default 5000;
    int retries() default 0;
}
