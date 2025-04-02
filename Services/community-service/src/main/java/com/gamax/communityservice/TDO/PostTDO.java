package com.gamax.communityservice.TDO;
import com.gamax.communityservice.Entity.Asset;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import java.util.Date;
import java.util.List;
@Builder
@Getter
@Setter
public class PostTDO {
    private Long postId;
    private String title;
    private UserDTO publisher;
    private Date creationDate;
    private String content;
    private List<UserDTO> reactions;
    private List<Asset>assets;

}
