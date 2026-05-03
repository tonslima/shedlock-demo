package com.shedlockdemo.controller.dto

import com.shedlockdemo.domain.CartStatus
import java.time.LocalDateTime
import java.util.UUID

data class CartResponse(
  val id: UUID,
  val userId: UUID,
  val cartStatus: CartStatus,
  val items: List<CartItemResponse>,
  val lastUpdatedAt: LocalDateTime,
  val createdAt: LocalDateTime
)
