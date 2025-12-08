package org.example.service.impl;

import lombok.AllArgsConstructor;
import org.example.dto.ApiResponse;
import org.example.dto.profile.ProfileUpdateDetailDTO;
import org.example.dto.profile.ProfileUpdatePasswordDTO;
import org.example.dto.profile.ProfileUpdatePhoto;
import org.example.dto.profile.ProfileViewDTO;
import org.example.exp.AppBadException;
import org.example.model.Attach;
import org.example.model.Profile;
import org.example.repository.ProfileRepository;
import org.example.service.AttachService;
import org.example.service.EmailHistoryService;
import org.example.service.EmailSendingService;
import org.example.service.ProfileService;
import org.example.util.EmailUtil;
import org.example.util.SpringSecurityUtil;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ProfileServiceImpl implements ProfileService {
    private final ProfileRepository profileRepository;

    private final EmailSendingService emailSendingService;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final EmailHistoryService emailHistoryService;
    private final ModelMapper modelMapper;
    private final AttachService attachService;

    public ApiResponse<ProfileUpdateDetailDTO> updateDetail(ProfileUpdateDetailDTO updateDetailDTO) {
        Long profileId = SpringSecurityUtil.getProfileId();
        profileRepository.updateDetail(profileId, updateDetailDTO.getFullName());
        Profile profile=getById(profileId);
        ProfileUpdateDetailDTO profileUpdateDetailDTO = new ProfileUpdateDetailDTO();
        profileUpdateDetailDTO.setFullName(profile.getFullName());
        return new ApiResponse<>(profileUpdateDetailDTO);
    }

    public ApiResponse<String> updatePassword(ProfileUpdatePasswordDTO profileDTO) {
        Long profileId = SpringSecurityUtil.getProfileId();
        if (profileDTO.getCurrentPassword().equals(profileDTO.getNewPassword())) {
            throw new AppBadException("wrong password");
        }
        profileRepository.updatePassword(profileId, bCryptPasswordEncoder.encode(profileDTO.getNewPassword()));
        return new ApiResponse<>("profile password update success");
    }

    @Override
    public ApiResponse<ProfileUpdateDetailDTO> getProfile() {
        Long profileId = SpringSecurityUtil.getProfileId();
        assert profileId != null;
        Optional<Profile> profile = profileRepository.findById(profileId);
        if (profile.isEmpty()) {
            throw new AppBadException("profile not found");
        }
        ProfileUpdateDetailDTO profileUpdateDetailDTO = new ProfileUpdateDetailDTO();
        profileUpdateDetailDTO.setFullName(profile.get().getFullName());
        return ApiResponse.ok(profileUpdateDetailDTO);
    }

    @Override
    public ApiResponse<String> updatePhoto(ProfileUpdatePhoto photoId) {
        Long profileId = SpringSecurityUtil.getProfileId();
        Profile profile = getById(profileId);
        if (profile.getPhoto() != null && profile.getPhoto().getId().equals(photoId.getPhotoId())) {
            attachService.delete(profile.getPhoto().getId());
        }
        Attach attach = attachService.get(photoId.getPhotoId());
        profileRepository.updatePhoto(profileId, attach);
        return ApiResponse.ok("profile photo update success");
    }

    @Override
    public ApiResponse<ProfileUpdatePhoto> getProfilePhoto() {
        Long profileId = SpringSecurityUtil.getProfileId();
        Optional<Profile> profile = profileRepository.findById(profileId);
        if (profile.isEmpty()) {
            throw new AppBadException("profile not found");
        }
        ProfileUpdatePhoto photoUpdatePhoto = new ProfileUpdatePhoto();
        photoUpdatePhoto.setPhotoId(profile.get().getPhoto().getId());
        return ApiResponse.ok(photoUpdatePhoto);
    }

    @Override
    public ApiResponse<Page<ProfileViewDTO>> getAllProfile(Pageable pageable) {
        Page<Profile> all = profileRepository.findAll(pageable);
        return ApiResponse.ok(all.map(profiles -> modelMapper.map(profiles, ProfileViewDTO.class)));
    }

    public Profile getById(Long id) {
        return profileRepository.findByIdAndDeletedFalse(id).orElseThrow(() -> new AppBadException("Profile not found"));
    }
}
