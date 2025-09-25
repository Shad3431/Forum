package cohort_65.java.forumservie.post.dto;

import cohort_65.java.forumservie.post.model.Comment;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PostDto {
    String id;
    String title;
    String content;
    String author;
    @Singular
    Set<String> tags;
    int likes;
    LocalDateTime dateCreated;
    @Singular
    List<CommentDto> comments;

}
