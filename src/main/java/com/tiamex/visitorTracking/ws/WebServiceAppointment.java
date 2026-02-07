/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tiamex.visitorTracking.ws;

import com.tiamex.visitorTracking.persistence.model.Appointment;
import com.tiamex.visitorTracking.persistence.model.CompanyCustomfield;
import com.tiamex.visitorTracking.persistence.repository.RepositoryAppointment;
import com.tiamex.visitorTracking.ws.container.AppointmentM;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/**
 *
 * @author FenriV
 */
@RestController
public class WebServiceAppointment {
    
    @Autowired
    RepositoryAppointment rep;
    
    @GetMapping(path = "/Appointment/getById/{id}", produces = {MediaType.APPLICATION_JSON_UTF8_VALUE})
    public AppointmentM getByCompany(@PathVariable long id) {

        Optional<Appointment> optObj = rep.findById(id);
        Appointment obj;
        AppointmentM objResponse = new AppointmentM();

        if (!optObj.isPresent()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Record Not Found in the database");
        } else {
            obj = optObj.get();
            objResponse.convertAppointmentToMobile(obj);
        }

        return objResponse;
    }
}
