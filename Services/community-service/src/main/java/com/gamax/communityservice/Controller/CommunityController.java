package com.gamax.communityservice.Controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gamax.communityservice.Entity.Community;
import com.gamax.communityservice.Service.CommunityService;
import com.gamax.communityservice.TDO.CommunityDTO;
import jakarta.ws.rs.core.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/community")
public class CommunityController {
    @Autowired
    private CommunityService communityService;
    @Autowired
    private ObjectMapper objectMapper;
    @GetMapping
    public ResponseEntity<List<CommunityDTO>>getCommunities(){
        return ResponseEntity.ok().body(
            communityService.getCommunitiesTDO()
        );
    }
    @PostMapping("/add")
    public ResponseEntity<Community>addCommunity(@RequestBody String request){
        try {//TODO: Traitement mta3 upload image.
            Community community = objectMapper.readValue(request, Community.class);
            return ResponseEntity.status(201).body(communityService.addCommunity(community));
        } catch (Exception e) {
            throw new RuntimeException("Failed to deserialize JSON payload: " + e.getMessage(), e);
        }
    }
    @PostMapping("/add/{type}")
    public ResponseEntity<Community>addUserToCommunity(@PathVariable String type,@RequestBody Map<String,Long> request){
    try{
        Long community=request.get("communityId");
        Long userId=request.get("userId");
        return ResponseEntity.ok().body(
            communityService.addUserToCommunity(community,userId,type)
        );
    }catch (RuntimeException  e) {throw new RuntimeException("" + e.getMessage(), e);}
    }
    @PutMapping("/update")
    public ResponseEntity<Community>updateCommunity(@RequestBody String request){
        try{
            Community community=objectMapper.readValue(request, Community.class);
            return ResponseEntity.status(201).body(communityService.updateCommunity(community));
        }catch (Exception e){
            throw new RuntimeException("Failed to deserialize JSON payload: " + e.getMessage(), e);
        }
    }
    @DeleteMapping("/delete")
    public ResponseEntity deleteCommunity(@RequestBody Community community){
        return ResponseEntity.ok().body(communityService.deleteCommunity(community.getId()));
    }
    @DeleteMapping("delete/{type}")
    public ResponseEntity<Community>removeUserFromCommunity(@PathVariable String type,@RequestBody Map<String,Long>request){
        try{
            Long community=request.get("communityId");
            Long userId=request.get("userId");
            return ResponseEntity.ok().body(
                    communityService.deleteUserToCommunity(community,userId,type)
            );
        }catch (RuntimeException  e) {throw new RuntimeException("" + e.getMessage(), e);}

    }
    @GetMapping("/{communityId}")
    public ResponseEntity<CommunityDTO>getCommunity(@PathVariable Long communityId) {
        CommunityDTO communityDTO = communityService.getCommunityTDOById(communityId);
        return ResponseEntity.ok(communityDTO);
    }//*




    @DeleteMapping("/remove-user/{userId}")
    public ResponseEntity<Boolean>cascadedelete(@PathVariable Long userId) { //methode non optimal
        communityService.removeAdminFromCommunities(userId);                //tnajem ta3mel fonction wahda wt7out il communities quelque soit il user ykoun feha admin walla member fi
        communityService.removeMemberFromCommunities(userId);                  // hashtable wtparkouri (testi ken il user admin akahaw walla member akahaw walla both)
        return ResponseEntity.ok().body(true);                      // fil 7alet il koul bich yetfase5
    }//*/

}
