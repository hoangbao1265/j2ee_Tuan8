package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

/**
 * Đại diện một mục trong giỏ hàng (lưu session).
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CartItem implements Serializable {

    private int productId;
    private String productName;
    private String productImage;
    private Long price;
    private int quantity;

    public Long getTotalPrice() {
        return price * quantity;
    }
}
