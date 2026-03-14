package com.imcloud.imcommon.result;

public enum ResultCode {
    SUCCESS(0, "success"),
    
    // 客户端错误 1xxx
    PARAM_ERROR(1001, "参数错误"),
    PARAM_MISSING(1002, "缺少必填参数"),
    PARAM_INVALID(1003, "参数格式错误"),
    
    // 认证错误 2xxx
    UNAUTHORIZED(2001, "未登录"),
    TOKEN_EXPIRED(2002, "Token已过期"),
    TOKEN_INVALID(2003, "Token无效"),
    PASSWORD_ERROR(2004, "用户名或密码错误"),
    FORBIDDEN(2005, "无权限访问"),
    
    // 业务错误 3xxx
    USER_NOT_FOUND(3001, "用户不存在"),
    USER_EXISTS(3002, "用户已存在"),
    FRIEND_NOT_FOUND(3003, "好友不存在"),
    FRIEND_ALREADY(3004, "已经是好友"),
    FRIEND_REQUEST_EXISTS(3005, "已存在好友申请"),
    GROUP_NOT_FOUND(3006, "群组不存在"),
    GROUP_FULL(3007, "群成员已满"),
    NOT_GROUP_OWNER(3008, "非群主无法操作"),
    MESSAGE_SEND_FAILED(3009, "消息发送失败"),
    FILE_UPLOAD_FAILED(3010, "文件上传失败"),
    
    // 服务错误 4xxx
    TOO_MANY_REQUESTS(4001, "请求过于频繁"),
    SERVICE_UNAVAILABLE(4002, "服务暂不可用"),
    INTERNAL_SERVER_ERROR(5001, "服务器内部错误"),
    NOT_IMPLEMENTED(5002, "接口未实现"),
    THIRD_PARTY_ERROR(5003, "第三方服务错误");

    private final int code;
    private final String message;

    ResultCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() { return code; }
    public String getMessage() { return message; }
}
