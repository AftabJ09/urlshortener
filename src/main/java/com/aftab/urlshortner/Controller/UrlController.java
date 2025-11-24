package com.aftab.urlshortner.Controller;

import com.aftab.urlshortner.DTO.GenerateUrlDTO;
import com.aftab.urlshortner.Service.Impl.UrlServiceImpl;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.slf4j.Logger;

import java.io.IOException;

@RestController
public class UrlController {

    @Autowired
    private UrlServiceImpl urlService;
    Logger logger = LoggerFactory.getLogger(UrlController.class);

    @PostMapping("/generate")
    public ResponseEntity<String> generateUrl(@RequestBody GenerateUrlDTO dto){
            String shortUrl = "http://localhost:8080/" + urlService.generateUrl(dto.getUrl());
            return ResponseEntity.ok(shortUrl);

    }

    @DeleteMapping("/delete/{code}")
    public ResponseEntity<String>  deleteUrl(@PathVariable String code){

        String deleteUrl = urlService.deleteUrl(code);
        return ResponseEntity.ok("url is deleted"+deleteUrl);
    }

//    @GetMapping("data/{code}")
//    public ResponseEntity<String> redirectToUrl(@PathVariable String code){
//        logger.info("*** Received the code  :"+code+"  TEST 1 DONE***" );
//        String redirectUrl = urlService.getOriginalUrl(code);
//        logger.info("*** Received the LONG URL  :"+redirectUrl+"  TEST 4 DONE***" );
//
//        return ResponseEntity.ok(redirectUrl);
//    }


    //Above API is for test only to return the url

    @GetMapping("/{code}")
    public void redirectToUrl(@PathVariable String code,HttpServletResponse response) throws IOException{
        String redirectUrl = urlService.getOriginalUrl(code);
        response.sendRedirect(redirectUrl);

    }

}
