package com.example.mist.Entity.chat;

import com.example.mist.enums.MessageType;
import com.example.mist.Entity.identity.BaseEntity;
import com.example.mist.Entity.identity.DeviceEntity;
import com.example.mist.Entity.identity.UserEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(
        name = "messages",
        indexes = {
                @Index(name = "idx_messages_chat_id", columnList = "chat_id"),
                @Index(name = "idx_messages_chat_sequence", columnList = "chat_id, server_sequence", unique = true)
        }
)
@Getter
@Setter
@NoArgsConstructor
public class MessageEntity extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "chat_id", nullable = false)
    private ChatEntity chat;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sender_user_id", nullable = false)
    private UserEntity senderUser;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sender_device_id", nullable = false)
    private DeviceEntity senderDevice;

    @Lob
    @Column(nullable = false)
    private String ciphertext;

    @Enumerated(EnumType.STRING)
    @Column(name = "message_type", nullable = false, length = 16)
    private MessageType messageType = MessageType.TEXT;

    @Column(name = "client_message_id", nullable = false, length = 128)
    private String clientMessageId;

    @Column(name = "server_sequence", nullable = false)
    private Long serverSequence;

    @Column(name = "edited_at")
    private Instant editedAt;

    @Column(name = "deleted_at")
    private Instant deletedAt;
}
