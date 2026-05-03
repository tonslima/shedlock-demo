package com.shedlockdemo.controller

import com.shedlockdemo.controller.dto.AddItemRequest
import com.shedlockdemo.controller.CartMapper.toResponse
import com.shedlockdemo.controller.dto.CartResponse
import com.shedlockdemo.service.CartService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/carts")
class CartController(
  private val cartService: CartService
) {

  @PostMapping("/{userId}/items")
  @ResponseStatus(HttpStatus.CREATED)
  fun addItem(
    @PathVariable userId: UUID,
    @RequestBody request: AddItemRequest
  ): CartResponse {
    return cartService.addItem(
      userId,
      request.productName,
      request.quantity,
      request.price
    ).toResponse()
  }

  @GetMapping("/{userId}")
  @ResponseStatus(HttpStatus.OK)
  fun findCart(@PathVariable userId: UUID): CartResponse {
    return cartService.findByUserId(userId).toResponse()
  }

  @DeleteMapping("/{userId}/items/{itemId}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  fun removeItem(
    @PathVariable userId: UUID,
    @PathVariable itemId: UUID
  ) {
    cartService.removeItem(userId, itemId)
  }

  @PostMapping("/{userId}/checkout")
  @ResponseStatus(HttpStatus.OK)
  fun checkout(@PathVariable userId: UUID): CartResponse {
    return cartService.checkout(userId).toResponse()
  }
}