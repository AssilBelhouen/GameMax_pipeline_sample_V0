package com.gamax.communityservice.TDO;

import com.gamax.communityservice.Entity.Post;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Builder
@Getter
@Setter
public class CommunityDTO {
    private Long id;
    private String title;
    private  String description;
    private String imageUrl;

    private List<UserDTO> admins;
    private List<UserDTO> members;
    private List<PostTDO> posts;
    private Date creationDate;

}