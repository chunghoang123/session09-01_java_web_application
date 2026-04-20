package org.example.ss09_01;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CartController {

    // API 1: Khách hàng bấm nút Thêm vào giỏ
    @PostMapping("/add-to-cart")
    public String addToCart(@RequestParam("productId") String productId, HttpSession session) {

        // 1. Lấy giỏ hàng từ Session Thay vì Request
        List<String> cart = (List<String>) session.getAttribute("myCart");

        // 2. Nếu chưa có (lần đầu mua) thì tạo mới
        if (cart == null) {
            cart = new ArrayList<>();
        }

        // 3. Thêm sản phẩm
        cart.add(productId);

        // 4. Cất lại vào Session để các Request sau dùng tiếp
        session.setAttribute("myCart", cart);

        return "redirect:/checkout";
    }

    // API 2: Hiển thị trang thanh toán
    @GetMapping("/checkout")
    public String viewCheckout(HttpSession session, Model model) {

        // 5. Lấy giỏ hàng từ Session
        List<String> cart = (List<String>) session.getAttribute("myCart");

        if (cart == null || cart.isEmpty()) {
            model.addAttribute("message", "Giỏ hàng của bạn đang trống!");
        } else {
            model.addAttribute("message", "Bạn có " + cart.size() + " sản phẩm.");
        }

        return "checkout-page";
    }
}