package com.cl.controller;

import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.request.AlipayTradeAppPayRequest;
import com.alipay.api.request.AlipayTradePagePayRequest;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.cl.annotation.IgnoreAuth;
import com.cl.annotation.SysLog;
import com.cl.config.AlipayConfig;
import com.cl.entity.ChuchangxinxiEntity;
import com.cl.entity.view.ChuchangxinxiView;
import com.cl.service.ChuchangxinxiService;
import com.cl.utils.BaiduUtil;
import com.cl.utils.MPUtil;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 * 出场信息
 * 后端接口
 */
@RestController
@RequestMapping("/chuchangxinxi")
public class ChuchangxinxiController {

    @Autowired
    private ChuchangxinxiService chuchangxinxiService;


    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, ChuchangxinxiEntity chuchangxinxi,
                  HttpServletRequest request) {
        String tableName = request.getSession().getAttribute("tableName").toString();
        if (tableName.equals("yonghu")) {
            chuchangxinxi.setYonghuzhanghao((String) request.getSession().getAttribute("username"));
        }
        EntityWrapper<ChuchangxinxiEntity> ew = new EntityWrapper<ChuchangxinxiEntity>();


        PageUtils page = chuchangxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chuchangxinxi), params), params));
        return R.ok().put("data", page);
    }


    /**
     * 前端列表
     */
    @IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, ChuchangxinxiEntity chuchangxinxi,
                  HttpServletRequest request) {
        EntityWrapper<ChuchangxinxiEntity> ew = new EntityWrapper<ChuchangxinxiEntity>();

        PageUtils page = chuchangxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chuchangxinxi), params), params));
        return R.ok().put("data", page);
    }

    /**
     * 列表
     */
    @RequestMapping("/lists")
    public R list(ChuchangxinxiEntity chuchangxinxi) {
        EntityWrapper<ChuchangxinxiEntity> ew = new EntityWrapper<ChuchangxinxiEntity>();
        ew.allEq(MPUtil.allEQMapPre(chuchangxinxi, "chuchangxinxi"));
        return R.ok().put("data", chuchangxinxiService.selectListView(ew));
    }

    /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ChuchangxinxiEntity chuchangxinxi) {
        EntityWrapper<ChuchangxinxiEntity> ew = new EntityWrapper<ChuchangxinxiEntity>();
        ew.allEq(MPUtil.allEQMapPre(chuchangxinxi, "chuchangxinxi"));
        ChuchangxinxiView chuchangxinxiView = chuchangxinxiService.selectView(ew);
        return R.ok("查询出场信息成功").put("data", chuchangxinxiView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        ChuchangxinxiEntity chuchangxinxi = chuchangxinxiService.selectById(id);
        chuchangxinxi = chuchangxinxiService.selectView(new EntityWrapper<ChuchangxinxiEntity>().eq("id", id));
        return R.ok().put("data", chuchangxinxi);
    }

    /**
     * 前端详情
     */
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id) {
        ChuchangxinxiEntity chuchangxinxi = chuchangxinxiService.selectById(id);
        chuchangxinxi = chuchangxinxiService.selectView(new EntityWrapper<ChuchangxinxiEntity>().eq("id", id));
        return R.ok().put("data", chuchangxinxi);
    }


    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增出场信息")
    public R save(@RequestBody ChuchangxinxiEntity chuchangxinxi, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(chuchangxinxi);
        chuchangxinxiService.insert(chuchangxinxi);
        return R.ok();
    }

    /**
     * 前端保存
     */
    @SysLog("新增出场信息")
    @RequestMapping("/add")
    public R add(@RequestBody ChuchangxinxiEntity chuchangxinxi, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(chuchangxinxi);
        chuchangxinxiService.insert(chuchangxinxi);
        return R.ok();
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改出场信息")
    public R update(@RequestBody ChuchangxinxiEntity chuchangxinxi, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(chuchangxinxi);
        chuchangxinxiService.updateById(chuchangxinxi);//全部更新
        return R.ok();
    }


    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除出场信息")
    public R delete(@RequestBody Long[] ids) {
        chuchangxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }


    @RequestMapping("/page/alipay")
    public R pagePayController(HttpServletRequest request, HttpServletResponse response, @RequestParam(required = false) Integer isFront) throws IOException {

        request.setCharacterEncoding("utf-8");
        response.setContentType("text/html;charset=utf-8");

        AlipayClient alipayClient = new DefaultAlipayClient(AlipayConfig.gatewayUrl, AlipayConfig.app_id, AlipayConfig.merchant_private_key, "json", AlipayConfig.charset, AlipayConfig.alipay_public_key, AlipayConfig.sign_type);

        AlipayTradePagePayRequest alipayRequest = new AlipayTradePagePayRequest();
        if (isFront != null && isFront == 1) {
            alipayRequest.setReturnUrl(AlipayConfig.return_url_f + "index/chuchangxinxi?centerType=1");
        } else {
            alipayRequest.setReturnUrl(AlipayConfig.return_url_b + "chuchangxinxi");
        }
        alipayRequest.setNotifyUrl(AlipayConfig.notify_url + "chuchangxinxi" + "/notify");

        String out_trade_no = new String(request.getParameter("tradeno"));
        String total_amount = new String(request.getParameter("totalamount").getBytes("ISO-8859-1"), "UTF-8");
        String subject = new String(request.getParameter("subject"));
        String body = "";

        alipayRequest.setBizContent("{\"out_trade_no\":\"" + out_trade_no + "\","
                + "\"total_amount\":\"" + total_amount + "\","
                + "\"subject\":\"" + subject + "\","
                + "\"body\":\"" + body + "\","
                + "\"product_code\":\"FAST_INSTANT_TRADE_PAY\"}");

        String form = "";
        try {
            form = alipayClient.pageExecute(alipayRequest).getBody(); //调用SDK生成表单
        } catch (AlipayApiException e) {
            e.printStackTrace();
        }
        return R.ok().put("data", form);
    }

    @RequestMapping("/app/alipay")
    public R appPayController(HttpServletRequest request, HttpServletResponse response, @RequestParam(required = false) Integer isFront) throws IOException {

        request.setCharacterEncoding("utf-8");
        response.setContentType("text/html;charset=utf-8");

        AlipayClient alipayClient = new DefaultAlipayClient(AlipayConfig.gatewayUrl, AlipayConfig.app_id, AlipayConfig.merchant_private_key, "json", AlipayConfig.charset, AlipayConfig.alipay_public_key, AlipayConfig.sign_type);

        AlipayTradeAppPayRequest alipayRequest = new AlipayTradeAppPayRequest();
        if (isFront != null && isFront == 1) {
            alipayRequest.setReturnUrl(AlipayConfig.return_url_f + "index/chuchangxinxi?centerType=1");
        } else {
            alipayRequest.setReturnUrl(AlipayConfig.return_url_b + "chuchangxinxi");
        }
        alipayRequest.setNotifyUrl(AlipayConfig.notify_url + "chuchangxinxi" + "/notify");

        String out_trade_no = new String(request.getParameter("tradeno"));
        String total_amount = new String(request.getParameter("totalamount").getBytes("ISO-8859-1"), "UTF-8");
        String subject = new String(request.getParameter("subject"));
        String body = "";

        alipayRequest.setBizContent("{\"out_trade_no\":\"" + out_trade_no + "\","
                + "\"total_amount\":\"" + total_amount + "\","
                + "\"subject\":\"" + subject + "\","
                + "\"body\":\"" + body + "\","
                + "\"product_code\":\"QUICK_MSECURITY_PAY\"}");

        String form = "";
        try {
            form = alipayClient.sdkExecute(alipayRequest).getBody(); //调用SDK生成表单
        } catch (AlipayApiException e) {
            e.printStackTrace();
        }
        return R.ok().put("data", form);
    }

    @RequestMapping("/wx/alipay")
    public String appPayController1(HttpServletRequest request, HttpServletResponse response) throws IOException {

        request.setCharacterEncoding("utf-8");
        response.setContentType("text/html;charset=utf-8");

        AlipayClient alipayClient = new DefaultAlipayClient(AlipayConfig.gatewayUrl, AlipayConfig.app_id, AlipayConfig.merchant_private_key, "json", AlipayConfig.charset, AlipayConfig.alipay_public_key, AlipayConfig.sign_type);

        com.alipay.api.request.AlipayTradePayRequest alipayRequest = new com.alipay.api.request.AlipayTradePayRequest();
        alipayRequest.setReturnUrl(AlipayConfig.return_url_f + "menpiaogoumai");
        alipayRequest.setNotifyUrl(AlipayConfig.return_url_b + "menpiaogoumai" + "/notify");

        String out_trade_no = new String(request.getParameter("tradeno"));
        String total_amount = new String(request.getParameter("totalamount").getBytes("ISO-8859-1"), "UTF-8");
        String subject = new String(request.getParameter("subject"));
        String body = "";

        alipayRequest.setBizContent("{\"out_trade_no\":\"" + out_trade_no + "\","
                + "\"total_amount\":\"" + total_amount + "\","
                + "\"subject\":\"" + subject + "\","
                + "\"body\":\"" + body + "\","
                + "\"product_code\":\"QUICK_MSECURITY_PAY\"}");

        try {
            com.alipay.api.response.AlipayTradePayResponse response1 = alipayClient.execute(alipayRequest);
            if (response1.isSuccess()) {
                return response1.getBody(); // 返回支付订单ID
            } else {
                // 处理错误情况
                return com.alibaba.fastjson.JSONObject.toJSONString(response1);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "异常：" + e.getMessage();
        }
    }


    @IgnoreAuth
    @RequestMapping("notify")
    public R nofity(HttpServletRequest request, HttpServletResponse response) throws IOException {
        /* *
         * 功能：支付宝服务器异步通知页面
         *************************页面功能说明*************************
         * 创建该页面文件时，请留心该页面文件中无任何HTML代码及空格。
         * 该页面不能在本机电脑测试，请到服务器上做测试。请确保外部可以访问该页面。
         * 如果没有收到该页面返回的 success
         * 建议该页面只做支付成功的业务逻辑处理，退款的处理请以调用退款查询接口的结果为准。
         */

        //获取支付宝POST过来反馈信息
        Map<String, String> params = new HashMap<String, String>();
        Map<String, String[]> requestParams = request.getParameterMap();
        for (Iterator<String> iter = requestParams.keySet().iterator(); iter.hasNext(); ) {
            String name = (String) iter.next();
            String[] values = (String[]) requestParams.get(name);
            String valueStr = "";
            for (int i = 0; i < values.length; i++) {
                valueStr = (i == values.length - 1) ? valueStr + values[i]
                        : valueStr + values[i] + ",";
            }
            //乱码解决，这段代码在出现乱码时使用
            valueStr = new String(valueStr.getBytes("ISO-8859-1"), "utf-8");
            params.put(name, valueStr);
        }

        //商户订单号
        String out_trade_no = new String(request.getParameter("out_trade_no").getBytes("ISO-8859-1"), "UTF-8");

        //支付宝交易号
        String trade_no = new String(request.getParameter("trade_no").getBytes("ISO-8859-1"), "UTF-8");

        //交易状态
        String trade_status = new String(request.getParameter("trade_status").getBytes("ISO-8859-1"), "UTF-8");

        if (trade_status.equals("TRADE_FINISHED")) {
            //判断该笔订单是否在商户网站中已经做过处理
            //如果没有做过处理，根据订单号（out_trade_no）在商户网站的订单系统中查到该笔订单的详细，并执行商户的业务程序
            //如果有做过处理，不执行商户的业务程序

            //注意：
            //退款日期超过可退款期限后（如三个月可退款），支付宝系统发送该交易状态通知
        } else if (trade_status.equals("TRADE_SUCCESS")) {
            //判断该笔订单是否在商户网站中已经做过处理
            //如果没有做过处理，根据订单号（out_trade_no）在商户网站的订单系统中查到该笔订单的详细，并执行商户的业务程序
            //如果有做过处理，不执行商户的业务程序

            //注意：
            //付款完成后，支付宝系统发送该交易状态通知
            ChuchangxinxiEntity chuchangxinxi = chuchangxinxiService.selectOne(new EntityWrapper<ChuchangxinxiEntity>().eq("dingdanbianhao", out_trade_no));
            if (chuchangxinxi != null) {
                chuchangxinxi.setIspay("已支付");
                chuchangxinxiService.updateById(chuchangxinxi);
            }
        }

        //——请在这里编写您的程序（以上代码仅作参考）——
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
