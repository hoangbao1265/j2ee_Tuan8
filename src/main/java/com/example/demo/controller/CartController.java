package com.example.demo.controller;

import com.example.demo.model.CartItem;
import com.example.demo.model.Order;
import com.example.demo.service.CartService;
import com.example.demo.service.OrderService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private OrderService orderService;

    /**
     * Câu 6: Trang giỏ hàng
     */
    @GetMapping
    public String viewCart(HttpSession session, Model model) {
        List<CartItem> cart = cartService.getCart(session);
        long totalAmount = cartService.getTotalAmount(cart);

        model.addAttribute("cart", cart);
        model.addAttribute("totalAmount", totalAmount);
        model.addAttribute("cartItemCount", cartService.getTotalItems(session));
        return "cart/cart";
    }

    /**
     * Xóa một sản phẩm khỏi giỏ hàng
     */
    @GetMapping("/remove/{productId}")
    public String removeFromCart(@PathVariable int productId, HttpSession session) {
        cartService.removeFromCart(session, productId);
        return "redirect:/cart";
    }

    /**
     * Cập nhật số lượng
     */
    @PostMapping("/update/{productId}")
    public String updateQuantity(
            @PathVariable int productId,
            @RequestParam("quantity") int quantity,
            HttpSession session
    ) {
        cartService.updateQuantity(session, productId, quantity);
        return "redirect:/cart";
    }

    /**
     * Câu 7: Trang thanh toán (checkout form)
     */
    @GetMapping("/checkout")
    public String checkoutForm(HttpSession session, Model model) {
        List<CartItem> cart = cartService.getCart(session);
        if (cart.isEmpty()) {
            return "redirect:/cart";
        }
        long totalAmount = cartService.getTotalAmount(cart);
        model.addAttribute("cart", cart);
        model.addAttribute("totalAmount", totalAmount);
        model.addAttribute("cartItemCount", cartService.getTotalItems(session));
        return "cart/checkout";
    }

    /**
     * Câu 7: Xử lý đặt hàng
     */
    @PostMapping("/checkout")
    public String placeOrder(
            @RequestParam("customerName") String customerName,
            @RequestParam("customerPhone") String customerPhone,
            @RequestParam("customerAddress") String customerAddress,
            HttpSession session,
            Model model
    ) {
        List<CartItem> cart = cartService.getCart(session);
        if (cart.isEmpty()) {
            return "redirect:/cart";
        }

        Order order = orderService.placeOrder(customerName, customerPhone, customerAddress, cart);

        // Xóa giỏ hàng sau khi đặt hàng thành công
        cartService.clearCart(session);

        model.addAttribute("order", order);
        model.addAttribute("cartItemCount", 0);
        return "cart/order-success";
    }
}
