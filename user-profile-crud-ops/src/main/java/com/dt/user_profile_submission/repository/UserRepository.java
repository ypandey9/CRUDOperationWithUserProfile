package com.dt.user_profile_submission.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dt.user_profile_submission.model.User;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {

}
