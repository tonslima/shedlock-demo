package com.shedlockdemo.infra.job

import com.shedlockdemo.service.CartCleanUpService
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock
import org.slf4j.LoggerFactory
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Component

@Component
class CartCleanUpJob(
  private val cleanUpService: CartCleanUpService,
) {
  private val log = LoggerFactory.getLogger(javaClass)

  @Scheduled(cron = "0 * * * * *")
  @SchedulerLock(
    name = "cartClenUpJob",
    lockAtMostFor = "30s",
    lockAtLeastFor = "10s"
  )
  fun run() {
    log.info("Starting cart cleanup job")
    cleanUpService.markAbandonedCarts()
    cleanUpService.deleteAbandonedCarts()
    log.info("Cart cleanup job finished")
  }
}