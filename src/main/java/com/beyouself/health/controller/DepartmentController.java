package com.beyouself.health.controller;

import com.beyouself.health.VO.DeptVO;
import com.beyouself.health.pojo.HDepartment;
import com.beyouself.health.service.DepartmentService;
import com.beyouself.health.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dept")
@CrossOrigin
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;
    @GetMapping("/findAllDept")
    public Result findAlldept(){
        return departmentService.findAlldept();
    }
    @PostMapping("/findDeptByInfo")
    public Result findDeptByInfo(@RequestBody DeptVO deptVO){
        return departmentService.findDeptByInfo(deptVO);
    }
    @PutMapping("findDeptByName")
    public Result findDeptByName(String name){
        return departmentService.findDeptByName(name);
    }
    @PostMapping("/addDept")
    public Result addDept(@RequestBody HDepartment hDepartment){
        return departmentService.addDept(hDepartment);
    }
    @PutMapping("/updateDeptName")
    public Result updateDeptName (String oldName,String newName){
        return departmentService.updateDeptName(oldName,newName);
    }
    @PutMapping("/deleteDeptLogic")
    public  Result deleteDeptLogic(@RequestBody Integer id){
        return departmentService.deleteDeptLogic(id);
    }

}
