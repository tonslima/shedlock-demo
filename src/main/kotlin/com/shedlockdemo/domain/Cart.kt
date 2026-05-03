package com.shedlockdemo.domain

import jakarta.persistence.*
import java.time.LocalDateTime
import java.util.*

@Entity
@Table(name = "carts")
class Cart(
  @Id
  val id: UUID = UUID.randomUUID(),

  @Column(nullable = false)
  val userId: UUID,

  @Column(nullable = false)
  @Enumerated(EnumType.STRING)
  var status: CartStatus = CartStatus.ACTIVE,

  @Column(nullable = false)
  @OneToMany(mappedBy = "cart", cascade = [CascadeType.ALL], orphanRemoval = true, fetch = FetchType.LAZY)
  val items: MutableList<CartItem> = mutableListOf(),

  @Column(nullable = false)
  var lastUpdatedAt: LocalDateTime = LocalDateTime.now(),

  @Column(nullable = false, updatable = false)
  val createdAt: LocalDateTime = LocalDateTime.now()
) {
}

enum class CartStatus {
  ACTIVE,
  ABANDONED,
  CHECKED_OUT
}
