package org.example.service;

import org.example.dto.attach.AttachDTO;
import org.example.model.Attach;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface AttachService {

    AttachDTO uploadFile(MultipartFile file);
    boolean delete(String id);
    Attach get(String id);

   byte[] open(String fileId);
}
