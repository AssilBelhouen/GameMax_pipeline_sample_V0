package com.gamax.communityservice.Feign;

import com.gamax.communityservice.TDO.UserDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "USER-SERVICE")
public interface UserServiceClient {
    @PostMapping("/api/user/TDO/by-ids")
    List<UserDTO> getUsersByIds(@RequestBody List<Long> userIds);
    @GetMapping("/api/user/TDO/{userId}")
    UserDTO getUserById(@PathVariable("userId") Long userId);
}
