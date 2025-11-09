package com.orel6505.ex_01;

import com.orel6505.ex_01.model.Post;
import com.orel6505.ex_01.model.User;

import com.orel6505.ex_01.repository.PostRepository;
import com.orel6505.ex_01.repository.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public DataInitializer(UserRepository userRepository, PostRepository postRepository) {
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        // Clear existing data to make the run idempotent (optional, good for testing)

        postRepository.deleteAll();
        userRepository.deleteAll();

        log.info("--- STARTING DATA INITIALIZATION ---");

        // 1. Create users
        User user1 = new User("Jane", "Doe", "jane.doe@example.com");
        User user2 = new User("John", "Smith", "john.smith@example.com");
        User user3 = new User("John", "Doe", "john.doe@example.com");

        // 2. Create posts and link them to users BEFORE saving
        // This avoids saving the same users twice which can cause duplicate-insert issues
        // when using certain JPA provider/DB combinations.
        Post post1 = new Post("Spring Data JPA", "This is a post about JPA.", user1);
        Post post2 = new Post("Hibernate", "This is a post about Hibernate.", user1);
        Post post3 = new Post("JPQL", "This is a post about JPQL.", user2);

        // 3. Use the helper method we created in the User entity to keep both sides in sync
        user1.addPost(post1);
        user1.addPost(post2);
        user2.addPost(post3);

        // 4. Save users (and cascade to posts). Save everything once to avoid duplicate inserts.
        userRepository.saveAll(List.of(user1, user2, user3));
        
        log.info("--- DATA INITIALIZATION COMPLETE ---");

        // --- 6. TEST OUR QUERIES ---
        
        log.info("\n--- TESTING DERIVED QUERIES ---");
        List<User> does = userRepository.findByLastNameOrderByFirstNameAsc("Doe");
        log.info("Finding users with last name 'Doe' (ordered by first name):");
        does.forEach(u -> log.info("\t{} {}", u.getFirstName(), u.getLastName()));

        log.info("\n--- TESTING JPQL (@Query) ---");
        List<Post> postsByDoe = postRepository.findPostsByAuthorLastName("Doe");
        log.info("Finding posts by authors with last name 'Doe':");
        postsByDoe.forEach(p -> log.info("\t{} by {}", p.getTitle(), p.getAuthor().getFirstName()));
    }
}