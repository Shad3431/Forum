package cohort_65.java.forumservie.post.service;

import cohort_65.java.forumservie.post.dao.PostRepository;
import cohort_65.java.forumservie.post.dto.CommentDto;
import cohort_65.java.forumservie.post.dto.NewPostDto;
import cohort_65.java.forumservie.post.dto.PostDto;
import cohort_65.java.forumservie.post.dto.exception.PostNotFound;
import cohort_65.java.forumservie.post.model.Post;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {
@Autowired
    final PostRepository postRepository;
    final ModelMapper modelMapper;

    @Override
    public PostDto addNewPost(NewPostDto newPostDto, String author) {
        Post post = new Post(newPostDto.getTitle(),
                newPostDto.getContent(),author,newPostDto.getTags());
        post=postRepository.save(post);

        return modelMapper.map(post, PostDto.class);
    }

    @Override
    public PostDto findPostById(String id) {
        Post post = postRepository.findById(id).orElseThrow(PostNotFound::new);
        return modelMapper.map(post, PostDto.class);
    }

}
