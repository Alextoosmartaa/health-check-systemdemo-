package com.beyouself.health.pojo;

import lombok.Data;

@Data
public class HUser {

  private long id;
  private String account;
  private String pwd;
  private String name;
  private String phone;
  private String idcard;
  private String sex;
  private String birthday;
  private String status;
  private java.sql.Timestamp addTime;
  private java.sql.Timestamp updateeTime;




}
