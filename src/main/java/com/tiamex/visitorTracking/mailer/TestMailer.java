package com.tiamex.visitorTracking.mailer;

import javax.mail.MessagingException;

/** @author cerimice **/

public class TestMailer{
    public static void main(String a[]) throws MessagingException{
        Mailer mailer = new Mailer();
            mailer.sendMail("cerimice@gmail.com","","","Probandoooo","Probandoooo",null);
    }
}
