package com.gamax.communityservice.Entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Community implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    @Column(length = 1000)
    private  String description;
    @Column(name = "image_url")
    private String imageUrl;
    @Temporal(TemporalType.DATE)
    private Date creationDate;
    @ElementCollection
    private List<Long> adminIds=new ArrayList<>();
    @ElementCollection
    private List<Long> memberIds=new ArrayList<>();
    @OneToMany(mappedBy = "community",cascade = CascadeType.ALL,orphanRemoval = true)
    @Column(name = "Post_id")
    @JsonManagedReference
    private List<Post>posts=new ArrayList<>();


}
