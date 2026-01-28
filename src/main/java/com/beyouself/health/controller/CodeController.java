package com.beyouself.health.controller;

import com.beyouself.health.util.Result;
import com.beyouself.health.util.ValidateCodeUtil;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.UUID;

@RestController
@RequestMapping("/code")
@CrossOrigin
public class CodeController {
    @RequestMapping("/getCode")
    public Result getCode(HttpSession httpSession){
        //1.实例化验证码工具类
        ValidateCodeUtil validateCodeUtil = new ValidateCodeUtil();
        //2.获取验证码图片（图片字符串）
        String randomCodeImage= validateCodeUtil.getRandomCodeImage();
        //3.获取验证码的答案
        String code=validateCodeUtil.getCode();
        //4.获取唯一标识
        String unique= UUID.randomUUID().toString();
        //5.把验证码答案和唯一标识存储
        httpSession.setAttribute(unique,code);
        System.out.println(httpSession.getId());
        //6.组装数据
        HashMap<String, String> map = new HashMap<String, String>();
        map.put("unique",unique);
        map.put("randomCodeImage",randomCodeImage);


        return Result.success(map);
    }
}
