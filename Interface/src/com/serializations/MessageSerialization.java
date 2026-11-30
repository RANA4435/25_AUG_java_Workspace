package com.serializations;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class MessageSerialization {
	public void serializeMsg(Message message) throws IOException {
		FileOutputStream fio = new FileOutputStream("Message.ser");
		
		ObjectOutputStream obj = new ObjectOutputStream(fio);
		
		obj.writeObject(message);
		obj.close();
	}

}
