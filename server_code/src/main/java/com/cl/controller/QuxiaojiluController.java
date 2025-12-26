package com.cl.controller;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.cl.annotation.IgnoreAuth;
import com.cl.annotation.SysLog;
import com.cl.entity.QuxiaojiluEntity;
import com.cl.entity.view.QuxiaojiluView;
import com.cl.service.QuxiaojiluService;
import com.cl.utils.MPUtil;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.Arrays;
import java.util.Map;

/**
 * 取消记录
 * 后端接口
 */
@RestController
@RequestMapping("/quxiaojilu")
public class QuxiaojiluController {
    @Autowired
    private QuxiaojiluService quxiaojiluService;


    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, QuxiaojiluEntity quxiaojilu,
                  HttpServletRequest request) {
        EntityWrapper<QuxiaojiluEntity> ew = new EntityWrapper<QuxiaojiluEntity>();


        PageUtils page = quxiaojiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, quxiaojilu), params), params));
        return R.ok().put("data", page);
    }


    /**
     * 前端列表
     */
    @IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, QuxiaojiluEntity quxiaojilu,
                  HttpServletRequest request) {
        EntityWrapper<QuxiaojiluEntity> ew = new EntityWrapper<QuxiaojiluEntity>();

        PageUtils page = quxiaojiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, quxiaojilu), params), params));
        return R.ok().put("data", page);
    }

    /**
     * 列表
     */
    @RequestMapping("/lists")
    public R list(QuxiaojiluEntity quxiaojilu) {
        EntityWrapper<QuxiaojiluEntity> ew = new EntityWrapper<QuxiaojiluEntity>();
        ew.allEq(MPUtil.allEQMapPre(quxiaojilu, "quxiaojilu"));
        return R.ok().put("data", quxiaojiluService.selectListView(ew));
    }

    /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(QuxiaojiluEntity quxiaojilu) {
        EntityWrapper<QuxiaojiluEntity> ew = new EntityWrapper<QuxiaojiluEntity>();
        ew.allEq(MPUtil.allEQMapPre(quxiaojilu, "quxiaojilu"));
        QuxiaojiluView quxiaojiluView = quxiaojiluService.selectView(ew);
        return R.ok("查询取消记录成功").put("data", quxiaojiluView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        QuxiaojiluEntity quxiaojilu = quxiaojiluService.selectById(id);
        quxiaojilu = quxiaojiluService.selectView(new EntityWrapper<QuxiaojiluEntity>().eq("id", id));
        return R.ok().put("data", quxiaojilu);
    }

    /**
     * 前端详情
     */
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id) {
        QuxiaojiluEntity quxiaojilu = quxiaojiluService.selectById(id);
        quxiaojilu = quxiaojiluService.selectView(new EntityWrapper<QuxiaojiluEntity>().eq("id", id));
        return R.ok().put("data", quxiaojilu);
    }


    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增取消记录")
    public R save(@RequestBody QuxiaojiluEntity quxiaojilu, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(quxiaojilu);
        quxiaojiluService.insert(quxiaojilu);
        return R.ok();
    }

    /**
     * 前端保存
     */
    @SysLog("新增取消记录")
    @RequestMapping("/add")
    public R add(@RequestBody QuxiaojiluEntity quxiaojilu, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(quxiaojilu);
        quxiaojiluService.insert(quxiaojilu);
        return R.ok();
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改取消记录")
    public R update(@RequestBody QuxiaojiluEntity quxiaojilu, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(quxiaojilu);
        quxiaojiluService.updateById(quxiaojilu);//全部更新
        return R.ok();
    }


    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除取消记录")
    public R delete(@RequestBody Long[] ids) {
        quxiaojiluService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }


}
