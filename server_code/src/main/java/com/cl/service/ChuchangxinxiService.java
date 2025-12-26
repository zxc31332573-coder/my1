package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.entity.ChuchangxinxiEntity;
import com.cl.entity.view.ChuchangxinxiView;
import com.cl.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 出场信息
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:59
 */
public interface ChuchangxinxiService extends IService<ChuchangxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<ChuchangxinxiView> selectListView(Wrapper<ChuchangxinxiEntity> wrapper);

    ChuchangxinxiView selectView(@Param("ew") Wrapper<ChuchangxinxiEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<ChuchangxinxiEntity> wrapper);


}

