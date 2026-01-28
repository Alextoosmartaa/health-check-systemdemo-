package com.beyouself.health.controller;

import com.beyouself.health.VO.ProjectVO;
import com.beyouself.health.pojo.HProject;
import com.beyouself.health.service.ProjectService;
import com.beyouself.health.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/project")
@CrossOrigin
public class PeojectController {
    @Autowired
    private ProjectService projectService;
    @PostMapping("/addProject")
    public Result addProject(@RequestBody HProject hProject){
        System.out.println(hProject+"----------------------------------------");
        return projectService.addProject(hProject);
    }
    @PostMapping("/getProjectByInfo")
        public Result getProjectByInfo(@RequestBody ProjectVO projectVO){
        System.out.println(projectVO+"+++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
        return projectService.getProjectByInfo(projectVO);
    }
    @PutMapping("/deleteProjectLogic")
    public Result deleteProjectLogic(@RequestBody Integer projectId){
        return projectService.deleteProjectLogic(projectId);
    }
}
