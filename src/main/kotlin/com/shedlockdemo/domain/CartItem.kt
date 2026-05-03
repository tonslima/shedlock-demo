package com.shedlockdemo.domain

import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.*

@Entity
@Table(name = "cart_items")
class CartItem(
  @Id
  val id: UUID = UUID.randomUUID(),

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "cart_id", nullable = false)
  val cart: Cart,

  @Column(nullable = false)
  val productName: String,

  @Column(nullable = false)
  val quantity: Int,

  @Column(nullable = false)
  val price: BigDecimal,
) {
}
