package com.cl.service.impl;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.dao.RuchangxinxiDao;
import com.cl.entity.RuchangxinxiEntity;
import com.cl.entity.view.RuchangxinxiView;
import com.cl.service.RuchangxinxiService;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("ruchangxinxiService")
public class RuchangxinxiServiceImpl extends ServiceImpl<RuchangxinxiDao, RuchangxinxiEntity> implements RuchangxinxiService {


    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<RuchangxinxiEntity> page = this.selectPage(
                new Query<RuchangxinxiEntity>(params).getPage(),
                new EntityWrapper<RuchangxinxiEntity>()
        );
        return new PageUtils(page);
    }

    @Override
    public PageUtils queryPage(Map<String, Object> params, Wrapper<RuchangxinxiEntity> wrapper) {
        Page<RuchangxinxiView> page = new Query<RuchangxinxiView>(params).getPage();
        page.setRecords(baseMapper.selectListView(page, wrapper));
        PageUtils pageUtil = new PageUtils(page);
        return pageUtil;
    }

    @Override
    public List<RuchangxinxiView> selectListView(Wrapper<RuchangxinxiEntity> wrapper) {
        return baseMapper.selectListView(wrapper);
    }

    @Override
    public RuchangxinxiView selectView(Wrapper<RuchangxinxiEntity> wrapper) {
        return baseMapper.selectView(wrapper);
    }


}
