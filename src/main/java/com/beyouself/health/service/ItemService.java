package com.beyouself.health.service;

import com.beyouself.health.VO.ItemVO;
import com.beyouself.health.pojo.HItem;
import com.beyouself.health.util.Result;

public interface ItemService {
     Result updateById(HItem hItem) ;


    Result query(ItemVO itemVO);

    Result queryAll();

    Result addItem(HItem hItem);

    Result setStatusById(Integer id);

    Result deleteItemLogic(Integer id);
}
