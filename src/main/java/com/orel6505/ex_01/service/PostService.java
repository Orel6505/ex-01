package com.orel6505.ex_01.service;

import com.orel6505.ex_01.dto.CreatePostRequest;
import com.orel6505.ex_01.dto.PostDTO;
import com.orel6505.ex_01.exception.ResourceNotFoundException;
import com.orel6505.ex_01.model.Post;
import com.orel6505.ex_01.model.User;
import com.orel6505.ex_01.repository.PostRepository;
import com.orel6505.ex_01.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository; // We need this to find the author

    public PostService(PostRepository postRepository, UserRepository userRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public PostDTO createPost(CreatePostRequest request) {
        // 1. Find the author
        User author = userRepository.findById(request.getAuthorId())
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + request.getAuthorId()));

        // 2. Create the new Post
        Post post = new Post();
        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setAuthor(author); // Set the relationship

        // 3. Save the post
        Post savedPost = postRepository.save(post);

        // 4. Return the DTO
        return toPostDTO(savedPost);
    }

    @Transactional(readOnly = true)
    public List<PostDTO> getAllPosts() {
        return postRepository.findAll().stream()
                .map(this::toPostDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public PostDTO getPostById(Long id) {
        return postRepository.findById(id)
                .map(this::toPostDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<PostDTO> getPostsByAuthorId(Long authorId) {
        // We can re-use the repository method we wrote in Part 1!
        return postRepository.findByAuthorId(authorId).stream()
                .map(this::toPostDTO)
                .collect(Collectors.toList());
    }


    // --- Helper Mapper Method ---
    private PostDTO toPostDTO(Post post) {
        PostDTO dto = new PostDTO();
        dto.setId(post.getId());
        dto.setTitle(post.getTitle());
        dto.setContent(post.getContent());
        dto.setCreatedAt(post.getCreatedAt());
        dto.setAuthorId(post.getAuthor().getId());
        dto.setAuthorFirstName(post.getAuthor().getFirstName());
        dto.setAuthorLastName(post.getAuthor().getLastName());
        return dto;
    }
}