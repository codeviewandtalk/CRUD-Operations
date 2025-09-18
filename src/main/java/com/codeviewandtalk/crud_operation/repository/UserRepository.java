package com.codeviewandtalk.crud_operation.repository;

import com.codeviewandtalk.crud_operation.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}