package com.gamax.communityservice.Repository;

import com.gamax.communityservice.Entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post,Long> {
    List<Post> findPostsByCommunityId(Long communityId);
}
