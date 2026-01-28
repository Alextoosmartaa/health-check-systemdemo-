package com.beyouself.health.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HProject {

  private long id;
  private String name;
  private long deptId;
  private double price;
  private java.sql.Timestamp addTime;
  private java.sql.Timestamp updateTime;
  private long status;
  private String code;
  private String description;
  private List<Integer> itemList;
  private List<String> itemNameList;



}
