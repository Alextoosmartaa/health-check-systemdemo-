package com.beyouself.health.service.impl;
import com.beyouself.health.VO.ProjectVO;
import com.beyouself.health.mapper.ProjectMapper;
import com.beyouself.health.pojo.HProject;
import com.beyouself.health.pojo.HUser;
import com.beyouself.health.service.ProjectService;
import com.beyouself.health.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {
    @Autowired
    private ProjectMapper projectMapper;
    public Result addProject(HProject hProject) {
        if(hProject.getId()!=0){
            int row1=projectMapper.deleteItemById(hProject.getId());
            Integer row=projectMapper.addProjectItem(hProject.getId(),hProject.getItemList());
            int res=projectMapper.updateProjectById(hProject);
            if(res>0&&row>0){
                return Result.success("项目信息修改成功");
            }
            return Result.error("项目信息修改失败");

        }
        Integer res=projectMapper.addProject(hProject);
        Integer row=projectMapper.addProjectItem(hProject.getId(),hProject.getItemList());

        /*这里分离细项List 并且存入关联表 要等项目创建完成后方能作为关联表的外键*/
        if(res>0&&row>0){
            return Result.success("项目创建成功");
        }
        return Result.error("项目创建失败");
    }

    public Result getProjectByInfo(ProjectVO projectVO) {
        if(projectVO.getCurrentPage()==null){
            //如果为空设置第一页
            projectVO.setCurrentPage(1);
        }
        if (projectVO.getPageSize()==null){
            //如果为空设置每页十条
            projectVO.setPageSize(10);
        }

        Integer total=projectMapper.getcount(projectVO);
        int startPage=((projectVO.getCurrentPage()-1)*projectVO.getPageSize());
        projectVO.setCurrentPage(startPage);
        List<HProject> projectList=projectMapper.getProjectByInfo(projectVO);
        for(HProject i:projectList){
            List<String> itemList=projectMapper.getItemListById(i.getId());
            i.setItemNameList(itemList);
        }
        HashMap<String,Object> map=new HashMap<String,Object>() ;
        map.put("list",projectList);
        map.put("total",total);
        if(!projectList.isEmpty()){
            return Result.success(map);
        }
        return Result.error("没有找到项目");
    }

    public Result deleteProjectLogic(Integer projectId) {
        int res=projectMapper.deleteProjectLogic(projectId);
        if(res>0){
            return Result.success("逻辑删除成功");
        }
        return Result.error("逻辑删除失败");
    }
}
