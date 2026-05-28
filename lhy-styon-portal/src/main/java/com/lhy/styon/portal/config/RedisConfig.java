package com.lhy.styon.portal.config;

import com.lhy.styon.common.config.BaseRedisConfig;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Configuration;

/**
 * Redis相关配置
 * Created by yun.tan
 */
@EnableCaching
@Configuration
public class RedisConfig extends BaseRedisConfig {

}
