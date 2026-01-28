package com.beyouself.health.service;

import com.beyouself.health.VO.UserVO;
import com.beyouself.health.pojo.HUser;
import com.beyouself.health.util.Result;
import jakarta.servlet.http.HttpSession;

public interface UserService {
     Result findall(UserVO userVO) ;

     Result findUserByInfo(UserVO userVO);

    Result resetPassWordByAccount(String account);

    Result resetStatus(Integer userId);

    Result addUser(HUser hUser);

    Result deleteUserLogic(int userId);

    Result updateUserById(HUser hUser);

    Result loginNew(UserVO userVO, HttpSession httpSession);

    Result getage();
}
