package com.beyouself.health.service;

import com.beyouself.health.VO.AdminVO;
import com.beyouself.health.pojo.HAdmin;
import com.beyouself.health.util.Md5;
import com.beyouself.health.util.Result;
import jakarta.servlet.http.HttpSession;

public interface AdminService {
    Result login(HAdmin hAdmin);
    Result setPass(String account);
    Result findAdminByInfo(AdminVO adminVO);
    Result addAdmin(HAdmin hAdmin);
    Result resetStatus(Integer id);
    Result deleteAdminLogic(Integer id);
    Result loginNew(AdminVO adminVO, HttpSession httpSession);

    Result queryrole();
}
