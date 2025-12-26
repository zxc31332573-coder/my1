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
 * 车位预约
 * 数据库通用操作实体类（普通增删改查）
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:58
 */
@TableName("cheweiyuyue")
public class CheweiyuyueEntity<T> implements Serializable {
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
     * 预约时间段
     */

    private String yuyueshijianduan;
    /**
     * 预约时间
     */

    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date yuyueshijian;
    /**
     * 价格
     */

    private String jiage;
    /**
     * 用户账号
     */

    private String yonghuzhanghao;
    /**
     * 用户姓名
     */

    private String yonghuxingming;
    /**
     * 车牌号
     */

    private String chepaihao;
    /**
     * 车位图片
     */

    private String cheweitupian;
    /**
     * 是否审核
     */

    private String sfsh;
    /**
     * 回复内容
     */

    private String shhf;
    /**
     * 状态
     */

    private String zhuangtai;
    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date addtime;

    public CheweiyuyueEntity() {

    }


    public CheweiyuyueEntity(T t) {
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
     * 获取：预约时间段
     */
    public String getYuyueshijianduan() {
        return yuyueshijianduan;
    }

    /**
     * 设置：预约时间段
     */
    public void setYuyueshijianduan(String yuyueshijianduan) {
        this.yuyueshijianduan = yuyueshijianduan;
    }

    /**
     * 获取：预约时间
     */
    public Date getYuyueshijian() {
        return yuyueshijian;
    }

    /**
     * 设置：预约时间
     */
    public void setYuyueshijian(Date yuyueshijian) {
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
     * 获取：用户姓名
     */
    public String getYonghuxingming() {
        return yonghuxingming;
    }

    /**
     * 设置：用户姓名
     */
    public void setYonghuxingming(String yonghuxingming) {
        this.yonghuxingming = yonghuxingming;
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
     * 获取：是否审核
     */
    public String getSfsh() {
        return sfsh;
    }

    /**
     * 设置：是否审核
     */
    public void setSfsh(String sfsh) {
        this.sfsh = sfsh;
    }

    /**
     * 获取：回复内容
     */
    public String getShhf() {
        return shhf;
    }

    /**
     * 设置：回复内容
     */
    public void setShhf(String shhf) {
        this.shhf = shhf;
    }

    /**
     * 获取：状态
     */
    public String getZhuangtai() {
        return zhuangtai;
    }

    /**
     * 设置：状态
     */
    public void setZhuangtai(String zhuangtai) {
        this.zhuangtai = zhuangtai;
    }

}
