package com.lhy.styon.agent.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

/**
 * MyBatis相关配置
 * Created by yun.tan
 */
@Configuration
@MapperScan("com.lhy.styon.mapper")
public class MyBatisConfig {
}
