package com.cl.entity.view;

import com.baomidou.mybatisplus.annotations.TableName;
import com.cl.entity.SystemintroEntity;
import org.apache.commons.beanutils.BeanUtils;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;


/**
 * 网站介绍
 * 后端返回视图实体辅助类
 * （通常后端关联的表或者自定义的字段需要返回使用）
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:58
 */
@TableName("systemintro")
public class SystemintroView extends SystemintroEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    public SystemintroView() {
    }

    public SystemintroView(SystemintroEntity systemintroEntity) {
        try {
            BeanUtils.copyProperties(this, systemintroEntity);
        } catch (IllegalAccessException | InvocationTargetException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }


}
