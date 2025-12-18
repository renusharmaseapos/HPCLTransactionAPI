package com.seapos.webapi.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SendNotification {

    private String Vpa ;
    private String OrderId;
    private Number Amount;
    private int Cashback;
    private  String TxnDate;

}
