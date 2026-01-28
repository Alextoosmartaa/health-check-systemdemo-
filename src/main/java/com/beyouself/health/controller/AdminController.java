package com.beyouself.health.controller;

import com.beyouself.health.VO.AdminVO;
import com.beyouself.health.pojo.HAdmin;

import com.beyouself.health.service.AdminService;
import com.beyouself.health.util.Md5;
import com.beyouself.health.util.Result;
import jakarta.servlet.http.HttpSession;
import org.apache.ibatis.annotations.Insert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@CrossOrigin
public class AdminController {
    @Autowired
    private AdminService adminService;
    @PostMapping("/login")
    public Result login(@RequestBody HAdmin hAdmin){
         hAdmin.setPwd(Md5.getString(hAdmin.getPwd()));
        return adminService.login(hAdmin);
    }
    @PostMapping("/loginNew")
    public Result loginNew(@RequestBody AdminVO adminVO,HttpSession httpSession){

        return adminService.loginNew(adminVO, httpSession);
    }
    @PutMapping("/resetpass")
    public Result setPass( @RequestBody String account){
        return adminService.setPass(account);
    }
    @PutMapping("/findAdminByInfo")
    public  Result findAdminByInfo(@RequestBody AdminVO adminVO){

        return adminService.findAdminByInfo(adminVO);
    }
    @PutMapping("/addAdmin")
    public Result addAdmin(@RequestBody HAdmin hAdmin){
        return adminService.addAdmin(hAdmin);
    }
    @PutMapping("/resetStatus")
    public Result resetStatus( @RequestBody Integer id){

        return adminService.resetStatus(id);
    }
    /*逻辑删除管理员*/
    @PutMapping("/deleteAdminLogic")
    public Result deleteAdminLogic(@RequestBody Integer id){
        return adminService.deleteAdminLogic(id);
    }
    @GetMapping("/findRole")
    public Result queryrole(){
        return adminService.queryrole();
    }

}
