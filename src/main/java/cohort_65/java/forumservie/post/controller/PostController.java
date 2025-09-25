package cohort_65.java.forumservie.post.controller;


import cohort_65.java.forumservie.post.dto.NewPostDto;
import cohort_65.java.forumservie.post.dto.PostDto;
import cohort_65.java.forumservie.post.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/forum")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;
    @PostMapping("/post/{author}")
    public PostDto addNewPost(@RequestBody NewPostDto newPostDto,
                              @PathVariable String author){
        return postService.addNewPost(newPostDto,author);

    }
    @GetMapping("/post/{postId}")
    public PostDto findPostById(@PathVariable String postId){
        return postService.findPostById(postId);
    }

}
