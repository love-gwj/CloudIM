package com.imcloud.imcommon.constant;

public class IMConstants {
    // Token
    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String TOKEN_HEADER = "Authorization";
    public static final String USER_ID_HEADER = "X-User-Id";
    public static final String USER_NAME_HEADER = "X-User-Name";

    // Redis Keys
    public static final String REDIS_USER_TOKEN = "im:user:token:";
    public static final String REDIS_USER_INFO = "im:user:info:";
    public static final String REDIS_USER_ONLINE = "im:user:online:";
    public static final String REDIS_USER_CHANNEL = "im:user:channel:";
    public static final String REDIS_IM_SERVER = "im:server:";
    public static final String REDIS_DISTRIBUTED_LOCK = "im:lock:";

    // RocketMQ Topics
    public static final String MQ_TOPIC_MESSAGE = "IM_MESSAGE_TOPIC";
    public static final String MQ_TOPIC_NOTIFY = "IM_NOTIFY_TOPIC";
    public static final String MQ_TOPIC_PUSH = "IM_PUSH_TOPIC";
    public static final String MQ_GROUP_MESSAGE = "IM_MESSAGE_GROUP";
    public static final String MQ_GROUP_NOTIFY = "IM_NOTIFY_GROUP";

    // Netty
    public static final int NETTY_PORT = 8888;
    public static final int NETTY_BOSS_THREADS = 1;
    public static final int NETTY_WORKER_THREADS = 12;
    public static final int NETTY_MAX_FRAME = 65535;

    // WebSocket
    public static final String WS_PATH = "/ws";
    public static final int WS_HEARTBEAT_INTERVAL = 30;
    public static final int WS_HEARTBEAT_TIMEOUT = 60;
}
