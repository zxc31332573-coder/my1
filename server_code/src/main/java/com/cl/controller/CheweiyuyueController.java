package com.cl.controller;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.cl.annotation.IgnoreAuth;
import com.cl.annotation.SysLog;
import com.cl.entity.CheweiyuyueEntity;
import com.cl.entity.view.CheweiyuyueView;
import com.cl.service.CheweiyuyueService;
import com.cl.utils.MPUtil;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * 车位预约
 * 后端接口
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:58
 */
@RestController
@RequestMapping("/cheweiyuyue")
public class CheweiyuyueController {
    @Autowired
    private CheweiyuyueService cheweiyuyueService;


    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, CheweiyuyueEntity cheweiyuyue,
                  HttpServletRequest request) {
        String tableName = request.getSession().getAttribute("tableName").toString();
        if (tableName.equals("yonghu")) {
            cheweiyuyue.setYonghuzhanghao((String) request.getSession().getAttribute("username"));
        }
        EntityWrapper<CheweiyuyueEntity> ew = new EntityWrapper<CheweiyuyueEntity>();


        PageUtils page = cheweiyuyueService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cheweiyuyue), params), params));
        return R.ok().put("data", page);
    }


    /**
     * 前端列表
     */
    @IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, CheweiyuyueEntity cheweiyuyue,
                  HttpServletRequest request) {
        EntityWrapper<CheweiyuyueEntity> ew = new EntityWrapper<CheweiyuyueEntity>();

        PageUtils page = cheweiyuyueService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cheweiyuyue), params), params));
        return R.ok().put("data", page);
    }

    /**
     * 列表
     */
    @RequestMapping("/lists")
    public R list(CheweiyuyueEntity cheweiyuyue) {
        EntityWrapper<CheweiyuyueEntity> ew = new EntityWrapper<CheweiyuyueEntity>();
        ew.allEq(MPUtil.allEQMapPre(cheweiyuyue, "cheweiyuyue"));
        return R.ok().put("data", cheweiyuyueService.selectListView(ew));
    }

    /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(CheweiyuyueEntity cheweiyuyue) {
        EntityWrapper<CheweiyuyueEntity> ew = new EntityWrapper<CheweiyuyueEntity>();
        ew.allEq(MPUtil.allEQMapPre(cheweiyuyue, "cheweiyuyue"));
        CheweiyuyueView cheweiyuyueView = cheweiyuyueService.selectView(ew);
        return R.ok("查询车位预约成功").put("data", cheweiyuyueView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        CheweiyuyueEntity cheweiyuyue = cheweiyuyueService.selectById(id);
        cheweiyuyue = cheweiyuyueService.selectView(new EntityWrapper<CheweiyuyueEntity>().eq("id", id));
        return R.ok().put("data", cheweiyuyue);
    }

    /**
     * 前端详情
     */
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id) {
        CheweiyuyueEntity cheweiyuyue = cheweiyuyueService.selectById(id);
        cheweiyuyue = cheweiyuyueService.selectView(new EntityWrapper<CheweiyuyueEntity>().eq("id", id));
        return R.ok().put("data", cheweiyuyue);
    }


    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增车位预约")
    public R save(@RequestBody CheweiyuyueEntity cheweiyuyue, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(cheweiyuyue);
        cheweiyuyueService.insert(cheweiyuyue);
        return R.ok();
    }

    /**
     * 前端保存
     */
    @SysLog("新增车位预约")
    @RequestMapping("/add")
    public R add(@RequestBody CheweiyuyueEntity cheweiyuyue, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(cheweiyuyue);
        cheweiyuyueService.insert(cheweiyuyue);
        return R.ok();
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改车位预约")
    public R update(@RequestBody CheweiyuyueEntity cheweiyuyue, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(cheweiyuyue);
        cheweiyuyueService.updateById(cheweiyuyue);//全部更新
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    @SysLog("审核车位预约")
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf) {
        List<CheweiyuyueEntity> list = new ArrayList<CheweiyuyueEntity>();
        for (Long id : ids) {
            CheweiyuyueEntity cheweiyuyue = cheweiyuyueService.selectById(id);
            cheweiyuyue.setSfsh(sfsh);
            cheweiyuyue.setShhf(shhf);
            list.add(cheweiyuyue);
        }
        cheweiyuyueService.updateBatchById(list);
        return R.ok();
    }


    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除车位预约")
    public R delete(@RequestBody Long[] ids) {
        cheweiyuyueService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }


}
