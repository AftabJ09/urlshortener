package com.aftab.urlshortner.Repository;


import com.aftab.urlshortner.Entity.UrlData;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;

public interface UrlRepository extends JpaRepository<UrlData,Long> {
    UrlData findTopByOrderByIdDesc();

    UrlData findByShortUrl(String code);

    @Modifying
    @Transactional
    long deleteByShortUrl(String url);
}
