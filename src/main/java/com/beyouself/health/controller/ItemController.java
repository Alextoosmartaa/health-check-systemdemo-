package com.beyouself.health.controller;

import com.beyouself.health.VO.ItemVO;
import com.beyouself.health.pojo.HItem;
import com.beyouself.health.service.ItemService;
import com.beyouself.health.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/*细项相关表现层*/
@RestController
@RequestMapping("/item")
@CrossOrigin
public class ItemController {
    @Autowired
    private ItemService itemService;
    @PostMapping("/query")
    public Result query(@RequestBody ItemVO itemVO){
        System.out.println(itemVO+"--------------------------------------------------");
        return itemService.query(itemVO);
    }
    @PutMapping("/updateById")
    public Result updateById(HItem hItem){
        return itemService.updateById(hItem);
    }
    @GetMapping("/queryAll")
    public Result queryAll(){
        return itemService.queryAll();
    }
    @PostMapping("/addItem")
    public Result addItem(@RequestBody HItem hItem){
        return itemService.addItem(hItem);
    }
    @PutMapping("/setStatusById")
    public Result setStatusById(Integer id){
        return itemService.setStatusById(id);   }
    @PutMapping("/deleteItemLogic")
    public Result deleteItemLogic(Integer id){
        return itemService.deleteItemLogic(id);
    }


}
