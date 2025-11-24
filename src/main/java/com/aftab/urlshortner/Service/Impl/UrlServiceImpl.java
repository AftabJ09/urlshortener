package com.aftab.urlshortner.Service.Impl;

import com.aftab.urlshortner.Entity.UrlData;
import com.aftab.urlshortner.Repository.UrlRepository;
import com.aftab.urlshortner.Service.UrlService;
import com.aftab.urlshortner.utils.Base62StringGenerator;
import com.aftab.urlshortner.utils.UrlValidation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.Validator;
import org.thymeleaf.util.Validate;

import java.util.UUID;

@Service
public class UrlServiceImpl implements UrlService {

    Logger logger = LoggerFactory.getLogger(UrlServiceImpl.class);
    @Autowired
    private UrlRepository urlRepository;

    private final UrlValidation validator = new UrlValidation();

    @Override
    public String generateUrl(String url){

        String validate = validator.validateUrl(url);

        UrlData entity = new UrlData();
        entity.setLongUrl(url);
        UrlData saved = urlRepository.save(entity);
        String code = Base62StringGenerator.encode(saved.getId());
        String random = UUID.randomUUID().toString().substring(0,3);
        saved.setShortUrl(code+random);
        urlRepository.save(saved);
        return  saved.getShortUrl();
    }

    @Override
    public String getOriginalUrl(String code) {
        logger.info("*** Received the code  :"+code+"  TEST 2 DONE***" );
        UrlData url = urlRepository.findByShortUrl(code);
        logger.info("*** Received the URL  :"+url+"  TEST 3 DONE***" );
        if(url == null){
            return "null";
        }
        return url.getLongUrl();
    }

    @Override
    public String deleteUrl(String url) {
        logger.info("Received the URL "+url);
        long deleted = urlRepository.deleteByShortUrl(url);
        if(deleted == 0){
            return "No Url found with this short code";
        }
        return "deleted";
    }
}
