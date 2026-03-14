package com.imcloud.imcommon.core.sentinel;

import com.alibaba.csp.sentinel.annotation.aspectj.SentinelResource;
import java.lang.annotation.*;

@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@SentinelResource(
    value = "customResource",
    blockHandler = "handleBlock",
    fallback = "handleFallback"
)
public @interface CustomSentinel {
    String value() default "";
    int flowRate() default 100;
    int warmUpPeriodSec() default 10;
    int timeout() default 5000;
    int degradeRt() default 2000;
    int degradeCount() default 5;
}
