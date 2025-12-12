package com.ecommerce.order.service;

import com.ecommerce.order.dto.CartItemRequest;
import com.ecommerce.order.model.CartItem;
import com.ecommerce.order.repository.CartItemRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CartService {

    @Autowired
    private CartItemRepository cartItemRepository;

    public boolean addToCart(Long userId, CartItemRequest request) {
        //Look for product first
       /* Optional<Product> isProduct = productRepository.findById(request.getProductId());
        if (isProduct.isEmpty()) {
            return false;
        }
        Product product = isProduct.get();
        if (product.getStockQty() < request.getQuantity()) {
            return false;
        }*/
      /*  Optional<User> isUser =  userRepository.findById(Long.valueOf(userId));
        if (isUser.isEmpty()) {
            return false;
        }
        User user1 = isUser.get();*/

        CartItem existingCartItem = cartItemRepository.findByUserIdAndProductId(userId, request.getProductId());
        if (existingCartItem != null) {
            //Update the quantity
            existingCartItem.setQuantity(existingCartItem.getQuantity() + request.getQuantity());
            // existingCartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(existingCartItem.getQuantity())));
            existingCartItem.setPrice(BigDecimal.valueOf(1000.00));
            cartItemRepository.save(existingCartItem);
        } else {
            //create new cart item
            CartItem cartItem = new CartItem();
            cartItem.setUserId(Long.valueOf(userId));
            cartItem.setProductId(request.getProductId());
            cartItem.setQuantity(request.getQuantity());
            //cartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(request.getQuantity())));
            cartItem.setPrice(BigDecimal.valueOf(1000.00));
            cartItemRepository.save(cartItem);
        }
        return true;
    }

    public boolean deleteItemFromCart(String userId, Long productId) {
      /*  Optional<Product> productById = productRepository.findById(productId);
        Optional<User> userById = userRepository.findById(Long.valueOf(userId));*/
        /*if (productById.isPresent() && userById.isPresent()) {
            cartItemRepository.deleteByUserAndProduct(userById.get(), productById.get());
            return true;
        }
        return false*/
        CartItem cartItem = cartItemRepository.findByUserIdAndProductId(Long.valueOf(userId), productId);
        if (cartItem != null) {
            cartItemRepository.delete(cartItem);
        }
        return false;
    }

    public List<CartItem> getCartItems(Long userId) {
        /*return userRepository.findById(userId)
                .map(user -> cartItemRepository.findByUserId(userId))
                .orElse(List.of());*/

        return cartItemRepository.findByUserId(userId);
    }

    public void clearCart(String userId) {
        cartItemRepository.deleteByUserId(Long.valueOf(userId));
    }
}
