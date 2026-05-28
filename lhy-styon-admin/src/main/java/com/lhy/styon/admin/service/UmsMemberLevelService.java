package com.lhy.styon.admin.service;

import com.lhy.styon.model.UmsMemberLevel;

import java.util.List;

/**
 * 会员等级管理Service
 * Created by yun.tan
 */
public interface UmsMemberLevelService {
    /**
     * 获取所有会员登录
     * @param defaultStatus 是否为默认会员
     */
    List<UmsMemberLevel> list(Integer defaultStatus);
}
