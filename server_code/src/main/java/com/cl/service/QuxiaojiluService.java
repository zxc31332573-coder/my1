package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.entity.QuxiaojiluEntity;
import com.cl.entity.view.QuxiaojiluView;
import com.cl.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 取消记录
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:59
 */
public interface QuxiaojiluService extends IService<QuxiaojiluEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<QuxiaojiluView> selectListView(Wrapper<QuxiaojiluEntity> wrapper);

    QuxiaojiluView selectView(@Param("ew") Wrapper<QuxiaojiluEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<QuxiaojiluEntity> wrapper);


}

