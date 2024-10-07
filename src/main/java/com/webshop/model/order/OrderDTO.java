package com.webshop.model.order;

import com.webshop.model.item.ItemDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderDTO {
    private int id;
    private List< ItemDTO > items;
    private double totalPrice;
    private Instant date;
    private int userId;
}
