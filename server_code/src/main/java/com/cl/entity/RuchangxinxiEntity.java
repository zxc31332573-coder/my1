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
 * 入场信息
 * 数据库通用操作实体类（普通增删改查）
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:58
 */
@TableName("ruchangxinxi")
public class RuchangxinxiEntity<T> implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 主键id
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 入场编号
     */

    private String ruchangbianhao;
    /**
     * 价格
     */

    private String jiage;
    /**
     * 进场时间
     */

    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date jinchangshijian;
    /**
     * 用户账号
     */

    private String yonghuzhanghao;
    /**
     * 车牌号
     */

    private String chepaihao;
    /**
     * 车牌图片
     */

    private String chepaitupian;
    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date addtime;

    public RuchangxinxiEntity() {

    }


    public RuchangxinxiEntity(T t) {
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
     * 获取：入场编号
     */
    public String getRuchangbianhao() {
        return ruchangbianhao;
    }

    /**
     * 设置：入场编号
     */
    public void setRuchangbianhao(String ruchangbianhao) {
        this.ruchangbianhao = ruchangbianhao;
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

}
