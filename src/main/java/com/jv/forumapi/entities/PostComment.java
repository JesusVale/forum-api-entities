package com.jv.forumapi.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor @NoArgsConstructor
@Getter @Setter
@Table(name = "post_comments")
public class PostComment extends DateEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer commentId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "root_post")
    private Post rootPost;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "comment_post")
    private PostComment commentPost;

    private String content;

}
