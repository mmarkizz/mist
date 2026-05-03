package com.example.mist.Entity.groups;

import com.example.mist.enums.GroupStatus;
import com.example.mist.enums.GroupType;
import com.example.mist.Entity.identity.BaseEntity;
import com.example.mist.Entity.identity.UserEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "group_chats")
@Getter
@Setter
@NoArgsConstructor
public class GroupChatEntity extends BaseEntity {

    @Column(nullable = false, length = 128)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 32)
    private GroupType type = GroupType.PRIVATE;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 32)
    private GroupStatus status = GroupStatus.ACTIVE;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "created_by", nullable = false)
    private UserEntity createdBy;
}
