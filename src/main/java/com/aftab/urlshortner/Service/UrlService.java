package com.aftab.urlshortner.Service;

public interface UrlService {
    String generateUrl(String url);

    String getOriginalUrl(String code);

    String deleteUrl(String url);
}
