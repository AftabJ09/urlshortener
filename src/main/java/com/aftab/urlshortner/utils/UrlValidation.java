package com.aftab.urlshortner.utils;

import java.net.URI;

public class UrlValidation {
    public String validateUrl(String url){
        if(url == null || url.isBlank()){
            throw new IllegalArgumentException("URL cannot be empty");
        }
        if(!url.startsWith("http://") && !url.startsWith("https://")){
            throw new IllegalArgumentException("Url format is wrong");
        }

        try {
            new URI(url).toURL();
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid URL format");
        }
        return url.trim();
    }
}
