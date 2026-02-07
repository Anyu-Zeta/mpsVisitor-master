package com.tiamex.visitorTracking.ws;

import com.tiamex.visitorTracking.persistence.model.Company;
import com.tiamex.visitorTracking.persistence.model.CompanyCustomfield;
import com.tiamex.visitorTracking.persistence.model.Device;
import com.tiamex.visitorTracking.persistence.repository.RepositoryCompany;
import com.tiamex.visitorTracking.persistence.repository.RepositoryDevice;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import com.tiamex.visitorTracking.persistence.repository.RepositoryCompanyCustomfield;
import com.tiamex.visitorTracking.ws.container.DeviceM;
import java.util.List;

@RestController
class WebServiceCompany {

    @Autowired RepositoryDevice rep;
    @Autowired RepositoryCompanyCustomfield repCCFAccessLog;
    
    @Autowired
    RepositoryCompany repCompany;

    @GetMapping(path = "/getDevice/{id}/{deviceID}/{manufacturer}/{model}/{deviceCode}", produces = {MediaType.APPLICATION_JSON_UTF8_VALUE})
    public DeviceM getById(@PathVariable long id, 
            @PathVariable String deviceID, 
            @PathVariable String manufacturer, 
            @PathVariable String model, 
            @PathVariable String deviceCode) {

        Optional<Device> optDevice = rep.findById(id);
        Device device;
        DeviceM response = new DeviceM();

        if (!optDevice.isPresent()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Device not found");
        } else {
            device = optDevice.get();
        }

        if (!device.isActive()) {
            throw new ResponseStatusException(HttpStatus.NOT_ACCEPTABLE, "Device is not Active");
        } else if (device.isActive() && device.isAssigned()) {
            throw new ResponseStatusException(HttpStatus.METHOD_NOT_ALLOWED, "Device is already assigned");
        } else if (device.isActive() && !device.isAssigned()) {
            device.setAssigned(true);
            device.setDeviceId(deviceID);
            device.setManufacturer(manufacturer);
            device.setModel(model);
            device.setDeviceCode(deviceCode);
            rep.save(device);
            
            response.setId(device.getId());
            response.setAssigned(device.isAssigned());
            response.setActive(device.isActive());
            response.setCompany(device.getCompany());
            response.setCompanyName(device.getObjCompany().getCompanyName());
            response.setDeviceCode(device.getDeviceCode());
            response.setDeviceId(device.getDeviceId());
            response.setLocation(device.getLocation());
            response.setManufacturer(device.getManufacturer());
            response.setModel(device.getModel());
            response.setName(device.getName());
        }

        return response;
    }
    
    @GetMapping(path = "/CompanyCustomFieldsAccessLog/getByCompany/{id}", produces = {MediaType.APPLICATION_JSON_UTF8_VALUE})
    public CompanyCustomfield getByCompany(@PathVariable long id) {

        Optional<CompanyCustomfield> optObj = repCCFAccessLog.getByCompany(id);
        CompanyCustomfield obj;

        if (!optObj.isPresent()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Configuration CompanyCustomfieldAccessLog Not Found");
        } else {
            obj = optObj.get();
        }

        return obj;
    }
    
    @GetMapping(path = "/Company/getListCompanies/", produces = {MediaType.APPLICATION_JSON_UTF8_VALUE})
    public List<Company> getListCompanies(){
        List<Company> list = repCompany.getByCompanyNameLikeOrderByCompanyName("%");
        if(list.isEmpty()) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Record Not Found in the database");
        
        return list;
    }
}
