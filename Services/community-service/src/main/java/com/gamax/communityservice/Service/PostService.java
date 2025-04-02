package com.gamax.communityservice.Service;

import com.gamax.communityservice.Entity.Asset;
import com.gamax.communityservice.Entity.Post;
import com.gamax.communityservice.Feign.UserServiceClient;
import com.gamax.communityservice.Repository.AssetRepository;
import com.gamax.communityservice.Repository.PostRepository;
import com.gamax.communityservice.TDO.PostTDO;
import com.gamax.communityservice.TDO.UserDTO;
import feign.FeignException;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PostService {
    @Autowired
    private UserServiceClient userServiceClient;
    @Autowired
    private PostRepository postRepository;
    @Autowired
    private AssetRepository assetRepository;
    public Post getPostById(Long postId) {
        return (postRepository.findById(postId).orElse(null));
    }
    public Post createPost(Post post){
        if(post==null)
            throw new IllegalArgumentException("Post cannot be null");
        UserDTO user=null;
        try {
            user = userServiceClient.getUserById(post.getPublisherId());
        }catch (Exception e){
            throw new RuntimeException(e);
        }
        if (user==null)
            throw new RuntimeException("User doesn't exist");
        post.setPostId(null);
        post.setReactions(new ArrayList<>());
        if(!post.getAssets().isEmpty())
            {
                //TODO: handle upload assets
                post.setAssets(new ArrayList<>());
            }
        return postRepository.save(post);
    }
    public Post updatePost(Long postId, Post updatedPost) {
         Post oldPost = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found,arja3 ghodwa")
                );
         Post temp=new Post();
         BeanUtils.copyProperties(oldPost,temp);
         BeanUtils.copyProperties(updatedPost,oldPost);
         oldPost.setReactions(temp.getReactions());
         oldPost.setCommunity(temp.getCommunity());
         oldPost.setAssets(temp.getAssets());
         oldPost.setPostId(temp.getPostId());
         return postRepository.save(oldPost);
    }


    public boolean deletePost(Long postId) {
        Optional<Post> post= postRepository.findById(postId);
        if(!post.isPresent())
            return false;
        postRepository.deleteById(postId);
        return true;
    }

    public List<Post> getPostsByCommunity(Long communityId) {
        return postRepository.findPostsByCommunityId(communityId);
    }
    public PostTDO PostTDOConverter(Post post) {
        UserDTO user=null;
        List<UserDTO>reactions=new ArrayList<>();
        try{
            user= userServiceClient.getUserById(post.getPublisherId());
            reactions=userServiceClient.getUsersByIds(post.getReactions());
        }catch (FeignException e){
            System.err.println("POSTTDOConverter: unable to connect to user-Service:\n"+e.getMessage());
        }
        return PostTDO.builder()
                .postId(post.getPostId())
                .title(post.getTitle())
                .publisher(user)
                .creationDate(post.getCreationDate())
                .content(post.getContent())
                .reactions(reactions)
                .assets(post.getAssets())
                .build();
    }

    public Post addPost(Long postId, List<String> assetUrl) {
        Post post=postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found,arja3 ghodwa")
                );
        List<Asset>assets=new ArrayList<Asset>();
        for (String asset:assetUrl){
            assets.add(new Asset(
                    null,
                    new Date(),
                    asset
            ));
        }
        post.getAssets().addAll(assets);
        return postRepository.save(post);
    }
    public  boolean deleteAssetFromPost(Long postId,Long assetId){
        Post post=postRepository.findById(postId).orElseThrow(
                ()-> new RuntimeException("Post not found")
        );
        try {
            Asset asset = post.getAssets().stream()
                    .filter(asset1 -> asset1.getAssetId() == assetId)
                    .findFirst()
                    .orElseThrow(()->new RuntimeException("asset not found"))
                    ;
            post.getAssets().remove(asset);
            postRepository.save(post);
            assetRepository.delete(asset);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
        return true;
    }

    public boolean addReaction(Long postId, Long userId) {
        UserDTO userDTO=null;
        try {
            userDTO = userServiceClient.getUserById(userId);
        }catch (Exception e) {
            System.err.println("" + e.getMessage());
        }
        if(userDTO==null)return false;

        Post post=postRepository.findById(postId).orElse(null);
        if (post==null||post.getReactions().contains(userId)){
            return false;
        }
            post.getReactions().add(userId);//userId object (Long)!!!! (mouch indice)
        return postRepository.save(post)!=null;
    }

    public Boolean removeReaction(Long postId, Long userId) {
        UserDTO userDTO = null;
        try {
            userDTO = userServiceClient.getUserById(userId);
        }catch (Exception e){
            System.err.println(""+e.getMessage());
        }
        if (userDTO==null)return false;
        Post post=postRepository.findById(postId).orElse(null);
        if (post==null){
            System.err.println("Post unavailable\n");
            return false;
        }return  post.getReactions().remove(userId)&&postRepository.save(post)!=null;
    }
}
