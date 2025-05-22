package kg.attractor.microgram.service.impl;

import jakarta.validation.Valid;
import kg.attractor.microgram.dto.CommentDto;
import kg.attractor.microgram.dto.PostDto;
import kg.attractor.microgram.exceptions.PostNotFoundException;
import kg.attractor.microgram.models.Post;
import kg.attractor.microgram.repository.PostRepository;
import kg.attractor.microgram.service.PostService;
import kg.attractor.microgram.service.UserService;
import kg.attractor.microgram.util.FileUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {
    private final PostRepository postRepository;
    private final UserService userService;
    private final String PATH = "images/";

    @Override
    public void createPost(MultipartFile file, String caption, Authentication auth) {
        FileUtil fu = new FileUtil();
        String imageName = fu.saveUploadFile(file, PATH);
        Post post = Post.builder()
                .user(userService.findUserByEmail(auth.getName()))
                .imageUrl(imageName)
                .caption(caption)
                .build();
        postRepository.save(post);
    }

    @Override
    public List<PostDto> getPostsByUserEmail(String email) {
        List<Post> posts = postRepository.findAllByUser_Email(email);
        return posts.stream()
                .map(p ->
                        PostDto.builder()
                                .id(p.getId())
                                .userId(p.getUser().getId())
                                .createdAt(p.getCreatedAt())
                                .caption(p.getCaption())
                                .imageUrl(p.getImageUrl())
                        .build())
                .toList();
    }

    @Override
    public Post findPostById(Long postId) {
        return postRepository.findById(postId).orElseThrow(PostNotFoundException::new);
    }
}
