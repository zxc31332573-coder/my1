package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.entity.ShebeixinxiEntity;
import com.cl.entity.view.ShebeixinxiView;
import com.cl.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 设备信息
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:59
 */
public interface ShebeixinxiService extends IService<ShebeixinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<ShebeixinxiView> selectListView(Wrapper<ShebeixinxiEntity> wrapper);

    ShebeixinxiView selectView(@Param("ew") Wrapper<ShebeixinxiEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<ShebeixinxiEntity> wrapper);


}

