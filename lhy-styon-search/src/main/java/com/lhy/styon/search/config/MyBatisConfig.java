package com.lhy.styon.search.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

/**
 * MyBatis相关配置
 */
@Configuration
@MapperScan({"com.lhy.styon.mapper","com.lhy.styon.search.dao"})
public class MyBatisConfig {
}
