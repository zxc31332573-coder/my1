package com.cl.service.impl;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.dao.QuxiaojiluDao;
import com.cl.entity.QuxiaojiluEntity;
import com.cl.entity.view.QuxiaojiluView;
import com.cl.service.QuxiaojiluService;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("quxiaojiluService")
public class QuxiaojiluServiceImpl extends ServiceImpl<QuxiaojiluDao, QuxiaojiluEntity> implements QuxiaojiluService {


    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<QuxiaojiluEntity> page = this.selectPage(
                new Query<QuxiaojiluEntity>(params).getPage(),
                new EntityWrapper<QuxiaojiluEntity>()
        );
        return new PageUtils(page);
    }

    @Override
    public PageUtils queryPage(Map<String, Object> params, Wrapper<QuxiaojiluEntity> wrapper) {
        Page<QuxiaojiluView> page = new Query<QuxiaojiluView>(params).getPage();
        page.setRecords(baseMapper.selectListView(page, wrapper));
        PageUtils pageUtil = new PageUtils(page);
        return pageUtil;
    }

    @Override
    public List<QuxiaojiluView> selectListView(Wrapper<QuxiaojiluEntity> wrapper) {
        return baseMapper.selectListView(wrapper);
    }

    @Override
    public QuxiaojiluView selectView(Wrapper<QuxiaojiluEntity> wrapper) {
        return baseMapper.selectView(wrapper);
    }


}
