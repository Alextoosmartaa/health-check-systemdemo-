package com.beyouself.health.controller;

import com.alibaba.fastjson.JSONObject;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.internal.util.AlipaySignature;
import com.alipay.api.request.AlipayTradePagePayRequest;
import com.beyouself.health.config.AlipayConfig;
import com.beyouself.health.util.Result;
import com.beyouself.health.VO.AlipayVO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;


@RestController
@RequestMapping("alipay")
public class AlipayController {
    //阿里网关地址
    private static final String GATEWAY_URL = "https://openapi-sandbox.dl.alipaydev.com/gateway.do";
    //数据格式
    private static final String FORMAT = "JSON";
    //编码格式
    private static final String CHARSET = "UTF-8";
    //签名方式
    private static final String SIGN_TYPE = "RSA2";
    @Autowired
    private AlipayConfig alipayConfig;


    /**
     * @Description: 调用支付宝接口
     * @Param: [aliPay, response]
     * @return: void
     */
    @PostMapping("pay")
    public Result pay(@RequestBody AlipayVO aliPay) {
        System.out.println(aliPay);
        System.out.println("alipayConfig:" + alipayConfig);

        //1.创建client，通过阿里SDK提供的client，负责调用支付宝的API
        AlipayClient alipayClient = new DefaultAlipayClient(
                GATEWAY_URL,                                        // 阿里网关地址
                alipayConfig.getAppId(),                            // 应用APPID
                alipayConfig.getAppPrivateKey(),                    // 应用私钥
                FORMAT,                                             // 数据格式
                CHARSET,                                            // 编码格式
                alipayConfig.getAlipayPublicKey(),                  // 阿里公钥
                SIGN_TYPE                                           // 签名方式
        );

        //2.创建request，并设置request参数
        AlipayTradePagePayRequest request = new AlipayTradePagePayRequest();

        //用户支付成功后，发送成功的通知消息消息地址（一般返回给后端）
        request.setNotifyUrl(alipayConfig.getNotifyUrl());

        //用户支付成功后，重定向的地址
       // request.setReturnUrl(aliPay.getReturnUrl());

        //创建订单号
        String traceNo = UUID.randomUUID().toString().replace("-", "");


        JSONObject bizContent = new JSONObject();                   // 创建JSON对象  转换成JSON格式的字符串
        bizContent.put("out_trade_no", traceNo);                    // 订单号
        bizContent.put("total_amount", aliPay.getTotalAmount());    // 订单总金额
        bizContent.put("subject", aliPay.getSubject());             // 商品名称
        bizContent.put("product_code", "FAST_INSTANT_TRADE_PAY");   // 固定配置
        request.setBizContent(bizContent.toString());


        try {
            //执行请求，拿到响应的结果，返回给浏览器
            //会收到支付宝的响应，响应的是一个页面，只要浏览器显示这个页面，就会自动来到支付宝的收银台页面
            String form = alipayClient.pageExecute(request).getBody();     //调用SDK生成表单

            return Result.success(form);
        } catch (AlipayApiException e) {
            e.printStackTrace();
        }

        return Result.error("失败");


    }


    /**
     * @Description: 支付宝异步回调【必须是POST】
     * @Param: [request]
     * @return: java.lang.String
     */
    @PostMapping("notify")
    public String payNotify(HttpServletRequest request) throws AlipayApiException {
        System.out.println("异步回调了。" + request);

        // 检查请求中的 'trade_status' 参数是否等于 "TRADE_SUCCESS"。
        // 这是确保支付成功的关键检查。
        if (request.getParameter("trade_status").equals("TRADE_SUCCESS")) {
            System.out.println("-------------支付宝异步回调----");

            // 创建一个新的 HashMap，用于存储请求参数。
            Map<String, String> params = new HashMap<>();
            // 获取所有请求参数，返回一个 String 到 String 数组的 Map。
            Map<String, String[]> requestParams = request.getParameterMap();

            System.out.println("-----params-----------");
            // 遍历所有收到的请求参数。
            for (String name : requestParams.keySet()) {
                // 将每个参数名及其值放入 'params' HashMap 中。
                params.put(name, request.getParameter(name));
                // 打印参数名及其对应的值。
                System.out.println(name + "     " + request.getParameter(name));
            }

            // 从参数中提取商户订单号。
            String outTradeNo = params.get("out_trade_no");
            //支付时间 从参数中提取支付时间。
            String gmtPayment = params.get("gmt_payment");
            // 从参数中提取支付宝交易号。
            String alipayTradeNo = params.get("trade_no");

            //拿到签名 // 获取支付宝发送过来的签名，用于验证。
            String sign = params.get("sign");
            // 获取被支付宝签名的内容字符串，不包括 'sign' 参数本身。
            String content = AlipaySignature.getSignCheckContentV1(params);
            // 使用支付宝的 RSA256 算法执行签名验证。
            boolean checkSignature = AlipaySignature.rsa256CheckContent(
                    content, // 被签名的内容。
                    sign, // 支付宝提供的签名。
                    // 您的支付宝公钥（用于验证支付宝的签名）。
                    alipayConfig.getAlipayPublicKey(),
                    "UTF-8"); // 用于签名的字符编码。

            //支付宝验签
            if (checkSignature) { // 检查签名验证是否成功。
                //验签通过
                System.out.println("交易名称: " + params.get("subject")); // 打印交易主题（商品名称）。
                System.out.println("交易状态: " + params.get("trade_status")); // 打印交易状态（此处应为 TRADE_SUCCESS）。
                System.out.println("支付宝交易凭证号: " + params.get("trade_no")); // 打印支付宝交易号。
                System.out.println("商户订单号: " + params.get("out_trade_no")); // 打印您的商户订单号。
                System.out.println("交易金额: " + params.get("total_amount")); // 打印交易总金额。
                System.out.println("买家在支付宝唯一id: " + params.get("buyer_id")); // 打印买家在支付宝的唯一 ID。
                System.out.println("买家付款时间: " + params.get("gmt_payment")); // 打印买家付款时间。
                System.out.println("买家付款金额: " + params.get("buyer_pay_amount")); // 打印买家实际支付金额。


                // 查询订单
                //TODO 支付成功，操作数据库，修改对应订单信息 // 业务逻辑的占位符：更新数据库中对应订单的状态为“已支付”。

            }
        }

        return "success"; // 返回 "success" 给支付宝，表示已成功接收并处理了通知。
        // 如果不返回 "success"，支付宝可能会重试发送通知。
    }
}