package com.tiamex.visitorTracking.senderSMS;

import com.tiamex.tiamexsms.Client;
import com.tiamex.tiamexsms.MessageSMS;
import com.tiamex.visitorTracking.utils.Utils;
import java.util.logging.Logger;

/** @author cerimice **/
public class TiamexSMS extends SenderSMS{
    
    private final String url;
    private final int puerto;
    
    private static TiamexSMS INSTANCE;
    public static TiamexSMS getInstance(){
        if (INSTANCE == null){
            INSTANCE = new TiamexSMS();
        }
        return INSTANCE;
    }
    
    private TiamexSMS(){
        url = "tiamex.ddns.net";
        puerto = 9876;
    }

    @Override
    public boolean sendMessage(String phone, String message) throws Exception{
        MessageSMS msgObj = new MessageSMS();
            msgObj.setMessage(message);
            msgObj.addPhone(phone);
        Client cliente = new Client(url,puerto,msgObj);
        if(cliente.sendDataToServer()){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),"Datos enviados correctamente");
            return true;
        }
        throw new Exception("Error to send information message");
    }
}
