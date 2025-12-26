package com.cl.controller;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.cl.annotation.IgnoreAuth;
import com.cl.annotation.SysLog;
import com.cl.entity.RuchangxinxiEntity;
import com.cl.entity.view.RuchangxinxiView;
import com.cl.service.RuchangxinxiService;
import com.cl.utils.BaiduUtil;
import com.cl.utils.MPUtil;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Map;

/**
 * 入场信息
 * 后端接口
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:58
 */
@RestController
@RequestMapping("/ruchangxinxi")
public class RuchangxinxiController {
    @Autowired
    private RuchangxinxiService ruchangxinxiService;


    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, RuchangxinxiEntity ruchangxinxi,
                  HttpServletRequest request) {
        String tableName = request.getSession().getAttribute("tableName").toString();
        if (tableName.equals("yonghu")) {
            ruchangxinxi.setYonghuzhanghao((String) request.getSession().getAttribute("username"));
        }
        EntityWrapper<RuchangxinxiEntity> ew = new EntityWrapper<RuchangxinxiEntity>();


        PageUtils page = ruchangxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, ruchangxinxi), params), params));
        return R.ok().put("data", page);
    }


    /**
     * 前端列表
     */
    @IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, RuchangxinxiEntity ruchangxinxi,
                  HttpServletRequest request) {
        EntityWrapper<RuchangxinxiEntity> ew = new EntityWrapper<RuchangxinxiEntity>();

        PageUtils page = ruchangxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, ruchangxinxi), params), params));
        return R.ok().put("data", page);
    }

    /**
     * 列表
     */
    @RequestMapping("/lists")
    public R list(RuchangxinxiEntity ruchangxinxi) {
        EntityWrapper<RuchangxinxiEntity> ew = new EntityWrapper<RuchangxinxiEntity>();
        ew.allEq(MPUtil.allEQMapPre(ruchangxinxi, "ruchangxinxi"));
        return R.ok().put("data", ruchangxinxiService.selectListView(ew));
    }

    /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(RuchangxinxiEntity ruchangxinxi) {
        EntityWrapper<RuchangxinxiEntity> ew = new EntityWrapper<RuchangxinxiEntity>();
        ew.allEq(MPUtil.allEQMapPre(ruchangxinxi, "ruchangxinxi"));
        RuchangxinxiView ruchangxinxiView = ruchangxinxiService.selectView(ew);
        return R.ok("查询入场信息成功").put("data", ruchangxinxiView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        RuchangxinxiEntity ruchangxinxi = ruchangxinxiService.selectById(id);
        ruchangxinxi = ruchangxinxiService.selectView(new EntityWrapper<RuchangxinxiEntity>().eq("id", id));
        return R.ok().put("data", ruchangxinxi);
    }

    /**
     * 前端详情
     */
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id) {
        RuchangxinxiEntity ruchangxinxi = ruchangxinxiService.selectById(id);
        ruchangxinxi = ruchangxinxiService.selectView(new EntityWrapper<RuchangxinxiEntity>().eq("id", id));
        return R.ok().put("data", ruchangxinxi);
    }


    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增入场信息")
    public R save(@RequestBody RuchangxinxiEntity ruchangxinxi, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(ruchangxinxi);
        ruchangxinxiService.insert(ruchangxinxi);
        return R.ok();
    }

    /**
     * 前端保存
     */
    @SysLog("新增入场信息")
    @RequestMapping("/add")
    public R add(@RequestBody RuchangxinxiEntity ruchangxinxi, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(ruchangxinxi);
        ruchangxinxiService.insert(ruchangxinxi);
        return R.ok();
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改入场信息")
    public R update(@RequestBody RuchangxinxiEntity ruchangxinxi, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(ruchangxinxi);
        ruchangxinxiService.updateById(ruchangxinxi);//全部更新
        return R.ok();
    }


    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除入场信息")
    public R delete(@RequestBody Long[] ids) {
        ruchangxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }


    /**
     * 文字识别
     */
    @RequestMapping("/baidu/ocr")
    @IgnoreAuth
    public R baiduOcr(@RequestParam("fileName") String fileName, HttpServletRequest request) {
        String ss = "";
        try {
            File path = new File(ResourceUtils.getURL("classpath:static").getPath());
            if (!path.exists()) {
                path = new File("");
            }
            File upload = new File(path.getAbsolutePath(), "/file/");
            if (!upload.exists()) {
                upload.mkdirs();
            }
            File file = new File(upload.getAbsolutePath() + "/" + fileName);
            if (file.exists()) {
                ss = BaiduUtil.generalString(file.getAbsolutePath(), false);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return R.ok().put("data", ss);
    }


}
