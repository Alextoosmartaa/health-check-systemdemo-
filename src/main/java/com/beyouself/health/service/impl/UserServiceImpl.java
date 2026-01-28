package com.beyouself.health.service.impl;

import com.beyouself.health.VO.UserAgeGroupVO;
import com.beyouself.health.VO.UserVO;
import com.beyouself.health.mapper.UserMapper;
import com.beyouself.health.pojo.HAdmin;
import com.beyouself.health.pojo.HUser;
import com.beyouself.health.service.UserService;
import com.beyouself.health.util.Md5;
import com.beyouself.health.util.Result;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;
    public Result findall(UserVO userVO){
        List<HUser> userList=userMapper.findall(userVO);
        return  Result.success(userList);
    }
    public Result findUserByInfo(UserVO userVO) {
        if(userVO.getCurrentPage()==null){
            //如果为空设置第一页
            userVO.setCurrentPage(1);
        }
        if (userVO.getPageSize()==null){
            //如果为空设置每页十条
            userVO.setPageSize(10);
        }
        Integer total=userMapper.getcount(userVO);
        int startPage=((userVO.getCurrentPage()-1)*userVO.getPageSize());
        userVO.setCurrentPage(startPage);
        List<HUser> userList=userMapper.findUserByInfo(userVO);
        HashMap<String,Object> map=new HashMap<String,Object>() ;
        map.put("list",userList);
        map.put("total",total);
        if(!userList.isEmpty()){
            return Result.success(map);
        }
        return Result.error("没有找到用户");
    }

    public Result resetPassWordByAccount(String account) {
        Integer row=userMapper.resetPassWordByAccount(account, Md5.getString("123456"));
        if(row>0){
            return Result.success("重置成功");
        }
        return Result.error("重置失败");
    }

    public Result resetStatus(Integer userId) {
        int res=userMapper.resetStatus(userId);
        if(res>0){
            return Result.success("状态设置成功");
        }
        return Result.error("状态设置失败");
    }

    public Result addUser(HUser hUser) {
//        if(hUser.getId()!=0){
//            hUser.setPwd(Md5.getString(hUser.getPwd()));
//            int res=userMapper.updateUserById(hUser);
//            if(res>0){
//                return Result.success("信息修改成功");
//            }
//            return Result.error("信息修改失败");
//
//        }else{
        hUser.setPwd(Md5.getString("123456"));
        int row=userMapper.finduserbyaccount(hUser.getAccount());
        if (row>0){
            return Result.error("账号已存在,请更换账号");
        }
        int res=userMapper.addUser(hUser);
        if(res>0){
            return Result.success("新增成功");
        }
        return Result.error("新增失败");}
//    }

    public Result deleteUserLogic(int userId) {
        int res=userMapper.deleteUserLogic(userId);
        if(res>0){
            return Result.success("逻辑删除成功");
        }
        return Result.error("逻辑删除失败");
    }

    public Result updateUserById(HUser hUser) {
        hUser.setPwd(Md5.getString(hUser.getPwd()));
        Integer row=userMapper.updateUserById(hUser);
        if(row>0){
            return Result.success("信息修改成功");
        }
        return Result.error("信息修改失败");
    }

    public Result loginNew(UserVO userVO, HttpSession httpSession) {
        String verification=(String) httpSession.getAttribute(userVO.getUnique());
        System.out.println(httpSession.getId());
        if(!userVO.getCode().equalsIgnoreCase( verification)){
            return Result.error("验证码错误");
        }
        userVO.setPwd(Md5.getString(userVO.getPwd()));
        HAdmin res=userMapper.loginNew(userVO);
        if (res != null){
            if(res.getStatus().equals("1")){
                return Result.success(res);
            }
            else {
                return Result.error("账号已禁用请联系管理员");
            }
        }else {
            return Result.error("账号或密码错误") ;
        }
    }

    public Result getage() {
        List<UserAgeGroupVO> list=userMapper.getage();
        if(!list.isEmpty()){
            return Result.success(list);
        }
        return Result.error("年龄统计获取失败");
    }


}



