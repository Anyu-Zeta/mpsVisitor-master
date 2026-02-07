package com.tiamex.visitorTracking.testing;

import com.tiamex.visitorTracking.senderSMS.SelectSenderSMS;
import com.tiamex.visitorTracking.senderSMS.SenderSMS;

/** @author cerimice **/
public class TestingSMS{
    public static void main(String[] args) throws Exception{
        SenderSMS senderSMS = SelectSenderSMS.getSenderSMS();
        senderSMS.sendMessage("7773277058","Holaaaa");
        senderSMS.sendMessage("7351281008","Holaaaa");
    }
}
