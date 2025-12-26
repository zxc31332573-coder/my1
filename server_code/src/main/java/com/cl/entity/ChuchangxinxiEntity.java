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
 * 出场信息
 * 数据库通用操作实体类（普通增删改查）
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:59
 */
@TableName("chuchangxinxi")
public class ChuchangxinxiEntity<T> implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 主键id
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 订单编号
     */

    private String dingdanbianhao;
    /**
     * 车牌号
     */

    private String chepaihao;
    /**
     * 车牌图片
     */

    private String chepaitupian;
    /**
     * 出场时间
     */

    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date chuchangshijian;
    /**
     * 用户账号
     */

    private String yonghuzhanghao;
    /**
     * 价格
     */

    private Double jiage;
    /**
     * 停车时长
     */

    private Integer tingcheshizhang;
    /**
     * 停车费用
     */

    private Double tingchefeiyong;
    /**
     * 进场时间
     */

    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date jinchangshijian;
    /**
     * 是否支付
     */

    private String ispay;
    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date addtime;

    public ChuchangxinxiEntity() {

    }


    public ChuchangxinxiEntity(T t) {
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
     * 获取：订单编号
     */
    public String getDingdanbianhao() {
        return dingdanbianhao;
    }

    /**
     * 设置：订单编号
     */
    public void setDingdanbianhao(String dingdanbianhao) {
        this.dingdanbianhao = dingdanbianhao;
    }

    /**
     * 获取：车牌号
     */
    public String getChepaihao() {
        return chepaihao;
    }

    /**
     * 设置：车牌号
     */
    public void setChepaihao(String chepaihao) {
        this.chepaihao = chepaihao;
    }

    /**
     * 获取：车牌图片
     */
    public String getChepaitupian() {
        return chepaitupian;
    }

    /**
     * 设置：车牌图片
     */
    public void setChepaitupian(String chepaitupian) {
        this.chepaitupian = chepaitupian;
    }

    /**
     * 获取：出场时间
     */
    public Date getChuchangshijian() {
        return chuchangshijian;
    }

    /**
     * 设置：出场时间
     */
    public void setChuchangshijian(Date chuchangshijian) {
        this.chuchangshijian = chuchangshijian;
    }

    /**
     * 获取：用户账号
     */
    public String getYonghuzhanghao() {
        return yonghuzhanghao;
    }

    /**
     * 设置：用户账号
     */
    public void setYonghuzhanghao(String yonghuzhanghao) {
        this.yonghuzhanghao = yonghuzhanghao;
    }

    /**
     * 获取：价格
     */
    public Double getJiage() {
        return jiage;
    }

    /**
     * 设置：价格
     */
    public void setJiage(Double jiage) {
        this.jiage = jiage;
    }

    /**
     * 获取：停车时长
     */
    public Integer getTingcheshizhang() {
        return tingcheshizhang;
    }

    /**
     * 设置：停车时长
     */
    public void setTingcheshizhang(Integer tingcheshizhang) {
        this.tingcheshizhang = tingcheshizhang;
    }

    /**
     * 获取：停车费用
     */
    public Double getTingchefeiyong() {
        return tingchefeiyong;
    }

    /**
     * 设置：停车费用
     */
    public void setTingchefeiyong(Double tingchefeiyong) {
        this.tingchefeiyong = tingchefeiyong;
    }

    /**
     * 获取：进场时间
     */
    public Date getJinchangshijian() {
        return jinchangshijian;
    }

    /**
     * 设置：进场时间
     */
    public void setJinchangshijian(Date jinchangshijian) {
        this.jinchangshijian = jinchangshijian;
    }

    /**
     * 获取：是否支付
     */
    public String getIspay() {
        return ispay;
    }

    /**
     * 设置：是否支付
     */
    public void setIspay(String ispay) {
        this.ispay = ispay;
    }

}
