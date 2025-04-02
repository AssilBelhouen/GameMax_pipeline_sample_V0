package com.gamax.communityservice.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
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
public class Post implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long postId;
    private String title;
    @Temporal(TemporalType.DATE)
    private Date creationDate;
    @Column(length = 1000)
    private String content;
    @Column(nullable = false)
    private Long publisherId;

    @ElementCollection
    private List<Long> reactions=new ArrayList<>();
    @ManyToOne
    @JoinColumn(name = "community_id")
    @JsonBackReference
    private Community community;
    @OneToMany(cascade = CascadeType.ALL,orphanRemoval = true)
    @Column(name = "asset_id")
    private List<Asset>assets=new ArrayList<>();


}
