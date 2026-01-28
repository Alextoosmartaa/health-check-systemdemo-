package com.beyouself.health.service.impl;

import com.beyouself.health.VO.DeptVO;
import com.beyouself.health.mapper.DepartmentMapper;
import com.beyouself.health.pojo.HDepartment;
import com.beyouself.health.pojo.HProject;
import com.beyouself.health.pojo.HUser;
import com.beyouself.health.service.DepartmentService;
import com.beyouself.health.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {
    @Autowired
    private DepartmentMapper departmentMapper;

    public Result findAlldept() {
        List<HDepartment> list =departmentMapper.findAlldept();
        if(!list.isEmpty()){
            return Result.success(list);
        }
        return Result.error("获取部门列表失败");
    }

    public Result findDeptByName(String name) {
        List<HDepartment> list=departmentMapper.findDeptByName(name);
        if(!list.isEmpty()){
            return Result.success(list);
        }
        return Result.error("搜索部门列表失败");
    }

    public Result addDept(HDepartment hDepartment) {
        if(hDepartment.getId()!=0){
            int row=departmentMapper.updateDeptById(hDepartment);
            if (row>0){
                return Result.success("修改成功");
            }
            return Result.error("修改失败");
        }
        List<HDepartment> list =departmentMapper.findAlldept();
        for(HDepartment d:list){
            if(d.getName().equals(hDepartment.getName())){
                return Result.error("科室名称重复");
            }
        }
        int row =departmentMapper.addDept(hDepartment.getName());
        if(row>0){
            return Result.success("新增科室成功");
        }
        return Result.error("新增科室失败");
    }

    public Result updateDeptName(String oldName, String newName) {
        return null;
    }

    public Result findDeptByInfo(DeptVO deptVO) {
        if(deptVO.getCurrentPage()==null){
            //如果为空设置第一页
            deptVO.setCurrentPage(1);
        }
        if (deptVO.getPageSize()==null){
            //如果为空设置每页十条
            deptVO.setPageSize(10);
        }
        Integer total=departmentMapper.getcount(deptVO);
        int startPage=((deptVO.getCurrentPage()-1)*deptVO.getPageSize());
        deptVO.setCurrentPage(startPage);
        List<HDepartment> deptList=departmentMapper.findUserByInfo(deptVO);
        for(HDepartment i:deptList){
            i.setProjectList(departmentMapper.getProjects(i.getId()));
        }
        HashMap<String,Object> map=new HashMap<String,Object>() ;
        map.put("list",deptList);
        map.put("total",total);
        if(!deptList.isEmpty()){
            return Result.success(map);
        }
        return Result.error("没有找到科室");
    }

    public Result getProjects(Integer id) {
        List<HProject> list=departmentMapper.getProjects(id);
        if(!list.isEmpty()){
            return Result.success(list);
        }
        return Result.error("没有找到项目");
    }

    public Result deleteDeptLogic(Integer id) {
        Integer row=departmentMapper.deleteDeptLogic(id);
        if(row>0){
            return Result.success("逻辑删除成功");
        }
        return Result.error("逻辑删除失败");
    }
}
