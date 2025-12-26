package com.cl.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import com.baomidou.mybatisplus.enums.IdType;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.Date;


/**
 * 取消记录
 * 数据库通用操作实体类（普通增删改查）
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:59
 */
@TableName("quxiaojilu")
public class QuxiaojiluEntity<T> implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 主键id
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 车位编号
     */

    private String cheweibianhao;
    /**
     * 车位位置
     */

    private String cheweiweizhi;
    /**
     * 预约时间
     */

    private String yuyueshijian;
    /**
     * 价格
     */

    private String jiage;
    /**
     * 取消时间
     */

    private String quxiaoshijian;
    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date addtime;

    public QuxiaojiluEntity() {

    }


    public QuxiaojiluEntity(T t) {
        try {
            BeanUtils.copyProperties(this, t);
        } catch (IllegalAccessException | InvocationTargetException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    public Date getAddtime() {
        return addtime;
    }

    public void setAddtime(Date addtime) {
        this.addtime = addtime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    /**
     * 获取：车位编号
     */
    public String getCheweibianhao() {
        return cheweibianhao;
    }

    /**
     * 设置：车位编号
     */
    public void setCheweibianhao(String cheweibianhao) {
        this.cheweibianhao = cheweibianhao;
    }

    /**
     * 获取：车位位置
     */
    public String getCheweiweizhi() {
        return cheweiweizhi;
    }

    /**
     * 设置：车位位置
     */
    public void setCheweiweizhi(String cheweiweizhi) {
        this.cheweiweizhi = cheweiweizhi;
    }

    /**
     * 获取：预约时间
     */
    public String getYuyueshijian() {
        return yuyueshijian;
    }

    /**
     * 设置：预约时间
     */
    public void setYuyueshijian(String yuyueshijian) {
        this.yuyueshijian = yuyueshijian;
    }

    /**
     * 获取：价格
     */
    public String getJiage() {
        return jiage;
    }

    /**
     * 设置：价格
     */
    public void setJiage(String jiage) {
        this.jiage = jiage;
    }

    /**
     * 获取：取消时间
     */
    public String getQuxiaoshijian() {
        return quxiaoshijian;
    }

    /**
     * 设置：取消时间
     */
    public void setQuxiaoshijian(String quxiaoshijian) {
        this.quxiaoshijian = quxiaoshijian;
    }

}
