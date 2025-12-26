package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.entity.CheweiyuyueEntity;
import com.cl.entity.view.CheweiyuyueView;
import com.cl.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 车位预约
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:58
 */
public interface CheweiyuyueService extends IService<CheweiyuyueEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<CheweiyuyueView> selectListView(Wrapper<CheweiyuyueEntity> wrapper);

    CheweiyuyueView selectView(@Param("ew") Wrapper<CheweiyuyueEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<CheweiyuyueEntity> wrapper);


}

