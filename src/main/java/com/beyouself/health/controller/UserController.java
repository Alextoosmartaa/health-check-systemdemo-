package com.beyouself.health.controller;

import com.beyouself.health.VO.UserVO;
import com.beyouself.health.pojo.HUser;
import com.beyouself.health.service.UserService;
import com.beyouself.health.util.Result;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@CrossOrigin
public class UserController {
    @Autowired
    private UserService userService;
    /*返回所有用户
    * */
    @PostMapping("/findall")
    public Result findAll(@RequestBody UserVO userVO ){

        return userService.findall(userVO);
    }
    /*查找用户 分页并通过条件
    */
    @PostMapping("/findUserByInfo")
    public Result findUserByInfo(@RequestBody UserVO userVO){

        return userService.findUserByInfo(userVO);
    }
    /*重置密码*/
    @PutMapping("/resetPassWordByAccount")
    public Result resetPassWordByAccount(@RequestBody String account){
        String str = account.replace("\"", "");
        System.out.println(str);
        return  userService.resetPassWordByAccount(str);
    }
    /*修改状态*/
    @PutMapping("/resetStatus")
    public Result resetStatus(@RequestBody Integer userId){
        return userService.resetStatus(userId);
    }
    /*新增用户*/
    @PostMapping("/addUser")
    public  Result addUser ( @RequestBody HUser hUser){
        return  userService.addUser(hUser);
    }
    @PutMapping("/updateUserById")
    public Result updateUserById(@RequestBody HUser hUser){
        return userService.updateUserById(hUser);
    }

    /*删除用户：逻辑删除*/
    @PutMapping("/deleteUserLogic")
    public Result deleteUserLogic(@RequestBody Integer userId){
        return userService.deleteUserLogic(userId);
    }
    @PostMapping("/loginNew")
    public Result loginNew(@RequestBody UserVO userVO, HttpSession httpSession){
        return userService.loginNew(userVO, httpSession);
    }
    @GetMapping("/getage")
    public Result getage(){
        return userService.getage();
    }
}
