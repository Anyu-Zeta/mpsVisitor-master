package com.tiamex.visitorTracking.senderSMS;

import com.bandwidth.BandwidthClient;
import com.bandwidth.Environment;
import com.bandwidth.exceptions.ApiException;
import com.bandwidth.http.response.ApiResponse;
import com.bandwidth.messaging.models.BandwidthMessage;
import com.bandwidth.messaging.models.MessageRequest;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.logging.Logger;
import com.bandwidth.messaging.controllers.APIController;
import com.tiamex.visitorTracking.persistence.model.User;
import com.tiamex.visitorTracking.utils.Utils;


/**
 *
 * @author cerimice
 */
public class BandwidthSMS extends SenderSMS{
    
    private final static String API_TOKEN = "766d160a61d4f3f4249881b3cefffbb3679b0814ad931fcc";
    private final static String API_SECRET = "cd8df377be56a52400c66da99080088a1dc4cef73fe28e86";
    private final static String APP_ID = "b754c350-0e96-4517-b8cc-847b6244f7e8";
    private final static String PHONE_SENDER = "+17026051923";
    private final static String BANDWITH_USER_ID = "5005888";
    
    private final BandwidthClient client;
    private final APIController messagingController;
    
    private static BandwidthSMS INSTANCE;
    public static BandwidthSMS getInstance(){
        if (INSTANCE == null){
            INSTANCE = new BandwidthSMS();
        }
        return INSTANCE;
    }
    
    private BandwidthSMS(){
        //Set the voice client configuration with credentials
        client = new BandwidthClient.Builder()
            .messagingBasicAuthCredentials(API_TOKEN, API_SECRET)
            .environment(Environment.PRODUCTION)
            .build();
        
        //Fully qualified name to remove confilicts
        messagingController = client.getMessagingClient().getAPIController();
    }
    
    @Override
    public boolean sendMessage(String phone,String message) throws ApiException, IOException{
        try{
            String formatPhone = phone.contains("-")?phone.replaceAll("-",""):phone;
            List<String> toNumbers = new ArrayList<>();
                toNumbers.add("+1"+formatPhone);
                
            MessageRequest messageRequest = new MessageRequest();
                messageRequest.setApplicationId(APP_ID);
                messageRequest.setText(message);
                messageRequest.setFrom(PHONE_SENDER);
                messageRequest.setTo(toNumbers);
                messageRequest.setTag("RTDIQ");
            ApiResponse<BandwidthMessage> response = messagingController.createMessage(BANDWITH_USER_ID, messageRequest);
            return true;
        }catch(ApiException | IOException ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(), ex.getMessage());
            throw ex;
        }
    }
    
    public boolean sendMessageTest(User objUser,Properties language) throws Exception{
        try{
            String formatPhone = objUser.getCellPhone().contains("-")?objUser.getCellPhone().replaceAll("-",""):objUser.getCellPhone();
            List<String> toNumbers = new ArrayList<>();
                toNumbers.add("+1"+formatPhone);
            
            MessageRequest messageRequest = new MessageRequest();
                messageRequest.setApplicationId(APP_ID);
                messageRequest.setText(language.getProperty("bandwithSMS.testMessage"));
                messageRequest.setFrom(PHONE_SENDER);
                messageRequest.setTo(toNumbers);
                messageRequest.setTag("RTDIQ");
            
            ApiResponse<BandwidthMessage> response = messagingController.createMessage(BANDWITH_USER_ID, messageRequest);
            return true;
        }catch(ApiException | IOException ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(), ex.getMessage());
            throw ex;
        }
    }
}
