package com.cl.entity.view;

import com.baomidou.mybatisplus.annotations.TableName;
import com.cl.entity.CheweixinxiEntity;
import org.apache.commons.beanutils.BeanUtils;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;


/**
 * 车位信息
 * 后端返回视图实体辅助类
 * （通常后端关联的表或者自定义的字段需要返回使用）
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:58
 */
@TableName("cheweixinxi")
public class CheweixinxiView extends CheweixinxiEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    public CheweixinxiView() {
    }

    public CheweixinxiView(CheweixinxiEntity cheweixinxiEntity) {
        try {
            BeanUtils.copyProperties(this, cheweixinxiEntity);
        } catch (IllegalAccessException | InvocationTargetException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }


}
