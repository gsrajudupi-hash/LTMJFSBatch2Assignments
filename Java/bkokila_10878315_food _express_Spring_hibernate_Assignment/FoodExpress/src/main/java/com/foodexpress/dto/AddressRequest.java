package com.foodexpress.dto;

import jakarta.validation.constraints.*;

public record AddressRequest(@NotBlank String houseNumber, @NotBlank String street, @NotBlank String city,
		@NotBlank String pincode) {
}
