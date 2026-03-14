package com.imcloud.imcommon.core.sentinel;

import com.alibaba.csp.sentinel.adapter.spring.webmvc.callback.BlockExceptionHandler;
import com.alibaba.csp.sentinel.adapter.spring.webmvc.callback.RequestOriginParser;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.alibaba.csp.sentinel.slots.block.authority.AuthorityException;
import com.alibaba.csp.sentinel.slots.block.degrade.DegradeException;
import com.alibaba.csp.sentinel.slots.block.flow.FlowException;
import com.alibaba.csp.sentinel.slots.block.flow.param.ParamFlowException;
import com.alibaba.csp.sentinel.slots.system.SystemBlockException;
import com.imcloud.imcommon.result.Result;
import com.imcloud.imcommon.result.ResultCode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class SentinelBlockHandler implements BlockExceptionHandler, RequestOriginParser {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, BlockException e) throws Exception {
        Result<?> result;
        
        if (e instanceof FlowException) {
            result = Result.fail(ResultCode.TOO_MANY_REQUESTS, "请求过于频繁，请稍后重试");
        } else if (e instanceof DegradeException) {
            result = Result.fail(ResultCode.SERVICE_UNAVAILABLE, "服务降级中，请稍后重试");
        } else if (e instanceof ParamFlowException) {
            result = Result.fail(ResultCode.TOO_MANY_REQUESTS, "参数限流触发");
        } else if (e instanceof AuthorityException) {
            result = Result.fail(ResultCode.FORBIDDEN, "无访问权限");
        } else if (e instanceof SystemBlockException) {
            result = Result.fail(ResultCode.SERVICE_UNAVAILABLE, "系统繁忙");
        } else {
            result = Result.fail(ResultCode.INTERNAL_SERVER_ERROR, "未知错误");
        }
        
        response.setStatus(429);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write(objectMapper.writeValueAsString(result));
    }

    @Override
    public String parseOrigin(HttpServletRequest request) {
        // 从请求头获取调用来源
        return request.getHeader("X-Source");
    }
}
