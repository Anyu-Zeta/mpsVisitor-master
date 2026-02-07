package com.tiamex.visitorTracking.senderSMS;

import java.util.ArrayList;
import java.util.List;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;

/** @author cerimice **/
public class AltiriaSMS extends SenderSMS{
    
    private RequestConfig config;
    private HttpClientBuilder builder;
    private CloseableHttpClient httpClient;
    private HttpPost post;
    
    private final String login;
    private final String password;
    
    private static AltiriaSMS INSTANCE;
    public static AltiriaSMS getInstance(){
        if (INSTANCE == null){
            INSTANCE = new AltiriaSMS();
        }
        return INSTANCE;
    }
    
    public static void main(String a[]) throws Exception{
        AltiriaSMS obj = new AltiriaSMS();
            obj.sendMessage("+5217773277058","Esta es una prueba con Altiria");
    }
    
    
    public AltiriaSMS(){
        login = "cerimice@tiamex.com.mx";
        password = "picioso2010";
    }
    
    public AltiriaSMS(String user, String pass){
        login = user;
        password = pass;
    }
    
    @Override
    public boolean sendMessage(String telephone,String message)throws Exception{
        //Se fija el tiempo máximo de espera para conectar con el servidor (5000)
        //Se fija el tiempo máximo de espera de la respuesta del servidor (60000)
        config = RequestConfig.custom()
            .setConnectTimeout(5000)
            .setSocketTimeout(60000)
            .build();
        
        //Se inicia el objeto HTTP
        builder = HttpClientBuilder.create();
            builder.setDefaultRequestConfig(config);
        httpClient = builder.build();
        
        //Se fija la URL sobre la que enviar la petición POST
        post = new HttpPost("http://www.altiria.net/api/http");
        
        //Se crea la lista de parámetros a enviar en la petición POST
        //XX, YY y ZZ se corresponden con los valores de identificación del usuario en el sistema.
        List parametersList = new ArrayList();
            parametersList.add(new BasicNameValuePair("cmd", "sendsms"));
            //parametersList.add(new BasicNameValuePair("domainId", "XX"));
            parametersList.add(new BasicNameValuePair("login",login));
            parametersList.add(new BasicNameValuePair("passwd",password));
            parametersList.add(new BasicNameValuePair("dest",telephone));
            //parametersList.add(new BasicNameValuePair("dest", "+5214421300727"));
            //parametersList.add(new BasicNameValuePair("dest", "+17023355424"));
            parametersList.add(new BasicNameValuePair("msg",message));
        
        //No es posible utilizar el remitente en América pero sí en España y Europa
        //Descomentar la línea solo si se cuenta con un remitente autorizado por Altiria
        //parametersList.add(new BasicNameValuePair("senderId", "remitente"));
        
        post.setEntity(new UrlEncodedFormEntity(parametersList, "UTF-8"));
        
        CloseableHttpResponse response = null;
        //System.out.println("Enviando petición");
        
        //Se envía la petición
        response = httpClient.execute(post);
        //Se consigue la respuesta
        String resp = EntityUtils.toString(response.getEntity());
        
        post.releaseConnection();
        response.close();
        
        //Error en la respuesta del servidor
        if(response.getStatusLine().getStatusCode() != 200){
            throw new Exception(
                "ERROR: Código de error HTTP:  " + response.getStatusLine().getStatusCode()+
                "\nCompruebe que ha configurado correctamente la direccion/url "+
                "\nsuministrada por Altiria");
        }
        
        //Se procesa la respuesta capturada en la cadena 'response'
        if(resp.startsWith("ERROR")){
            throw new Exception("Código de error de Altiria. Compruebe las especificaciones: "+resp);
        }else{
            System.out.println(resp);
            ///throw new Exception("Error: "+resp);
        }
        return true;
    }
}
