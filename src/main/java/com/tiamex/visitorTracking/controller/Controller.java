package com.tiamex.visitorTracking.controller;

import org.springframework.beans.factory.annotation.Autowired;

/** @author cerimice **/

public abstract class Controller<T,R>{
    
    @Autowired private R repository;
    public R getRepository(){return repository;}
    
    protected abstract boolean validate(T obj) throws Exception;
    public abstract T save(T newer) throws Exception;
}
