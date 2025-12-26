package com.cl.service.impl;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.dao.ChuchangxinxiDao;
import com.cl.entity.ChuchangxinxiEntity;
import com.cl.entity.view.ChuchangxinxiView;
import com.cl.service.ChuchangxinxiService;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("chuchangxinxiService")
public class ChuchangxinxiServiceImpl extends ServiceImpl<ChuchangxinxiDao, ChuchangxinxiEntity> implements ChuchangxinxiService {


    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ChuchangxinxiEntity> page = this.selectPage(
                new Query<ChuchangxinxiEntity>(params).getPage(),
                new EntityWrapper<ChuchangxinxiEntity>()
        );
        return new PageUtils(page);
    }

    @Override
    public PageUtils queryPage(Map<String, Object> params, Wrapper<ChuchangxinxiEntity> wrapper) {
        Page<ChuchangxinxiView> page = new Query<ChuchangxinxiView>(params).getPage();
        page.setRecords(baseMapper.selectListView(page, wrapper));
        PageUtils pageUtil = new PageUtils(page);
        return pageUtil;
    }

    @Override
    public List<ChuchangxinxiView> selectListView(Wrapper<ChuchangxinxiEntity> wrapper) {
        return baseMapper.selectListView(wrapper);
    }

    @Override
    public ChuchangxinxiView selectView(Wrapper<ChuchangxinxiEntity> wrapper) {
        return baseMapper.selectView(wrapper);
    }


}
