package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.entity.SystemintroEntity;
import com.cl.entity.view.SystemintroView;
import com.cl.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 网站介绍
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:58
 */
public interface SystemintroService extends IService<SystemintroEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<SystemintroView> selectListView(Wrapper<SystemintroEntity> wrapper);

    SystemintroView selectView(@Param("ew") Wrapper<SystemintroEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<SystemintroEntity> wrapper);


}

