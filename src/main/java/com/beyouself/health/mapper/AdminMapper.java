package com.beyouself.health.mapper;

import com.beyouself.health.VO.AdminVO;
import com.beyouself.health.VO.UserVO;
import com.beyouself.health.pojo.HAdmin;
import com.beyouself.health.pojo.HRole;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface AdminMapper {
    @Select("select * from h_admin where account=#{account} and pwd=#{pwd}")
    HAdmin login(HAdmin hAdmin);
    @Update("update h_admin set pwd = #{pwd} where account = #{account}")
    int setPass(@Param("account") String account,@Param("pwd") String pwd);
    List<HAdmin> findAdminByInfo(@Param("adminVO") AdminVO adminVO);
    Integer getcount(@Param("adminVO") AdminVO adminVO);
    @Insert("insert into h_admin ( account, pwd, role_id, name, dept_id,status) VALUES (#{account},#{pwd},#{roleId},#{name},#{deptId},#{status})")
    int addAdmin(HAdmin hAdmin);
    @Update("update  h_admin set status = case when status='1' then '0' when status='0' then '1' ELSE status END WHERE id=#{id}")
    int resetStatus(Integer id);
    @Update("update h_admin set status='2' where id=#{id}")
    int deleteAdminLogic(Integer id);
    @Select("select * from h_admin where account=#{account} and pwd=#{pwd}")
    HAdmin loginNew(AdminVO adminVO);
    @Select("select  * from h_role")
    List<HRole> queryrole();
    @Select("SELECT COUNT(*) FROM h_admin WHERE account=#{account}")
    int findadminbyaccount(String account);
    @Update("UPDATE h_admin SET pwd=#{pwd},name=#{name},role_id=#{roleId},dept_id=#{deptId},status=#{status} where id=#{id}")
    int updateAdminById(HAdmin hAdmin);
}
