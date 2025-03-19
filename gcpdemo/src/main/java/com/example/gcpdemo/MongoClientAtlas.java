package com.example.gcpdemo;

import java.util.ArrayList;
import java.util.List;

import org.bson.Document;
import org.springframework.stereotype.Component;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;

@Component
public class MongoClientAtlas {

	static MongoClient mongoClientCon;

	public String addMessage(String message) {
		String uri = "mongodb+srv://srividyatalluri01:YtLwcdJTMoAusfGd@cluster1.wdkdh.mongodb.net/?retryWrites=true&w=majority&appName=Cluster1";
		MongoClient mongoClient = MongoClients.create(uri);

		MongoDatabase database = mongoClient.getDatabase("sample_mflix");
		MongoCollection<Document> collection = database.getCollection("pubsubmessages");
		Document userDocument = Document.parse(message);

		// Insert the document into the collection
		collection.insertOne(userDocument);

		mongoClient.close();
		return "Sucessfully inserted into MongoDB";

	}

	public List<Document> getAllDocuments() {
		String uri = "mongodb+srv://srividyatalluri01:YtLwcdJTMoAusfGd@cluster1.wdkdh.mongodb.net/?retryWrites=true&w=majority&appName=Cluster1";
		MongoClient mongoClient = MongoClients.create(uri);

		MongoDatabase database = mongoClient.getDatabase("sample_mflix");
		MongoCollection<Document> collection = database.getCollection("pubsubmessages");

		List<Document> documents = new ArrayList<>();

		// Fetch all documents
		try (MongoCursor<Document> cursor = collection.find().iterator()) {
			while (cursor.hasNext()) {
				documents.add(cursor.next());
			}
		}
		mongoClient.close();
		return documents;
	}

}
