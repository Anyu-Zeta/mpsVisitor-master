/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tiamex.visitorTracking.ws;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.tiamex.visitorTracking.VisitorTrackingApplication;
import com.tiamex.visitorTracking.controller.ControllerAccessLog;
import com.tiamex.visitorTracking.persistence.model.AccessLog;
import com.tiamex.visitorTracking.persistence.model.AccessLogAttachment;
import com.tiamex.visitorTracking.persistence.model.Badge;
import com.tiamex.visitorTracking.persistence.model.BlackList;
import com.tiamex.visitorTracking.persistence.model.Location;
import com.tiamex.visitorTracking.persistence.repository.RepositoryAccessLog;
import com.tiamex.visitorTracking.persistence.repository.RepositoryAccessLogAttachment;
import com.tiamex.visitorTracking.persistence.repository.RepositoryBadge;
import com.tiamex.visitorTracking.persistence.repository.RepositoryBlackList;
import com.tiamex.visitorTracking.persistence.repository.RepositoryCompany;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.ws.container.AccessData;
import com.tiamex.visitorTracking.ws.container.AccessLogM;
import com.tiamex.visitorTracking.ws.container.CheckOutData;
import com.tiamex.visitorTracking.ws.container.LocationM;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import javax.activation.FileTypeMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

/**
 *
 * @author fenriv
 */
@RestController
public class WebServiceAccessLog {

    @Autowired
    private RepositoryAccessLog resAccesoLog;
    
    @Autowired
    private RepositoryAccessLogAttachment resAccessAttach;
    
    @Autowired
    private RepositoryBadge repBadge;
    
    @Autowired
    private RepositoryCompany repCompany;
    
    @Autowired
    private RepositoryBlackList repoBlackList;
    
    @Autowired
    private ControllerAccessLog controllerAccessLog;
    
