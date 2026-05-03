package com.shedlockdemo.controller.dto

import java.math.BigDecimal

data class AddItemRequest(
  val productName: String,
  val quantity: Int,
  val price: BigDecimal
)
