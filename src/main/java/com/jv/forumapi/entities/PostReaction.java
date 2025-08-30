package com.jv.forumapi.entities;

import com.jv.forumapi.enums.Reaction;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@Table(name = "post_reactions")
public class PostReaction {

    @EmbeddedId
    PostReactionId postReactionId;

    @Enumerated(EnumType.STRING)
    @Column(name = "reaction_type")
    private Reaction reaction;

}
