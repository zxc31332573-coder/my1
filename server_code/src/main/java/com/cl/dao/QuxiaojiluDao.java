package com.cl.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.cl.entity.QuxiaojiluEntity;
import com.cl.entity.view.QuxiaojiluView;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 取消记录
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:59
 */
public interface QuxiaojiluDao extends BaseMapper<QuxiaojiluEntity> {

    List<QuxiaojiluView> selectListView(@Param("ew") Wrapper<QuxiaojiluEntity> wrapper);

    List<QuxiaojiluView> selectListView(Pagination page, @Param("ew") Wrapper<QuxiaojiluEntity> wrapper);

    QuxiaojiluView selectView(@Param("ew") Wrapper<QuxiaojiluEntity> wrapper);


}
