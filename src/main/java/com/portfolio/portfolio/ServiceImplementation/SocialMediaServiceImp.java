package com.portfolio.portfolio.ServiceImplementation;

import com.portfolio.portfolio.advices.Code;
import com.portfolio.portfolio.entity.SocialMedia;
import com.portfolio.portfolio.exception.customException.CustomException;
import com.portfolio.portfolio.repository.SocialMediaRepository;
import com.portfolio.portfolio.service.SocialMediaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SocialMediaServiceImp implements SocialMediaService {
    private final SocialMediaRepository socialMediaRepository;

    private void validate(SocialMedia socialMedia) {
        if (socialMedia.getName() == null || socialMedia.getName().isEmpty()
                || socialMedia.getUrl() == null || socialMedia.getUrl().isBlank()
                || socialMedia.getIconLink() == null || socialMedia.getIconLink().isBlank())
            throw new CustomException(
                    "Invalid Details", Code.SOCIAL_MEDIA_INVALID_DETAILS
            );

    }

    @Override
    public SocialMedia add(SocialMedia socialMedia) {
        validate(socialMedia);
        if (socialMediaRepository.existsByNameIgnoreCase(socialMedia.getName().trim()))
            throw new CustomException("SocialMedia Already Exists", Code.SOCIAL_MEDIA_ALREADY_EXISTS);
        socialMedia.setName(socialMedia.getName().trim());
        return socialMediaRepository.save(socialMedia);
    }

    @Transactional
    @Override
    public SocialMedia update(SocialMedia socialMedia) {
        validate(socialMedia);
        SocialMedia scialMediaCurrent = socialMediaRepository.findById(socialMedia.getId())
                .orElseThrow(() -> new CustomException("SocialMedia Not Found", Code.SOCIAL_MEDIA_NOT_FOUND));
        if (!socialMedia.getName().trim().equals(scialMediaCurrent.getName())) {
            if (socialMediaRepository.existsByNameIgnoreCase(socialMedia.getName().trim()))
                throw new CustomException("SocialMedia Already Exists", Code.SOCIAL_MEDIA_ALREADY_EXISTS);
        }
        socialMedia.setName(socialMedia.getName().trim());
        return socialMediaRepository.save(socialMedia);
    }

    @Transactional
    @Override
    public SocialMedia deleteById(Long id) {
        if (id == null) {
            throw new CustomException("Invalid Details", Code.SOCIAL_MEDIA_INVALID_DETAILS);
        }
        SocialMedia socialMedia = socialMediaRepository.
                findById(id).orElseThrow(() -> new CustomException(
                        "SocialMedia Not Found", Code.SOCIAL_MEDIA_NOT_FOUND
                ));
        socialMediaRepository.delete(socialMedia);
        return socialMedia;
    }

    @Transactional
    @Override
    public List<SocialMedia> findAll() {
        return socialMediaRepository.findAll();
    }
}
