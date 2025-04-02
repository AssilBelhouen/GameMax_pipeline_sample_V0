package com.gamax.communityservice.Service;

import com.gamax.communityservice.Entity.Community;
import com.gamax.communityservice.Entity.Post;
import com.gamax.communityservice.Feign.UserServiceClient;
import com.gamax.communityservice.Repository.CommunityRepository;
import com.gamax.communityservice.Repository.PostRepository;
import com.gamax.communityservice.TDO.CommunityDTO;
import com.gamax.communityservice.TDO.PostTDO;
import com.gamax.communityservice.TDO.UserDTO;
import feign.FeignException;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CommunityService {
    @Autowired
    private CommunityRepository communityRepository;
    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserServiceClient userServiceClient; // Feign client
    @Autowired
    private PostService postService;
    //TODO: downlaod/import image
    public CommunityDTO getCommunityTDOById(Long communityId) {
        Community community = communityRepository.findById(communityId).orElse(null);
        if (community == null) {
            return null;
        }return communityDTOConverter(community);
    }
    public Community removeAdminFromCommunity(Community community,Long userId){
        if(community.getAdminIds().remove(userId)){
            if(community.getAdminIds().isEmpty()){
                communityRepository.delete(community);
            community=null;
            }else{
                communityRepository.save(community);
            }
        }return community;
    }
    public void removeAdminFromCommunities(Long userId) {
        List<Community>communities=communityRepository.findByAdminIdsContaining(userId);
        for (Community community: communities){
            removeAdminFromCommunity(community,userId);
        }
    }
    public Community removeMemberFromCommunity(Community community,Long userId){
        if(community.getMemberIds().remove(userId))
            communityRepository.save(community);
        return community;
    }
    public List<CommunityDTO>getCommunitiesTDO(){
        List<Community>communityList=communityRepository.findAll();
        return communityList.stream()
                .map(this::communityDTOConverter)
                .collect(Collectors.toList());
    }
    public CommunityDTO communityDTOConverter(Community community){
        List<UserDTO>
                admins,
                members;
        List<PostTDO>posts;
        try {
            admins = userServiceClient.getUsersByIds(community.getAdminIds());
            members = userServiceClient.getUsersByIds(community.getMemberIds());
            posts=community.getPosts().stream()
                    .map(postService::PostTDOConverter)
                    .collect(Collectors.toList());
        }catch (FeignException e)
        {
            admins=new ArrayList<>();
            members=new ArrayList<>();
            posts=new ArrayList<>();
            System.err.println("unable to connect to user-Service:\n"+e.getMessage());
        }
        return CommunityDTO.builder()
                .id(community.getId())
                .title(community.getTitle())
                .description(community.getDescription())
                .imageUrl(community.getImageUrl())
                .creationDate(community.getCreationDate())
                .members(members)
                .admins(admins)
                .posts(posts)
                .build();
    }
    public void removeMemberFromCommunities(Long userId) {
        List<Community>communities=communityRepository.findByMemberIdsContaining(userId);
        for (Community community: communities)
            removeMemberFromCommunity(community,userId);

    }
    public Community addCommunity(Community community) {
        if(community==null)
            throw new IllegalArgumentException("Community cannot be null");
        community.setId(null);
        community.setPosts(new ArrayList<>());
        return communityRepository.save(community);
    }
    public Community updateCommunity(Community community){
        Community entity = communityRepository.findById(community.getId())
                .orElseThrow(() -> new RuntimeException("Entity not found,arja3 ghodwa")
                );
        Long id=entity.getId();
        List<Post>posts=entity.getPosts();
        BeanUtils.copyProperties(community,entity);
        entity.setId(id);
        entity.setPosts(posts);
        return communityRepository.save(entity);
    }
    public Boolean deleteCommunity(Long id){
        Optional<Community> user= communityRepository.findById(id);
        if(!user.isPresent())
            return false;
        communityRepository.deleteById(id);
        return true;
    }
    public Community addUserToCommunity(Long communityId, Long userId, String type) {
        //TODO: Verify existance mta3 user
        Community community= communityRepository.findById(communityId)
                .orElseThrow(()->new RuntimeException("Entity not found"));
        switch (type.toLowerCase()){
            case "admin":
                if(!community.getAdminIds().contains(userId))
                    community.getAdminIds().add(userId);
                break;
            case "member":
                if (!community.getMemberIds().contains(userId))
                    community.getMemberIds().add(userId);
                break;
            default :
                throw new IllegalArgumentException("Unexpected value: " + type);
        }
        return communityRepository.save(community);

    }
    public Community deleteUserToCommunity(Long communityId, Long userId, String type) {
        Community community= communityRepository.findById(communityId)
                .orElseThrow(()->new RuntimeException("Entity not found"));
        switch (type.toLowerCase()){
            case "admin":
                if(community.getAdminIds().contains(userId))
                    community.getAdminIds().remove(userId);
/*
                else
                    throw new IllegalArgumentException("User is not an admin in this community.");
*/
                break;
            case "member":
                if (community.getMemberIds().contains(userId))
                    community.getMemberIds().remove(userId);
/*
                else
                    throw new IllegalArgumentException("User is not a member in this community.");
//*/
                break;
            default :
                throw new IllegalArgumentException("Unexpected value: " + type);
        }
        return communityRepository.save(community);
    }


    //TODO: create POST in the community
    public Post addPost(Long communityId, Post post) {
        Community community= communityRepository.findById(communityId)
                .orElseThrow(()->new RuntimeException("Community not found"));
        post.setCommunity(community);
        post=postService.createPost(post);
        community.getPosts().add(post);
        communityRepository.save(community);
        return post;
    }
    //TODO: getPosts per Community
    public List<Post> getPosts(Long communityId) {
        return postService.getPostsByCommunity(communityId);
    }
}