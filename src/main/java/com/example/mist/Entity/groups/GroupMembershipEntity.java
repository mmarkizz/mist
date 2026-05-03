package com.example.mist.Entity.groups;

import com.example.mist.enums.GroupRole;
import com.example.mist.enums.MembershipStatus;
import com.example.mist.Entity.identity.BaseEntity;
import com.example.mist.Entity.identity.UserEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(
        name = "group_memberships",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_group_membership", columnNames = {"group_id", "user_id"})
        }
)
@Getter
@Setter
@NoArgsConstructor
public class GroupMembershipEntity extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "group_id", nullable = false)
    private GroupChatEntity group;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 32)
    private GroupRole role = GroupRole.MEMBER;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 32)
    private MembershipStatus status = MembershipStatus.ACTIVE;

    @Column(name = "joined_at", nullable = false)
    private Instant joinedAt = Instant.now();

    @Column(name = "left_at")
    private Instant leftAt;
}
