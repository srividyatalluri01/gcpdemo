package com.example.gcpdemo;

import java.util.List;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.view.RedirectView;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@RestController
public class MessageController {

	@Autowired
	private MyGcpDemoApplication.PubsubOutboundGateway messagingGateway;
	@Autowired
	private MongoClientAtlas mongoClientAtlas;

	@PostMapping("/postMessage")
	public String publishMessage(@RequestBody Message msg) {
		ObjectMapper objectMapper = new ObjectMapper();
		String message;
		try {
			message = objectMapper.writeValueAsString(msg);
			messagingGateway.sendToPubsub(message);
			System.out.println("Message sucessfully inserted into Topic" + message);

		} catch (JsonProcessingException e) {
			e.printStackTrace();
			return "Message Failed";
		}

		return "Message sucessfully inserted into Topic";
	}

	@GetMapping("/documents")
	public List<Document> getAllDocuments() {
		return mongoClientAtlas.getAllDocuments();
	}

}
