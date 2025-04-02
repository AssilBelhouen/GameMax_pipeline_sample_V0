package com.gamax.communityservice.Repository;

import com.gamax.communityservice.Entity.Community;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommunityRepository extends JpaRepository<Community,Long> {
    List<Community> findByAdminIdsContaining(Long userId);

    List<Community> findByMemberIdsContaining(Long userId);
}