    @RequestMapping(value = "/saveCheckIn", //
            method = RequestMethod.POST, //
            produces = {MediaType.APPLICATION_JSON_VALUE})
    @ResponseBody
    public Object saveCheckIn(@RequestBody String data){
        long id = -1;
        //String tz = timeZone.replace("-","/");
        //System.out.println("(Service Side) Creating packages notes: " + objJson);
        AccessLogM objFromMobile = null;
        Gson gson = new GsonBuilder().setLenient().create();
        try{
            //System.out.println("=====> Datos from mobile: " + data);
            objFromMobile = gson.fromJson(data, AccessLogM.class);
            //System.out.println("Badge: " + objFromMobile.getBadge());
            //System.out.println("Visitor: " + objFromMobile.getVisitorName());
            //System.out.println("Check In: " + objFromMobile.getCheckIn());
            
            //System.out.println("Picture: " + objFromMobile.getPicture());
            
            //LocalDateTime checkInDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(objFromMobile.getCheckIn()), ZoneId.systemDefault());
            LocalDateTime checkInDate = Utils.getDateUniversal();
            
            AccessLog objNew = new AccessLog();
                objNew.setBadge(objFromMobile.getBadge());
                objNew.setCheckIn(checkInDate);
                objNew.setCompany(objFromMobile.getCompany());
                objNew.setCustomField01(objFromMobile.getCustomField01());
                objNew.setCustomField02(objFromMobile.getCustomField02());
                objNew.setCustomField03(objFromMobile.getCustomField03());
                objNew.setCustomField04(objFromMobile.getCustomField04());
                objNew.setCustomField05(objFromMobile.getCustomField05());
                objNew.setCustomField06(objFromMobile.getCustomField06());
                objNew.setCustomField07(objFromMobile.getCustomField07());
                objNew.setCustomField08(objFromMobile.getCustomField08());
                objNew.setCustomField09(objFromMobile.getCustomField09());
                objNew.setCustomField10(objFromMobile.getCustomField10());
                objNew.setDevice(objFromMobile.getDevice());
                objNew.setHostId(objFromMobile.getHostId());
                objNew.setHostLocation(objFromMobile.getHostLocation());
                objNew.setHostName(objFromMobile.getHostName());
                objNew.setVisitorId(objFromMobile.getVisitorId());
                objNew.setVisitorName(objFromMobile.getVisitorName());
                objNew.setSubject(objFromMobile.getSubject());
            id = resAccesoLog.save(objNew).getId();
            
            if(id > 0){
                if(objFromMobile.getBadge() > 1){
                    Badge tempBadge = repBadge.getOne(objFromMobile.getBadge());
                    tempBadge.setAvailable(false);
                    repBadge.save(tempBadge);
                }
                
                if(!objFromMobile.getPicture().isEmpty()){
                    AccessLogAttachment objAtt = new AccessLogAttachment();
                        objAtt.setAccessLog(id);
                        objAtt.setDate(Utils.getDateUniversal());
                        objAtt.setDescription("");
                        objAtt.setFileSize((objFromMobile.getPicture().getBytes().length/1024));
                        objAtt.setImageBase64(objFromMobile.getPicture());
                    resAccessAttach.save(objAtt);
                }
                
                if(objNew.getHostId() > 0){
                    try{
                        AccessLog accessLog = resAccesoLog.getOne(id);
                        controllerAccessLog.sendCheckInEmail(accessLog,"America/Mexico_City");
                        controllerAccessLog.sendCheckInSMS(accessLog,"America/Mexico_City");
                    }catch(Exception ex){
                        Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(), ex.toString());
                    }
                }
            }
        }catch(JsonSyntaxException ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(), ex.toString());
            return -1;
            //throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Configuration CompanyCustomfieldAccessLog Not Found");
        }
        return id;
    }
    
    @RequestMapping(value = "/saveCheckOut", //
            method = RequestMethod.POST, //
            produces = {MediaType.APPLICATION_JSON_VALUE})
    @ResponseBody
    public Object saveCheckOut(@RequestBody String data){
        boolean allOk = true;
        //String tz = timeZone.replace("-","/");
        CheckOutData objM = null;
        Gson gson = new GsonBuilder().create();
        
        try {
            System.out.println("=====> Datos from mobile:\n" + data);
            objM = gson.fromJson(data, CheckOutData.class);
            System.out.println("ID: " + objM.getId());
            System.out.println("Check Out: " + objM.getDate());
            System.out.println("Badge: " + objM.getBadge());
            
            //Optional<AccessLog> optObj = resAccesoLog.findById(objM.getId());
            AccessLog accessLog = null;
            if (objM.getBadge() > 1) {
                accessLog = resAccesoLog.getByBadgeForCheckout(objM.getBadge());
            }else{
                accessLog = resAccesoLog.getOne(objM.getId());
            }
            
            if (accessLog != null) {
                //System.out.println("CheckoutDate: " + accessLog.getCheckOut());
                //accessLog = optObj.get();
                if(null == accessLog.getCheckOut()) {
                    //accessLog.setCheckOut(LocalDateTime.ofInstant(Instant.ofEpochMilli(objM.getDate()), ZoneId.systemDefault()));
                    accessLog.setCheckOut(Utils.getDateUniversal());
                    resAccesoLog.save(accessLog);
                    //if (objM.getBadge() > 1) {
                    Badge tempBadge = repBadge.getOne(objM.getBadge());
                    tempBadge.setAvailable(true);
                    repBadge.save(tempBadge);
                    //}
                }else return false;
                //else if (accessLog.getCheckOut().toString().length() > 0) {                    
                    //return new ResponseStatusException(HttpStatus.METHOD_NOT_ALLOWED, "The provided id has already logged out");/**/
                //}
 
            }else return new ResponseStatusException(HttpStatus.NOT_FOUND, "The given ID not found");
            /**/
            
        } catch (Exception ex) {
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(), ex.toString());
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Error on CheckOut");
        }

        return allOk;
    }
    
    @RequestMapping(value = "/uploadAccessLogAttachment", //
            method ={ RequestMethod.POST, RequestMethod.PUT }, //
            consumes ={ "multipart/form-data" },
            produces ={ MediaType.APPLICATION_JSON_VALUE, //
                         MediaType.APPLICATION_XML_VALUE })
    @ResponseBody
    public Object uploadAccessLogAttachment(@RequestParam("accessLogId") long accessLogId, @RequestParam("attachments") MultipartFile[] files){
        boolean allOK = true;
        
        try{
            //File nativeFile = new File(PackageTrackingApplication.getBaseDir()+"/media/package/attachment/"+file.getOriginalFilename()+"."+file.);
            for (MultipartFile file : files){
                //Gson objectReturned = new Gson();
                //String str = objectReturned.toJson(file.getOriginalFilename());
                System.out.println("accessLogId: " + accessLogId);
                System.out.println("getOriginalFilename: " + file.getOriginalFilename());
                System.out.println("getName: " + file.getName());
                System.out.println("getContentType: " + file.getContentType());
                System.out.println("getSize: " + file.getSize());/**/
                
                File convFile = new File(VisitorTrackingApplication.getBaseDir()+"/media/accessLog/attachment/"+file.getOriginalFilename()+".png");
                //File convFile = new File(file.getOriginalFilename());
                convFile.createNewFile();
                FileOutputStream fos = new FileOutputStream(convFile);
                fos.write(file.getBytes());
                fos.close();
                
                if (convFile.exists()) {
                    AccessLogAttachment attObj = new AccessLogAttachment();
                    
                    attObj.setAccessLog(accessLogId);
                    attObj.setDate(Utils.getDateUniversal());
                    attObj.setDescription(convFile.getName());
                    attObj.setFileSize(file.getSize());
                    attObj.setImageBase64("");
                    
                    System.out.println("Archivo guardado: " + convFile.getName());
                    
                    resAccessAttach.save(attObj);
                }
            }
            
            //file.transferTo(receivedFile);
            allOK = true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
            allOK = false;
            throw new ResponseStatusException(HttpStatus.NOT_IMPLEMENTED, "Error on CheckOut");
        }
        return allOK;
    }
    
    @GetMapping(path = "/AccesLog/getByCompany/Unavailable/{company}", produces = {MediaType.APPLICATION_JSON_UTF8_VALUE})
    public List<AccessLog> getForCheckoutByCompany(@PathVariable long company) {
        
        List<AccessLog> list = resAccesoLog.getForCheckoutByCompany(company);
        
        if (list.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Record Not Found in the database");
        }
        
        return list;
    }
    
    @GetMapping(path = "/AccesLog/getByBadgeForCheckout/{badge}/{timezone}", produces = {MediaType.APPLICATION_JSON_UTF8_VALUE})
    public AccessData getByBadgeForCheckout(@PathVariable long badge, @PathVariable String timezone) {
        
        timezone = timezone.replace("-", "/");
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-YYYY HH:mm:ss");
        
        AccessLog obj = resAccesoLog.getByBadgeForCheckout(badge);
        
        AccessData objResponse = new AccessData();
        
        if (obj == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Record Not Found in the database");
        }else{
            
            objResponse.setBadge(obj.getObjBadge().getName());
            objResponse.setCheckIn(sdf.format(obj.getCheckInDate(timezone)));
            objResponse.setHostLocation(obj.getHostLocation());
            objResponse.setHostName(obj.getHostName());
            objResponse.setSubject(obj.getSubject());
            objResponse.setVisitorName(obj.getVisitorName());
        }
        
        return objResponse;
    }
    
    @GetMapping(path = "/Location/getByCompany/{company}", produces = {MediaType.APPLICATION_JSON_UTF8_VALUE})
    public List<LocationM> getLocationByCompany(@PathVariable long company) {
        
        List<LocationM> listResponse = new ArrayList<>();
        List<Location> list = resAccesoLog.getLocationByCompany(company);
        
        if (list.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Record Not Found in the database");
        }else{
            list.forEach(location -> {
                LocationM obj = new LocationM();
                obj.setId(location.getId());
                obj.setName(location.getName());
                obj.setDescription(location.getDescription());
                obj.setCompany(location.getCompany());
                if (location.getListHosts().isEmpty()) {
                    obj.setHostId(0);
                    obj.setHostName("");
                }else{
                    obj.setHostId(location.getListHosts().get(0).getId());
                    obj.setHostName(location.getListHosts().get(0).getName());
                }
                
            listResponse.add(obj);
            });
        }
        
        return listResponse;
    }
    
    @GetMapping(path = "/BlackList/getList/{company}/{name}", produces = {MediaType.APPLICATION_JSON_UTF8_VALUE})
    public List<BlackList> getBlackListByCompanyAndName(@PathVariable long company, @PathVariable String name) {
        
        List<BlackList> listResponse = repoBlackList.getByCompanyAndNameLikeAndActiveOrderByName(company, "%"+name+"%", true);
        
        if (listResponse.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Record Not Found in the database");
        }else{
           return listResponse;
        }
        
    }
    
    @RequestMapping(value = "/BlackList/getPicture/{id}", method = RequestMethod.GET)
    public ResponseEntity<byte[]> getImage(@PathVariable String id) throws IOException {
        File img = new File(VisitorTrackingApplication.getBaseDir()+"/blackList/blacklist"+id+".png");
        return ResponseEntity.ok().contentType(MediaType.valueOf(FileTypeMap.getDefaultFileTypeMap().getContentType(img))).body(Files.readAllBytes(img.toPath()));
    }
}
