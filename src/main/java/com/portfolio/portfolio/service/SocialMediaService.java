package com.portfolio.portfolio.service;

import com.portfolio.portfolio.entity.SocialMedia;

import java.util.List;

public interface SocialMediaService {
    SocialMedia add(SocialMedia socialMedia);

    SocialMedia update(SocialMedia socialMedia);

    SocialMedia deleteById(Long id);

    List<SocialMedia> findAll();
}
