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
 * 设备信息
 * 数据库通用操作实体类（普通增删改查）
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:59
 */
@TableName("shebeixinxi")
public class ShebeixinxiEntity<T> implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 主键id
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 设备编号
     */

    private String shebeibianhao;
    /**
     * 设备名称
     */

    private String shebeimingcheng;
    /**
     * 设备图片
     */

    private String shebeitupian;
    /**
     * 设备型号
     */

    private String shebeixinghao;
    /**
     * 设备位置
     */

    private String shebeiweizhi;
    /**
     * 注意事项
     */

    private String zhuyishixiang;
    /**
     * 设备用途
     */

    private String shebeiyongtu;
    /**
     * 设备详情
     */

    private String shebeixiangqing;
    /**
     * 采购日期
     */

    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat
    private Date caigouriqi;
    /**
     * 设备状态
     */

    private String shebeizhuangtai;
    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date addtime;

    public ShebeixinxiEntity() {

    }


    public ShebeixinxiEntity(T t) {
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
     * 获取：设备编号
     */
    public String getShebeibianhao() {
        return shebeibianhao;
    }

    /**
     * 设置：设备编号
     */
    public void setShebeibianhao(String shebeibianhao) {
        this.shebeibianhao = shebeibianhao;
    }

    /**
     * 获取：设备名称
     */
    public String getShebeimingcheng() {
        return shebeimingcheng;
    }

    /**
     * 设置：设备名称
     */
    public void setShebeimingcheng(String shebeimingcheng) {
        this.shebeimingcheng = shebeimingcheng;
    }

    /**
     * 获取：设备图片
     */
    public String getShebeitupian() {
        return shebeitupian;
    }

    /**
     * 设置：设备图片
     */
    public void setShebeitupian(String shebeitupian) {
        this.shebeitupian = shebeitupian;
    }

    /**
     * 获取：设备型号
     */
    public String getShebeixinghao() {
        return shebeixinghao;
    }

    /**
     * 设置：设备型号
     */
    public void setShebeixinghao(String shebeixinghao) {
        this.shebeixinghao = shebeixinghao;
    }

    /**
     * 获取：设备位置
     */
    public String getShebeiweizhi() {
        return shebeiweizhi;
    }

    /**
     * 设置：设备位置
     */
    public void setShebeiweizhi(String shebeiweizhi) {
        this.shebeiweizhi = shebeiweizhi;
    }

    /**
     * 获取：注意事项
     */
    public String getZhuyishixiang() {
        return zhuyishixiang;
    }

    /**
     * 设置：注意事项
     */
    public void setZhuyishixiang(String zhuyishixiang) {
        this.zhuyishixiang = zhuyishixiang;
    }

    /**
     * 获取：设备用途
     */
    public String getShebeiyongtu() {
        return shebeiyongtu;
    }

    /**
     * 设置：设备用途
     */
    public void setShebeiyongtu(String shebeiyongtu) {
        this.shebeiyongtu = shebeiyongtu;
    }

    /**
     * 获取：设备详情
     */
    public String getShebeixiangqing() {
        return shebeixiangqing;
    }

    /**
     * 设置：设备详情
     */
    public void setShebeixiangqing(String shebeixiangqing) {
        this.shebeixiangqing = shebeixiangqing;
    }

    /**
     * 获取：采购日期
     */
    public Date getCaigouriqi() {
        return caigouriqi;
    }

    /**
     * 设置：采购日期
     */
    public void setCaigouriqi(Date caigouriqi) {
        this.caigouriqi = caigouriqi;
    }

    /**
     * 获取：设备状态
     */
    public String getShebeizhuangtai() {
        return shebeizhuangtai;
    }

    /**
     * 设置：设备状态
     */
    public void setShebeizhuangtai(String shebeizhuangtai) {
        this.shebeizhuangtai = shebeizhuangtai;
    }

}
