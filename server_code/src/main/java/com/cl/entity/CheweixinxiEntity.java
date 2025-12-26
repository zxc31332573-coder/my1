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
 * 车位信息
 * 数据库通用操作实体类（普通增删改查）
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:58
 */
@TableName("cheweixinxi")
public class CheweixinxiEntity<T> implements Serializable {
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
     * 车位图片
     */

    private String cheweitupian;
    /**
     * 车位位置
     */

    private String cheweiweizhi;
    /**
     * 价格（元/小时）
     */

    private Double jiage;
    /**
     * 车位状态
     */

    private String cheweizhuangtai;
    /**
     * 收藏数
     */

    private Integer storeupNumber;
    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date addtime;

    public CheweixinxiEntity() {

    }


    public CheweixinxiEntity(T t) {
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
     * 获取：车位图片
     */
    public String getCheweitupian() {
        return cheweitupian;
    }

    /**
     * 设置：车位图片
     */
    public void setCheweitupian(String cheweitupian) {
        this.cheweitupian = cheweitupian;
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
     * 获取：价格（元/小时）
     */
    public Double getJiage() {
        return jiage;
    }

    /**
     * 设置：价格（元/小时）
     */
    public void setJiage(Double jiage) {
        this.jiage = jiage;
    }

    /**
     * 获取：车位状态
     */
    public String getCheweizhuangtai() {
        return cheweizhuangtai;
    }

    /**
     * 设置：车位状态
     */
    public void setCheweizhuangtai(String cheweizhuangtai) {
        this.cheweizhuangtai = cheweizhuangtai;
    }

    /**
     * 获取：收藏数
     */
    public Integer getStoreupNumber() {
        return storeupNumber;
    }

    /**
     * 设置：收藏数
     */
    public void setStoreupNumber(Integer storeupNumber) {
        this.storeupNumber = storeupNumber;
    }

}
