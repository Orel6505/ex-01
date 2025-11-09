package com.orel6505.ex_01.repository;

import com.orel6505.ex_01.model.Post;
import com.orel6505.ex_01.model.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {

    // --- Derived Query Methods (from Listing 8) ---

    List<Post> findByAuthor(User author);

    List<Post> findByAuthorId(Long userId);

    List<Post> findByTitleContainingIgnoreCase(String keyword);

    // --- JPQL @Query Method (from Listing 10) ---

    @Query("SELECT p FROM Post p JOIN p.author u WHERE u.lastName = :lastName")
    List<Post> findPostsByAuthorLastName(@Param("lastName") String lastName);
}