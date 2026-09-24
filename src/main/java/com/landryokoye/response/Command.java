package com.landryokoye.response;

public enum Command {
    PING("PING"),
    ECHO("ECHO");


    private final String value;

    Command(String value){
        this.value = value;
    }

    public String getValue(){
        return this.value;
    }


}