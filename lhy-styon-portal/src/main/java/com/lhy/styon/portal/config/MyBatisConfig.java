package com.lhy.styon.portal.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * MyBatis相关配置
 * Created by yun.tan
 */
@Configuration
@EnableTransactionManagement
@MapperScan("com.lhy.styon.**.mapper,com.lhy.styon.**.dao")
public class MyBatisConfig {
}
