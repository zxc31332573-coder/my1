package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.entity.RuchangxinxiEntity;
import com.cl.entity.view.RuchangxinxiView;
import com.cl.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 入场信息
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:58
 */
public interface RuchangxinxiService extends IService<RuchangxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<RuchangxinxiView> selectListView(Wrapper<RuchangxinxiEntity> wrapper);

    RuchangxinxiView selectView(@Param("ew") Wrapper<RuchangxinxiEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<RuchangxinxiEntity> wrapper);


}

