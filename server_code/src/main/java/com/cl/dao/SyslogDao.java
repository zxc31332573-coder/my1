package com.cl.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.cl.entity.SyslogEntity;
import com.cl.entity.view.SyslogView;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 操作日志
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:59
 */
public interface SyslogDao extends BaseMapper<SyslogEntity> {

    List<SyslogView> selectListView(@Param("ew") Wrapper<SyslogEntity> wrapper);

    List<SyslogView> selectListView(Pagination page, @Param("ew") Wrapper<SyslogEntity> wrapper);

    SyslogView selectView(@Param("ew") Wrapper<SyslogEntity> wrapper);


}
