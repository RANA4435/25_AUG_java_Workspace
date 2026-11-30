package com.serializations;

import java.io.IOException;

public class Driver {

    public static void main(String[] args) {

        MessageSerialization msg =
                new MessageSerialization();

        Message messages =
                new Message("kamdev", "Kya ho rha hai");

        try {
            msg.serializeMsg(messages);
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}