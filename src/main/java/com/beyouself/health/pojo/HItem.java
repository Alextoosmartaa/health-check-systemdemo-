package com.beyouself.health.pojo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HItem {
  private long id;
  private String name;
  private long status;
  private String maxValue;
  private String minValue;
  private String unit;



}
