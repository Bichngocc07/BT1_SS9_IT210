package org.example.ss09.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CartController {

    @PostMapping("/add-to-cart")
    public String addToCart(@RequestParam("productId") String productId,
                            HttpSession session) {

        List<String> cart = (List<String>) session.getAttribute("myCart");

        if (cart == null) {
            cart = new ArrayList<>();
        }

        cart.add(productId);

        session.setAttribute("myCart", cart);

        return "redirect:/checkout";
    }

    @GetMapping("/checkout")
    public String viewCheckout(HttpSession session, Model model) {

        List<String> cart = (List<String>) session.getAttribute("myCart");

        if (cart == null || cart.isEmpty()) {
            model.addAttribute("message", "Giỏ hàng của bạn đang trống!");
        } else {
            model.addAttribute("message", "Bạn có " + cart.size() + " sản phẩm.");
            model.addAttribute("cart", cart);
        }

        return "checkout-page";
    }
}

//Phần 1 – Phân tích logic
//
//Khi người dùng bấm “Thêm vào giỏ”, hệ thống:
//
//Lấy giỏ hàng từ:
//        request.getAttribute("myCart")
//Thêm sản phẩm vào list và lưu lại:
//        request.setAttribute("myCart", cart);
//Sau đó thực hiện:
//        return "redirect:/checkout";

//Vấn đề xảy ra
//HttpServletRequest chỉ tồn tại trong 1 request duy nhất
//Khi dùng redirect, trình duyệt sẽ gửi một request mới hoàn toàn
//
//Vì vậy:
//
//Dữ liệu lưu trong request bị mất
//Sang /checkout, request.getAttribute("myCart") = null
//        → giỏ hàng bị trống (size = 0)