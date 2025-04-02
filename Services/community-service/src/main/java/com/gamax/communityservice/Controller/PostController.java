package com.gamax.communityservice.Controller;

import com.gamax.communityservice.Entity.Asset;
import com.gamax.communityservice.Entity.Post;
import com.gamax.communityservice.Service.CommunityService;
import com.gamax.communityservice.Service.PostService;
import com.gamax.communityservice.TDO.UserDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/community/posts")
public class PostController {
    @Autowired
    private CommunityService communityService;
    @Autowired
    private PostService postService;
    // tnajem il endpoint hethi thizha lil CommunityController wtrod il url : /api/community/{communityId}/post} (khirr)
    @PostMapping("/{communityId}")
    public ResponseEntity<Post> createPost(@PathVariable Long communityId,
    //                                       @RequestParam("files") List<MultipartFile> files,
                                           @RequestBody Post post) {
        /*
        List<Asset> uploadedAssets = new ArrayList<>();
        //ba3d matuploadi il fichiet te5ou l emplacment mte3houm (moch l emplacement absoulu !!!!)
        for (MultipartFile file : files) {
            String fileUrl = uploadFile(file);
            Asset asset = new Asset();
            asset.setAsset_url(fileUrl);
            uploadedAssets.add(asset);
        }
        post.setAssets(uploadedAssets);
        Post savedPost = communityService.addPost(communityId, post);
        //*/
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(communityService.addPost(communityId, post)
                );
    }
    @GetMapping("/{postId}")
    public ResponseEntity<Post> getPostById(@PathVariable Long postId) {
        Optional<Post> post = Optional.ofNullable(postService.getPostById(postId));
        return post.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    //TODO: UpdatePost
    @PutMapping("/{postId}")
    public ResponseEntity<Post> updatePost(@PathVariable Long postId, @RequestBody Post updatedPost) {
        return ResponseEntity.ok(postService.updatePost(postId, updatedPost));
    }
    @DeleteMapping("/{postId}")
    public ResponseEntity<?> deletePost(@PathVariable Long postId) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(postService.deletePost(postId));
    }
    @GetMapping("/{communityId}/all")
    public ResponseEntity<List<?>> getAllPosts(@PathVariable Long communityId) {
        return ResponseEntity.ok(communityService.getPosts(communityId)
          /* tnajem tna7i --> */    .stream().map(postService::PostTDOConverter).collect(Collectors.toList())
        //*/
        );

    }
    //TODO: add Asset To Post
    @PostMapping("/{postId}/assets")
    public  ResponseEntity<?> addAssetToPost(
            @PathVariable Long postId
//          ,@RequestParam("files") List<MultipartFile> files,
            )
    {
        //parti mta3 il upload mta3 media
        List<String>asset_url= //7atithoum il lienet static (enti minba3 ki tuploadi il asset te5ou lien [ALERT: mouch absoulute path!!!])
                Arrays.asList(
                "dqslkjdlkqshd.mp4",
                "sqdjkqlsdmjqsd.png",
                "sdjlqksdj.png"
        );
        return  ResponseEntity.status(HttpStatus.CREATED)
                .body(postService.addPost(postId,asset_url));
    }
    @DeleteMapping("/{postId}/assets/{assetId}")
    public  ResponseEntity<?> deleteAssetFromPost(@PathVariable Long postId,@PathVariable Long assetId){
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(postService.deleteAssetFromPost(postId,assetId));
    }
    //TODO: add Reactions
    @PostMapping("/{postId}/reaction")
    public  ResponseEntity<Boolean> addReaction(@PathVariable Long postId, @RequestBody Map<String,Long>request){
        Long userId=request.get("userId");
        return  ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(postService.addReaction(postId,userId));
    }
    //TODO: undo Reactions
    @DeleteMapping("/{postId}/reaction")
    public  ResponseEntity<Boolean> undoReaction(@PathVariable Long postId, @RequestBody Map<String,Long>request){
        Long userId=request.get("userId");
        return  ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(postService.removeReaction(postId,userId));
    }
    //

}
