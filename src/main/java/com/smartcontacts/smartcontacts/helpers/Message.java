package com.smartcontacts.smartcontacts.helpers;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Message {

    public static Object builder() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    private String content;
    @Builder.Default
    private MessageType type = MessageType.blue;
}
