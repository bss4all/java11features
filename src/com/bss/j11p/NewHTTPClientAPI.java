package com.bss.j11p;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class NewHTTPClientAPI {

	public static void main(String[] args) {
		// New HTTP Client API introduced in Java 11
		// This is just a placeholder to demonstrate the class structure.
		System.out.println("New HTTP Client API is available in Java 11 and above.");
		
		HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://jsonplaceholder.typicode.com/posts/1"))
                .build();

        HttpResponse<String> response = null;
		try {
			response = client.send(request, HttpResponse.BodyHandlers.ofString());
		} catch (IOException | InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        System.out.println(response.body());

		
	}

}
