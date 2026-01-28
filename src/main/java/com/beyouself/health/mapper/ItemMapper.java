package com.beyouself.health.mapper;

import com.beyouself.health.VO.ItemVO;
import com.beyouself.health.pojo.HItem;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ItemMapper {
    List<HItem> query(@Param("itemVO") ItemVO itemVO);
    @Update("update h_item set name=#{name},max_value=#{maxValue},min_value=#{minValue},unit=#{unit} where id=#{id}")
    int updateById(HItem hItem);
    @Select("select * from h_item  ")
    List<HItem> queryAll();
    @Insert("insert into h_item (name, max_value, min_value, unit) values (#{hItem.name},#{hItem.maxValue},#{hItem.minValue},#{hItem.unit})")
    Integer addItem(@Param("hItem") HItem hItem);
    @Select("select * from h_item where name=#{name}")
    HItem queryByname(String name);
    @Update("update h_item set status=case when status='0'then '1' when status='1'then '0' else status END where id=#{id}")
    Integer setStatusById(Integer id);
    @Update("update h_item set status='2' where id=#{id}")
    Integer deleteItemLogic(Integer id);
    Integer getcount(@Param("itemVO") ItemVO itemVO);
}
