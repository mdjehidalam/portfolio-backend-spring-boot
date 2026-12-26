package com.portfolio.portfolio.service;



import com.portfolio.portfolio.entity.Media;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
@Service
public interface MediaService {

    Media upload(MultipartFile file);

    Media getById(Long id);

    List<Media> getAll();

    void delete(Long id);
    void deleteByPublicId(String publicId);
    void deleteAllByPublicIds(List<String> publicIds);
    List<Media> uploadMultiple(List<MultipartFile> files);

}
