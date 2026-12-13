package com.foodexpress.dto;

import jakarta.validation.constraints.*;

public record OrderItemRequest(@NotNull Long foodItemId, @NotNull @Min(1) Integer quantity) {
}
