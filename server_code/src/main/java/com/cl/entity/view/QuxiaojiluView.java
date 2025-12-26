package com.cl.entity.view;

import com.baomidou.mybatisplus.annotations.TableName;
import com.cl.entity.QuxiaojiluEntity;
import org.apache.commons.beanutils.BeanUtils;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;


/**
 * 取消记录
 * 后端返回视图实体辅助类
 * （通常后端关联的表或者自定义的字段需要返回使用）
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:59
 */
@TableName("quxiaojilu")
public class QuxiaojiluView extends QuxiaojiluEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    public QuxiaojiluView() {
    }

    public QuxiaojiluView(QuxiaojiluEntity quxiaojiluEntity) {
        try {
            BeanUtils.copyProperties(this, quxiaojiluEntity);
        } catch (IllegalAccessException | InvocationTargetException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }


}
