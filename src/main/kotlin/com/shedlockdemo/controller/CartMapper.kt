package com.shedlockdemo.controller

import com.shedlockdemo.controller.dto.CartItemResponse
import com.shedlockdemo.controller.dto.CartResponse
import com.shedlockdemo.domain.Cart
import com.shedlockdemo.domain.CartItem

object CartMapper {
  fun Cart.toResponse() = CartResponse(
    id = id,
    userId = userId,
    cartStatus = status,
    items = items.map { it.toResponse() },
    lastUpdatedAt = lastUpdatedAt,
    createdAt = createdAt
  )

  fun CartItem.toResponse() = CartItemResponse(
    id = id,
    productName = productName,
    quantity = quantity,
    price = price
  )
}