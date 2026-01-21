package com.bss.j11p;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileReadWrite {

	public static void main(String[] args) throws IOException {
		Path path = Path.of("test.txt");

        Files.writeString(path, "Hello Java 11!, Welcome BSK. \n Biruduraju Sudhamsh Kumar");
        
        String content = Files.readString(path);

        System.out.println(content);
	}

}
