package com.lhy.styon.admin.service.impl;

import com.lhy.styon.mapper.UmsMemberLevelMapper;
import com.lhy.styon.model.UmsMemberLevel;
import com.lhy.styon.model.UmsMemberLevelExample;
import com.lhy.styon.admin.service.UmsMemberLevelService;
import com.lhy.styon.model.UmsMemberLevelExample;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 会员等级管理Service实现类
 * Created by yun.tan
 */
@Service
public class UmsMemberLevelServiceImpl implements UmsMemberLevelService{
    @Autowired
    private UmsMemberLevelMapper memberLevelMapper;
    @Override
    public List<UmsMemberLevel> list(Integer defaultStatus) {
        UmsMemberLevelExample example = new UmsMemberLevelExample();
        example.createCriteria().andDefaultStatusEqualTo(defaultStatus);
        return memberLevelMapper.selectByExample(example);
    }
}
