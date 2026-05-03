package com.shedlockdemo.service

import com.shedlockdemo.domain.CartStatus
import com.shedlockdemo.infra.persistence.CartRepository
import jakarta.transaction.Transactional
import org.slf4j.LoggerFactory
import org.springframework.data.convert.ValueConverter
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class CartCleanUpService(
  private val cartRepository: CartRepository
) {
  private val log = LoggerFactory.getLogger(javaClass)

  @Transactional
  fun markAbandonedCarts() {
    val carts = cartRepository.findAllByStatusAndLastUpdatedAtBefore(
      CartStatus.ACTIVE,
      LocalDateTime.now().minusMinutes(MARK_AFTER_MINUTES)
    )

    log.info("Marking abandoned carts - found ${carts.size} carts to mark")
    carts.forEach {
      it.status = CartStatus.ABANDONED
      it.lastUpdatedAt = LocalDateTime.now()
    }

    cartRepository.saveAll(carts)
  }

  @Transactional
  fun deleteAbandonedCarts() {
    val carts = cartRepository.findAllByStatusAndLastUpdatedAtBefore(
      CartStatus.ABANDONED,
      LocalDateTime.now().minusMinutes(DELETE_AFTER_MINUTES)
    )
    log.info("Deleting abandoned carts - found ${carts.size} carts to delete")
    cartRepository.deleteAll(carts)
  }

  companion object {
    private const val MARK_AFTER_MINUTES = 1L
    private const val DELETE_AFTER_MINUTES = 1L
  }
}