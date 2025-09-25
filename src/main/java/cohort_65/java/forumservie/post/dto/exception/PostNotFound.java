package cohort_65.java.forumservie.post.dto.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
@ResponseStatus(code = HttpStatus.NOT_FOUND)
public class PostNotFound extends RuntimeException {

    }



