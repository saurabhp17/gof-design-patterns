package com.saurabh.gof.creational.singleton;


import java.io.Serializable;

//
public class EagerMainLogger implements Serializable {

    private EagerMainLogger(){

    }
    private final static EagerMainLogger logger = new EagerMainLogger();

    public static EagerMainLogger getLogger(){
        return logger;
    }

}
