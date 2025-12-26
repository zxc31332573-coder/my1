package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.entity.CheweixinxiEntity;
import com.cl.entity.view.CheweixinxiView;
import com.cl.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 车位信息
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:58
 */
public interface CheweixinxiService extends IService<CheweixinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<CheweixinxiView> selectListView(Wrapper<CheweixinxiEntity> wrapper);

    CheweixinxiView selectView(@Param("ew") Wrapper<CheweixinxiEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<CheweixinxiEntity> wrapper);


    List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<CheweixinxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<CheweixinxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<CheweixinxiEntity> wrapper);


}

