package com.aftab.urlshortner.utils;


import java.util.UUID;

public class Base62StringGenerator {
    private static final String BASE62 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public static String rand2(){
        return UUID.randomUUID().toString().substring(0,3);
    }
    public static String encode(long id){
        StringBuilder sb = new StringBuilder();
        while(id > 0){
            int remainder = (int) (id%62);
            sb.append(BASE62.charAt(remainder));
            id = id /62;
        }
        return sb.reverse().toString();
    }
}
