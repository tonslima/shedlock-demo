package com.shedlockdemo.service

import com.shedlockdemo.domain.Cart
import com.shedlockdemo.domain.CartItem
import com.shedlockdemo.domain.CartStatus
import com.shedlockdemo.infra.persistence.CartRepository
import jakarta.transaction.Transactional
import org.springframework.stereotype.Service
import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.*

@Service
class CartService(
  private val cartRepository: CartRepository,
) {
  @Transactional
  fun findOrCreate(userId: UUID): Cart {
    val cart = cartRepository.findByUserIdAndStatus(userId, CartStatus.ACTIVE)
      ?: Cart(userId = userId)

    return cartRepository.save(cart)
  }

  fun findByUserId(userId: UUID): Cart {
    return cartRepository.findByUserIdAndStatus(userId, CartStatus.ACTIVE)
      ?: throw NoSuchElementException("No active cart found for user $userId")
  }

  @Transactional
  fun addItem(userId: UUID, productName: String, quantity: Int, price: BigDecimal): Cart {
    val cart = findOrCreate(userId)
    val item = CartItem(
      productName = productName,
      cart = cart,
      quantity = quantity,
      price = price
    )

    cart.items.add(item)
    cart.lastUpdatedAt = LocalDateTime.now()
    return cartRepository.save(cart)
  }

  @Transactional
  fun removeItem(userId: UUID, itemId: UUID) {
    val cart = findByUserId(userId)
    val item = cart.items.find { it.id == itemId }
      ?: throw NoSuchElementException("Item not found")

    cart.items.remove(item)
    cart.lastUpdatedAt = LocalDateTime.now()
    cartRepository.save(cart)
  }

  @Transactional
  fun checkout(userId: UUID): Cart {
    val cart = findByUserId(userId)

    if (cart.items.isEmpty()) {
      throw IllegalStateException("Cart is empty")
    }

    cart.status = CartStatus.CHECKED_OUT
    cart.lastUpdatedAt = LocalDateTime.now()
    return cartRepository.save(cart)
  }
}
