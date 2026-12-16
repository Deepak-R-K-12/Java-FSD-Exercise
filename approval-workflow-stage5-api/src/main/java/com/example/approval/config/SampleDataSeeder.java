package com.example.approval.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.bson.BsonArray;
import org.bson.Document;
import org.bson.codecs.DecoderContext;
import org.bson.codecs.DocumentCodec;
import org.bson.json.JsonReader;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Component;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Seeds sample-data/users.json and sample-data/requests.json into MongoDB when empty.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class SampleDataSeeder implements ApplicationRunner {

    private final MongoTemplate mongoTemplate;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        seedCollection("users", Path.of("sample-data", "users.json"));
        seedCollection("requests", Path.of("sample-data", "requests.json"));
    }

    private void seedCollection(String collectionName, Path file) throws Exception {
        if (!Files.exists(file)) {
            return;
        }
        var collection = mongoTemplate.getCollection(collectionName);
        if (collection.countDocuments() > 0) {
            return;
        }
        String json = Files.readString(file);
        BsonArray array = BsonArray.parse(json);
        DocumentCodec codec = new DocumentCodec();
        List<Document> docs = array.stream()
                .map(val -> codec.decode(new JsonReader(val.asDocument().toJson()), DecoderContext.builder().build()))
                .toList();
        if (!docs.isEmpty()) {
            collection.insertMany(docs);
            log.info("Seeded {} documents into '{}'", docs.size(), collectionName);
        }
    }
}
