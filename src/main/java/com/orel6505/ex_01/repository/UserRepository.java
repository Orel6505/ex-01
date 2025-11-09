package com.orel6505.ex_01.repository;

import com.orel6505.ex_01.dto.UserEmail;
import com.orel6505.ex_01.model.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // --- Derived Query Methods (from Listing 7) ---

    Optional<User> findByEmail(String email);

    List<User> findByLastNameOrderByFirstNameAsc(String lastName);

    Optional<User> findByFirstNameAndLastName(String firstName, String lastName);

    // --- JPQL @Query Methods (from Listings 9, 12, 13) ---

    @Query("SELECT u FROM User u WHERE u.email = ?1")
    Optional<User> findUserByEmailAddress(String email);

    @Query("SELECT u FROM User u WHERE u.lastName = :lastName")
    List<User> findUsersByLastName(@Param("lastName") String lastName);

    // DTO Projection (Listing 12)
    // The query MUST use the fully qualified class name for the DTO
    @Query("SELECT new com.orel6505.ex_01.dto.UserEmail(u.firstName, u.email) FROM User u WHERE u.lastName = :lastName")
    List<UserEmail> findUserEmailsByLastName(@Param("lastName") String lastName);

    // Modifying Query (Listing 13)
    @Modifying
    @Transactional
    @Query("UPDATE User u SET u.email = :newEmail WHERE u.id = :userId")
    int updateUserEmail(@Param("userId") Long userId, @Param("newEmail") String newEmail);
}