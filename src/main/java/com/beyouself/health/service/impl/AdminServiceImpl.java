package com.beyouself.health.service.impl;

import com.beyouself.health.VO.AdminVO;
import com.beyouself.health.mapper.AdminMapper;
import com.beyouself.health.pojo.HAdmin;

import com.beyouself.health.pojo.HRole;
import com.beyouself.health.service.AdminService;
import com.beyouself.health.util.Md5;
import com.beyouself.health.util.Result;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

@Service
public class AdminServiceImpl implements AdminService {
    @Autowired
    private AdminMapper adminMapper;
    public Result login(HAdmin hAdmin){
        HAdmin res=adminMapper.login(hAdmin);
        if (res != null){
            if(res.getStatus().equals("0")){
                return Result.success(res);
            }
            else {
                return Result.error("账号已禁用请联系管理员");
            }
        }else {
            return Result.error("账号或密码错误") ;
        }
    }
    public Result setPass(String account){
        String a=account.replace("\"","");
        String pwd=Md5.getString("123456");
        int res=adminMapper.setPass(a,pwd);
        if(res>0){
            return Result.success("修改成功");
        }
        else {
            return Result.error("修改失败");
        }
    }

    public Result findAdminByInfo(AdminVO adminVO) {
        System.out.println(adminVO+"-----------------------");
        if(adminVO.getCurrentPage()==null){
            //如果为空设置第一页
            adminVO.setCurrentPage(1);
        }
        if (adminVO.getPageSize()==null){
            //如果为空设置每页十条
            adminVO.setPageSize(10);
        }
        int startPage=((adminVO.getCurrentPage()-1)*adminVO.getPageSize());
        adminVO.setCurrentPage(startPage);
        Integer total =adminMapper.getcount(adminVO);
        List<HAdmin> list=adminMapper.findAdminByInfo(adminVO);
        HashMap<String,Object> map=new HashMap<String,Object>();
        map.put("list",list);
        map.put("total",total);
        if(!list.isEmpty()){
            return Result.success(map);
        }
        return Result.error("没有找到该管理员");
    }

    public Result addAdmin(HAdmin hAdmin) {
        if(hAdmin.getId()!=0){
            hAdmin.setPwd(Md5.getString(hAdmin.getPwd()));
            int res=adminMapper.updateAdminById(hAdmin);
            if(res>0){
                return Result.success("信息修改成功");
            }
            return Result.error("信息修改失败");

        }
        hAdmin.setPwd(Md5.getString(hAdmin.getPwd()));
        int row = adminMapper.findadminbyaccount(hAdmin.getAccount());
        if(row>0){
            return Result.error("账号已存在");
        }
        int res=adminMapper.addAdmin(hAdmin);
        if(res>0){
            return Result.success("新增成功");
        }
        else {
            return Result.error("新增失败");
        }
    }

    public Result resetStatus(Integer id) {

        int res=adminMapper.resetStatus(id);
        if(res>0){
            return Result.success("状态修改成功");
        }
        else {
            return Result.error("状态修改失败");
        }
    }

    public Result deleteAdminLogic(Integer id) {
        int res=adminMapper.deleteAdminLogic(id);
        if(res>0){
            return Result.success("逻辑删除成功");
        }
        else {
            return Result.error("逻辑删除失败");
        }
    }

    public Result loginNew(AdminVO adminVO,HttpSession httpSession) {
        System.out.println(adminVO);
        String verification=(String) httpSession.getAttribute(adminVO.getUnique());
        System.out.println(httpSession.getId());
        if(!adminVO.getCode().equalsIgnoreCase( verification)){
            return Result.error("验证码错误");
        }
        adminVO.setPwd(Md5.getString(adminVO.getPwd()));
        HAdmin res=adminMapper.loginNew(adminVO);
        if (res != null){
            if(res.getStatus().equals("0")){
                return Result.success(res);
            }
            else {
                return Result.error("账号已禁用请联系管理员");
            }
        }else {
            return Result.error("账号或密码错误") ;
        }

    }

    public Result queryrole() {
        List<HRole> list= adminMapper.queryrole();
        if(!list.isEmpty()){
            return Result.success(list);
        }
        return Result.error("没有找到该角色");
    }

}
