package com.shedlockdemo.infra.persistence

import com.shedlockdemo.domain.Cart
import com.shedlockdemo.domain.CartStatus
import org.springframework.data.jpa.repository.JpaRepository
import java.time.LocalDateTime
import java.util.UUID

interface CartRepository : JpaRepository<Cart, UUID> {
  fun findByUserIdAndStatus(userId: UUID, status: CartStatus): Cart?
  fun findAllByStatusAndLastUpdatedAtBefore(status: CartStatus, dateTime: LocalDateTime): List<Cart>
}