package com.cl.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.cl.entity.CheweiyuyueEntity;
import com.cl.entity.view.CheweiyuyueView;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 车位预约
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:58
 */
public interface CheweiyuyueDao extends BaseMapper<CheweiyuyueEntity> {

    List<CheweiyuyueView> selectListView(@Param("ew") Wrapper<CheweiyuyueEntity> wrapper);

    List<CheweiyuyueView> selectListView(Pagination page, @Param("ew") Wrapper<CheweiyuyueEntity> wrapper);

    CheweiyuyueView selectView(@Param("ew") Wrapper<CheweiyuyueEntity> wrapper);


}
