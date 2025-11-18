package com.groupeisi.soap.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransferModel {
    private Long numberSender;
    private Long numberReceive;
    private Long amountSent;
}
