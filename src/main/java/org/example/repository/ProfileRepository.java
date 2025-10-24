package org.example.repository;

import jakarta.transaction.Transactional;
import org.example.enums.GeneralStatus;
import org.example.model.Attach;
import org.example.model.Profile;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ProfileRepository extends BaseRepository<Profile> {

    @Modifying
    @Transactional
    @Query("update Profile  set status=?2 where id=?1")
    void changeStatus(Long id, GeneralStatus status);

    @Modifying
    @Transactional
    @Query("update Profile set password=?2 where id =?1")
    void updatePassword(Long id, String password);

    @Transactional
    @Modifying
    @Query("update Profile set fullName=?2 where id=?1")
    void updateDetail(Long id, String name);

    @Transactional
    @Modifying
    @Query("update Profile p set p.photo = :photo where p.id = ?1")
    void updatePhoto(Long id, @Param("photo") Attach photo);

    @Transactional
    @Modifying
    @Query("update Profile  set photo=?2 where id=?1")
    void updatePhoto(Long id, String photoId);

    Optional<Profile> findByEmailAndDeletedFalse(String email);
}
