package com.beyouself.health.mapper;

import com.beyouself.health.VO.UserAgeGroupVO;
import com.beyouself.health.VO.UserVO;
import com.beyouself.health.pojo.HAdmin;
import com.beyouself.health.pojo.HUser;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {
    @Select("select * from h_user limit #{userVO.currentPage},#{userVO.pageSize}")
    List<HUser> findall(@Param("userVO") UserVO userVO);
    List<HUser> findUserByInfo(@Param("userVO") UserVO userVO);
    @Update("update h_user SET pwd = #{pwd} where account=#{account}")
    Integer resetPassWordByAccount(@Param("account") String account,@Param("pwd") String pwd);
    /*1-status也可以*/
    @Update("update h_user SET status = CASE when status='0' then '1' when status='1' then '0' ELSE status end where h_user.id=#{userId}")
    Integer resetStatus(Integer userId);
    @Insert("INSERT into h_user (account, pwd, phone,name,sex,idcard)values(#{account},#{pwd},#{phone},#{name},#{sex},#{idcard})")
    int addUser(HUser hUser);
    @Update("update h_user SET status = '2' where h_user.id=#{userId}")
    int deleteUserLogic(int userId);
    Integer getcount(@Param("userVO") UserVO userVO);
    @Select("select count(*) from h_user where account=#{account}")
    int finduserbyaccount(String account);
    @Update("update h_user SET pwd = #{pwd},sex=#{sex},name=#{name},phone=#{phone},idcard=#{idcard} where id=#{id}")
    Integer updateUserById(HUser hUser);
    @Select("select * from h_user where ((phone=#{account} and pwd=#{pwd}) or (idcard=#{account} and pwd=#{pwd})) and status!='0' and status!='2' ")
    HAdmin loginNew(UserVO userVO);

    List<UserAgeGroupVO> getage();
}
