package com.beyouself.health.service.impl;

import com.beyouself.health.VO.ItemVO;
import com.beyouself.health.mapper.ItemMapper;
import com.beyouself.health.pojo.HItem;
import com.beyouself.health.service.ItemService;
import com.beyouself.health.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

@Service
public class ItemServiceImpl implements ItemService {
    @Autowired
    private ItemMapper itemMapper;

    public Result updateById(HItem hItem) {
        int res=itemMapper.updateById(hItem);
        if(res>0){
            return Result.success("修改成功");
        }
        return Result.error("修改失败");
    }

    public Result query(ItemVO itemVO) {
        System.out.println(itemVO+"--------------------------------------------------");
        if(itemVO.getCurrentPage()==null){
            //如果为空设置第一页
            itemVO.setCurrentPage(1);
        }
        if (itemVO.getPageSize()==null){
            //如果为空设置每页5条
            itemVO.setPageSize(10);
        }
        int startPage=((itemVO.getCurrentPage()-1)*itemVO.getPageSize());
        Integer total=itemMapper.getcount(itemVO);
        itemVO.setCurrentPage(startPage);
        List<HItem> list =itemMapper.query(itemVO);
        HashMap<String,Object> map=new HashMap<>();
        map.put("list",list);
        map.put("total",total);
        if(!list.isEmpty()){
            return Result.success(map);
        }
        return Result.error("查询失败");
    }

    public Result queryAll() {

        List<HItem> list=itemMapper.queryAll();
        if(!list.isEmpty()){
            return Result.success(list);
        }
        return Result.error("查询失败");
    }

    public Result addItem(HItem hItem) {
        if(hItem.getId()!=0){
            int row =itemMapper.updateById(hItem);
            if(row>0){
                return Result.success("修改成功");
            }
            return Result.error("修改失败");
        }
        if (itemMapper.queryByname(hItem.getName()) != null){
            return Result.error("细项名称重复");
        }
        Integer res=itemMapper.addItem(hItem);
        if(res>0){
            return Result.success("新增成功");
        }
        return Result.error("新增失败");
    }

    public Result setStatusById(Integer id) {
        Integer res=itemMapper.setStatusById(id);
        if(res>0){
            return Result.success("状态修改成功");
        }
        return Result.error("状态修改失败");
    }

    public Result deleteItemLogic(Integer id) {
        Integer res=itemMapper.deleteItemLogic(id);
        if(res>0){
            return Result.success("逻辑删除成功");
        }
        return Result.error("逻辑删除失败");
    }

}
