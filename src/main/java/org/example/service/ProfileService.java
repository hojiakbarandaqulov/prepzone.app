package org.example.service;

import lombok.AllArgsConstructor;
import org.example.dto.ApiResponse;
import org.example.dto.profile.ProfileUpdateDetailDTO;
import org.example.dto.profile.ProfileUpdatePasswordDTO;
import org.example.dto.profile.ProfileUpdatePhoto;
import org.example.dto.profile.ProfileViewDTO;
import org.example.model.Profile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

public interface ProfileService {

     ApiResponse<ProfileUpdateDetailDTO> updateDetail(ProfileUpdateDetailDTO updateDetailDTO);
     ApiResponse<String> updatePassword(ProfileUpdatePasswordDTO profileDTO);
//     ApiResponse<String> updatePhoto(String photoId);

     Profile getById(Long id);

     ApiResponse<ProfileUpdateDetailDTO> getProfile();

     ApiResponse<String> updatePhoto(ProfileUpdatePhoto photoId);

     ApiResponse<ProfileUpdatePhoto> getProfilePhoto();

    ApiResponse<Page<ProfileViewDTO>> getAllProfile(Pageable pageable);
}
