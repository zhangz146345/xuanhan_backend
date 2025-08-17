package com.example.demo.controller;
import com.example.demo.entity.Orderrecord;
import com.example.demo.mapper.OrderrecordDao;
import jakarta.annotation.Resource;
import jdk.jfr.DataAmount;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/xuanhan")

public class xuanhan {

    @Resource
    private OrderrecordDao orderrecordDao;

    @PostMapping("/insert/orderlist")
    public Result<Void> insertOrderlist(@RequestBody List<Orderrecord> orderrecordlist) {
        try {
            for (var orderrecord : orderrecordlist) {
                orderrecordDao.insert(orderrecord);
            }
            return Result.ok();
        }
        catch (Exception e) {
            return Result.fail(e.getMessage());
        }
    }

    @PostMapping("/insert/order")
    public Result<Void> insertOrder(@RequestBody Orderrecord orderrecord) {
        try {
            orderrecordDao.insert(orderrecord);
            return Result.ok();
        }
        catch (Exception e) {
            return Result.fail(e.getMessage());
        }
    }

}

