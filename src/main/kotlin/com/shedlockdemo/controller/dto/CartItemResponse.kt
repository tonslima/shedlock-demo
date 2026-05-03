package com.shedlockdemo.controller.dto

import java.math.BigDecimal
import java.util.*

data class CartItemResponse(
  val id: UUID,
  val productName: String,
  val quantity: Int,
  val price: BigDecimal,
)
