package com.cl.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.cl.entity.ChuchangxinxiEntity;
import com.cl.entity.view.ChuchangxinxiView;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 出场信息
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:59
 */
public interface ChuchangxinxiDao extends BaseMapper<ChuchangxinxiEntity> {

    List<ChuchangxinxiView> selectListView(@Param("ew") Wrapper<ChuchangxinxiEntity> wrapper);

    List<ChuchangxinxiView> selectListView(Pagination page, @Param("ew") Wrapper<ChuchangxinxiEntity> wrapper);

    ChuchangxinxiView selectView(@Param("ew") Wrapper<ChuchangxinxiEntity> wrapper);


}
