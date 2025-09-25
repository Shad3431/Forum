package cohort_65.java.forumservie.post.dao;

import cohort_65.java.forumservie.post.model.Post;
import org.springframework.data.mongodb.repository.MongoRepository;



public interface PostRepository extends MongoRepository<Post,String> {



}
