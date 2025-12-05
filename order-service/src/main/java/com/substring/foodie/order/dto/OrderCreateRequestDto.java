
package com.substring.foodie.order.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class OrderCreateRequestDto {

    private Integer amount;
    private String userId;
    private String status;
    private String productId;




}
