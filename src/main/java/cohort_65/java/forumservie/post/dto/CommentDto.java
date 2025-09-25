package cohort_65.java.forumservie.post.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CommentDto {
    String user;
    String message;
    LocalDateTime dateCreated ;
    Integer likes;
}
