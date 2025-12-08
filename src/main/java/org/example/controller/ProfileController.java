package org.example.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.dto.ApiResponse;
import org.example.dto.auth.ProfileDTO;
import org.example.dto.profile.ProfileUpdateDetailDTO;
import org.example.dto.profile.ProfileViewDTO;
import org.example.service.ProfileService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.example.dto.profile.ProfileUpdatePhoto;

@RequiredArgsConstructor
@RestController
@RequestMapping("profile")
public class ProfileController {
    private final ProfileService profileService;

    @PutMapping("update/detail")
    public ApiResponse<ProfileUpdateDetailDTO> updateProfile(@RequestBody @Valid ProfileUpdateDetailDTO profile) {
        return profileService.updateDetail(profile);
    }

    @GetMapping
    public ApiResponse<ProfileUpdateDetailDTO> getProfiles() {
       ApiResponse<ProfileUpdateDetailDTO> result=profileService.getProfile();
       return result;
    }

    @PutMapping("update/photo")
    public ApiResponse<String> updateProfilePhoto(@RequestBody @Valid ProfileUpdatePhoto photoId) {
       return profileService.updatePhoto(photoId);
    }

    @GetMapping("profile/photo")
    public ApiResponse<ProfileUpdatePhoto> getProfilePhoto() {
       return profileService.getProfilePhoto();
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @GetMapping("getAll")
    public ApiResponse<Page<ProfileViewDTO>> getAllProfile(Pageable pageable) {
       return profileService.getAllProfile(pageable);
    }
}
