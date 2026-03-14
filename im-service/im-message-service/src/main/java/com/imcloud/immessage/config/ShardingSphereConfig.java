package com.imcloud.immessage.config;

import org.apache.shardingsphere.driver.api.ShardingSphereDataSourceFactory;
import org.apache.shardingsphere.infra.algorithm.keygen.SnowflakeKeyGenerateAlgorithm;
import org.apache.shardingsphere.infra.config.algorithm.AlgorithmConfiguration;
import org.apache.shardingsphere.infra.config.algorithm.AlgorithmConfigurationBuilder;
import org.apache.shardingsphere.sharding.api.config.ShardingRuleConfiguration;
import org.apache.shardingsphere.sharding.api.config.keygen.KeyGenerateAlgorithmConfiguration;
import org.apache.shardingsphere.sharding.api.config.rule.ShardingTableRuleConfiguration;
import org.apache.shardingsphere.sharding.api.config.strategy.sharding.StandardShardingStrategyConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;

import javax.sql.DataSource;
import java.sql.SQLException;
import java.util.*;

@Configuration
public class ShardingSphereConfig {

    @Bean
    public DataSource dataSource() throws SQLException {
        ShardingRuleConfiguration shardingRuleConfig = new ShardingRuleConfiguration();
        
        // 配置分片规则：按消息ID取模分片
        ShardingTableRuleConfiguration tableRuleConfig = new ShardingTableRuleConfiguration(
            "im_message", "im_message_${0..3}"
        );
        
        // 配置分片算法：消息ID取模
        Map<String, AlgorithmConfiguration> shardingAlgorithms = new HashMap<>();
        
        // 消息ID取模分片算法
        Map<String, Object> modProps = new HashMap<>();
        modProps.put("sharding-count", 4);
        shardingAlgorithms.put("mod", AlgorithmConfigurationBuilder.build("MOD", modProps));
        
        tableRuleConfig.setDatabaseShardingStrategy(
            new StandardShardingStrategyConfiguration("mod", "mod"));
        tableRuleConfig.setTableShardingStrategy(
            new StandardShardingStrategyConfiguration("mod", "mod"));
        
        // 配置雪花算法生成ID
        KeyGenerateAlgorithmConfiguration keyConfig = new KeyGenerateAlgorithmConfiguration(
            "snowflake", new SnowflakeKeyGenerateAlgorithm()
        );
        
        shardingRuleConfig.getTables().add(tableRuleConfig);
        shardingRuleConfig.setShardingAlgorithms(shardingAlgorithms);
        shardingRuleConfig.setDefaultKeyGenerateAlgorithm(keyConfig);
        
        // 配置数据源 (4个数据源模拟4库)
        Map<String, DataSource> dataSourceMap = createDataSourceMap();
        
        return ShardingSphereDataSourceFactory.createDataSource(
            dataSourceMap, 
            Collections.singleton(shardingRuleConfig), 
            new Properties()
        );
    }

    private Map<String, DataSource> createDataSourceMap() {
        Map<String, DataSource> dataSourceMap = new HashMap<>();
        // 这里通过HikariCP创建多个数据源
        // 实际生产环境需要配置多个数据库实例
        // 为简化演示，返回空map，实际使用需要配置
        return dataSourceMap;
    }
}
