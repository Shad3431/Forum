package cohort_65.java.forumservie.post.service;

import cohort_65.java.forumservie.post.dto.NewPostDto;
import cohort_65.java.forumservie.post.dto.PostDto;

public interface PostService {
    PostDto addNewPost(NewPostDto newPostDto, String author);
    PostDto findPostById(String id);


}
