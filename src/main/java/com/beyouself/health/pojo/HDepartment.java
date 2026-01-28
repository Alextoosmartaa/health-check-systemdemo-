package com.beyouself.health.pojo;

import lombok.Data;

import java.util.List;

@Data
public class HDepartment {
  private long id;
  private String name;
  private List<HProject> projectList;
}
