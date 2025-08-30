package com.jv.forumapi.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@Table(name = "follow_users")
public class FollowUsers {

    @EmbeddedId
    private FollowUsersId id;

}
