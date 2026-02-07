package com.tiamex.visitorTracking.senderSMS;

/** @author cerimice **/
public class SelectSenderSMS{
    private static final String SENDER_TIAMEX = "tiamex";
    private static final String SENDER_ALTIRIA = "altiria";
    private static final String SENDER_TWILIO = "twilio";
    
    private static final String SENDER_SMS = SENDER_TIAMEX;
    
    public static SenderSMS getSenderSMS(){
        switch(SENDER_SMS){
            case SENDER_TIAMEX: return TiamexSMS.getInstance();
            case SENDER_ALTIRIA: return AltiriaSMS.getInstance();
            case SENDER_TWILIO: return TwilioSMS.getInstance();
            default: return TiamexSMS.getInstance();
        }
    }
}
