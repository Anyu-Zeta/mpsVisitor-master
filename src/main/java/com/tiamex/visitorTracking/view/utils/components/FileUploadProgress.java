package com.tiamex.visitorTracking.view.utils.components;

import com.tiamex.visitorTracking.VisitorTrackingUI;
import com.tiamex.visitorTracking.view.utils.Element;
import com.vaadin.shared.Position;
import com.vaadin.ui.Notification;
import com.vaadin.ui.Upload;
import com.vaadin.ui.Upload.ProgressListener;

/*
@author cerimice
@Company Tiamex
*/
public final class FileUploadProgress implements ProgressListener{
    
    /** Maxsize in bytes**/
    private long maxSize;
    public void setMaxSize(long sizeInKB){
        maxSize = 1024*sizeInKB;
    }
    
    private final Upload upload;
    
    public FileUploadProgress(Upload component){
        upload = component;
        setMaxSize(500);
    }
    
    @Override
    public void updateProgress(long readBytes, long contentLength){
        if(contentLength > maxSize){
            upload.interruptUpload();
            VisitorTrackingUI ui = Element.getUI();
            Element.makeNotification(ui.getLanguageUser().getProperty("generalOptions.FileSizeExceeded"),Notification.Type.WARNING_MESSAGE,Position.TOP_CENTER).show(upload.getUI().getPage());
        }
    }
    
}
