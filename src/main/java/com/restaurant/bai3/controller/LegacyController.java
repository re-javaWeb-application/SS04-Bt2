package com.restaurant.bai3.controller;

import com.restaurant.bai3.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller("legacyControllerBai3")
@RequestMapping("/bai3")
public class LegacyController {
    private OrderService orderService;

    @Autowired
    public LegacyController(OrderService orderService) {
        this.orderService = orderService;
    }

    /*
    - bài này em xóa phuong thức cũ ở bài trước tránh rối code

    Theo em thì nên chọn cách A dùng @PathVariable bởi vì chi tiết đơn hàng
    nên là 1 trang chi tiết, riêng biệt dành cho nó và chắc chắn phải
    có ID của order thì mới xem được chi tiết đơn hàng
    */

    @GetMapping("/orders/{id}")
    @ResponseBody
    public String getOrderById(@PathVariable("id") Long id) {
        return orderService.getOrderById(id);
    }
}
