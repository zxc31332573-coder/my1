package com.cl.entity.view;

import com.baomidou.mybatisplus.annotations.TableName;
import com.cl.entity.RuchangxinxiEntity;
import org.apache.commons.beanutils.BeanUtils;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;


/**
 * 入场信息
 * 后端返回视图实体辅助类
 * （通常后端关联的表或者自定义的字段需要返回使用）
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:58
 */
@TableName("ruchangxinxi")
public class RuchangxinxiView extends RuchangxinxiEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    public RuchangxinxiView() {
    }

    public RuchangxinxiView(RuchangxinxiEntity ruchangxinxiEntity) {
        try {
            BeanUtils.copyProperties(this, ruchangxinxiEntity);
        } catch (IllegalAccessException | InvocationTargetException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }


}
