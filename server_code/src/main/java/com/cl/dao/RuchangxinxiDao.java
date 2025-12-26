package com.cl.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.cl.entity.RuchangxinxiEntity;
import com.cl.entity.view.RuchangxinxiView;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 入场信息
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:58
 */
public interface RuchangxinxiDao extends BaseMapper<RuchangxinxiEntity> {

    List<RuchangxinxiView> selectListView(@Param("ew") Wrapper<RuchangxinxiEntity> wrapper);

    List<RuchangxinxiView> selectListView(Pagination page, @Param("ew") Wrapper<RuchangxinxiEntity> wrapper);

    RuchangxinxiView selectView(@Param("ew") Wrapper<RuchangxinxiEntity> wrapper);


}
