package com.cl.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.cl.entity.ShebeixinxiEntity;
import com.cl.entity.view.ShebeixinxiView;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 设备信息
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:59
 */
public interface ShebeixinxiDao extends BaseMapper<ShebeixinxiEntity> {

    List<ShebeixinxiView> selectListView(@Param("ew") Wrapper<ShebeixinxiEntity> wrapper);

    List<ShebeixinxiView> selectListView(Pagination page, @Param("ew") Wrapper<ShebeixinxiEntity> wrapper);

    ShebeixinxiView selectView(@Param("ew") Wrapper<ShebeixinxiEntity> wrapper);


}
