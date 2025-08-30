package com.jv.forumapi.entities;

import com.jv.forumapi.enums.Tag;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Entity
@Getter @Setter
@Table(name = "posts")
public class Post extends DateEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer postId;

    private String title;

    private String content;

    @ElementCollection(targetClass = Tag.class)
    @CollectionTable(
            name = "post_tag",
            joinColumns = @JoinColumn(name = "post_id")
    )
    @Enumerated(EnumType.STRING)
    @Column(name = "tag")
    private Set<Tag> tags;

}
