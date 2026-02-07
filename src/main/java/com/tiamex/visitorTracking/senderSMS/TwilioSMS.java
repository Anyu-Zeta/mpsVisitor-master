package com.tiamex.visitorTracking.senderSMS;

import com.tiamex.visitorTracking.utils.Utils;
import com.twilio.Twilio; 
import com.twilio.rest.api.v2010.account.Message; 
import java.util.logging.Logger;

/*
@author cerimice
@Company Tiamex
*/

public class TwilioSMS extends SenderSMS{
    
    private final String accountSid;
    private final String authToken;
    private final String twilioPhone;
    
    private static TwilioSMS INSTANCE;
    public static TwilioSMS getInstance(){
        if (INSTANCE == null){
            INSTANCE = new TwilioSMS();
        }
        return INSTANCE;
    }
    
    private TwilioSMS(){
        accountSid = "AC38e6f83ef562357c471005bd06053e7d";
        authToken = "4158e169d71f11b0dd6ac3dadebbd1af";
        twilioPhone = "+18132134495";
    }
    
    @Override
    public boolean sendMessage(String phone,String message){
        try{
            Twilio.init(accountSid,authToken);
            Message msg = Message.creator(
                new com.twilio.type.PhoneNumber(phone),
                new com.twilio.type.PhoneNumber(twilioPhone),
                message)
                .create();
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(), ex.getMessage());
            throw ex;
        }
    }
}
