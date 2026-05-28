package com.lhy.styon.admin.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * MyBatis相关配置
 */
@Configuration
@EnableTransactionManagement
@MapperScan({"com.lhy.styon.mapper","com.lhy.styon.admin.dao"})
public class MyBatisConfig {
}
