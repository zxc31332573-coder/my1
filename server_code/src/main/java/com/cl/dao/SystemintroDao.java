package com.cl.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.cl.entity.SystemintroEntity;
import com.cl.entity.view.SystemintroView;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 网站介绍
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:58
 */
public interface SystemintroDao extends BaseMapper<SystemintroEntity> {

    List<SystemintroView> selectListView(@Param("ew") Wrapper<SystemintroEntity> wrapper);

    List<SystemintroView> selectListView(Pagination page, @Param("ew") Wrapper<SystemintroEntity> wrapper);

    SystemintroView selectView(@Param("ew") Wrapper<SystemintroEntity> wrapper);


}
