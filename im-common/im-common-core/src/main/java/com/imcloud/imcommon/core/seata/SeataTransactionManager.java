package com.imcloud.imcommon.core.seata;

import io.seata.rm.GlobalLockTemplate;
import io.seata.spring.annotation.GlobalTransactional;
import org.springframework.stereotype.Component;

@Component
public class SeataTransactionManager {

    @GlobalTransactional(timeoutMills = 30000, name = "im-cloud-tx")
    public void executeInTransaction(Runnable action) {
        action.run();
    }

    public <T> T executeInTransaction(java.util.function.Supplier<T> action) {
        return GlobalLockTemplate.getGlobalLockTemplate().execute(action);
    }
}
