package com.example.kiemtra_module4.controller;

import com.example.kiemtra_module4.model.Order;
import com.example.kiemtra_module4.model.Product;
import com.example.kiemtra_module4.service.IOrderService;
import com.example.kiemtra_module4.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Optional;

@Controller
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private IProductService productService;

    @Autowired
    private IOrderService orderService;

    // Hiển thị danh sách đơn hàng với phân trang
    @GetMapping
    public String listOrders(@RequestParam(defaultValue = "0") int page, Model model) {
        Page<Order> orders = orderService.findAll(PageRequest.of(page, 5));
        model.addAttribute("orders", orders);
        return "order/list"; // Trả về view Thymeleaf
    }

    // Lọc đơn hàng theo khoảng thời gian
    @GetMapping("/filter")
    public String filterOrders(
            @RequestParam @DateTimeFormat(pattern="dd/MM/yyyy") LocalDate start,
            @RequestParam @DateTimeFormat(pattern="dd/MM/yyyy") LocalDate end,
            @RequestParam(defaultValue = "0") int page,
            Model model) {

        if (end.isBefore(start)) {
            model.addAttribute("error", "Ngày kết thúc phải lớn hơn ngày bắt đầu");
            return "order/list";
        }

        Page<Order> orders = orderService.findByDate(
                start.atStartOfDay(),
                end.atTime(23, 59, 59),
                PageRequest.of(page, 5)
        );

        model.addAttribute("orders", orders);
        return "order/list";
    }

    // Xem top đơn hàng theo tổng tiền
    @GetMapping("/top")
    public String topOrders(@RequestParam(defaultValue = "5") int limit, Model model) {
        Page<Order> orders = orderService.findTop(PageRequest.of(0, limit));
        model.addAttribute("orders", orders);
        return "order/list";
    }

    // Hiển thị form sửa đơn hàng
    @GetMapping("/edit/{id}")
    public String editOrder(@PathVariable Long id, Model model) {
        Optional<Order> orderOpt = orderService.findById(id);
        if (orderOpt.isEmpty()) {
            model.addAttribute("error", "Đơn hàng không tồn tại");
            return "redirect:/orders";
        }
        model.addAttribute("order", orderOpt.get());
        return "order/edit";
    }

    // Cập nhật đơn hàng
    @PostMapping("/update")
    public String update(@ModelAttribute Order order) {
        Product product = productService.findById(order.getProduct().getId());
        order.setProduct(product);
        orderService.save(order);
        return "redirect:/orders";
    }
}