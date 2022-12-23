package org.liu.mongo;

import com.mongodb.BasicDBObject;
import com.mongodb.MongoException;
import com.mongodb.client.*;
import com.mongodb.client.model.Projections;
import com.mongodb.client.model.Sorts;
import org.bson.BsonArray;
import org.bson.BsonDocument;
import org.bson.BsonInt64;
import org.bson.Document;
import org.bson.conversions.Bson;

import static com.mongodb.client.model.Filters.eq;

/**
 * @Author lzs
 * @Date 2022/11/30 16:55
 **/
public class RunCommandTest {

    public static void main(String[] args) {
        find0();
    }

    public static void testLog(){

    }

    public static void find2() {
        // Replace the uri string with your MongoDB deployment's connection string
        String uri = "mongodb://root:123456@127.0.0.1:27017/admin";
        try (MongoClient mongoClient = MongoClients.create(uri)) {
            MongoDatabase database = mongoClient.getDatabase("test");
            MongoCollection<Document> collection = database.getCollection("movies");
            Bson projectionFields = Projections.fields(
                    Projections.include("title", "imdb"),
                    Projections.excludeId());
            Document doc = collection.find(eq("title", "The Room"))
                    .projection(projectionFields)
                    .sort(Sorts.descending("imdb.rating"))
                    .first();
            if (doc == null) {
                System.out.println("No results found.");
            } else {
                System.out.println(doc.toJson());
            }
        }
    }

    public static void find0() {
        String uri = "mongodb://root:123456@127.0.0.1:27017/admin";
        try (MongoClient mongoClient = MongoClients.create(uri)) {
            MongoDatabase database = mongoClient.getDatabase("test");
            try {
                BasicDBObject dbObject = BasicDBObject.parse("{type: 'sex movie', runtime: {$gte: 110}}");
                Bson projectionFields = Projections.fields(
                        Projections.include("title", "type", "runtime"),
                        Projections.excludeId());
                FindIterable<Document> iterable = database.getCollection("movies").find(dbObject).projection(projectionFields);
                MongoCursor<Document> iterator = iterable.iterator();
                while (iterator.hasNext()) {
                    Document document = iterator.next();
                    System.out.println(document.toJson());
                }
            } catch (MongoException me) {
                System.err.println("An error occurred: " + me);
            }
        }
    }

    public static void find() {
        String uri = "mongodb://root:123456@127.0.0.1:27017/admin";
        try (MongoClient mongoClient = MongoClients.create(uri)) {
            MongoDatabase database = mongoClient.getDatabase("test");
            try {
                BasicDBObject dbObject = new BasicDBObject();
                dbObject.put("find", "movies");
                dbObject.put("filter", BasicDBObject.parse("{type: 'sex movie', runtime: {$gte: 110}}"));
                dbObject.put("projection", BsonDocument.parse("{title: 1, runtime: 1, type: 1}"));
                Document document = database.runCommand(dbObject);
                System.out.println(document.toJson());
                Document cursor = (Document) document.get("cursor");
                Object firstBatch = cursor.get("firstBatch");
                System.out.println(firstBatch);
            } catch (MongoException me) {
                System.err.println("An error occurred: " + me);
            }
        }
    }

    public static void aggregate() {
        // Replace the uri string with your MongoDB deployment's connection string
        String uri = "mongodb://root:123456@127.0.0.1:27017/admin";
        try (MongoClient mongoClient = MongoClients.create(uri)) {
            MongoDatabase database = mongoClient.getDatabase("test");
            try {
                BasicDBObject dbObject = new BasicDBObject();
                dbObject.put("aggregate", "movies");
                dbObject.put("pipeline", BsonArray.parse("[{$group:{_id:'$type',count:{$sum:1}}}]"));
                dbObject.put("cursor", BsonDocument.parse("{}"));
                Document commandResult = database.runCommand(dbObject);
                System.out.println("aggregate: " + commandResult.toJson());
                System.out.println(commandResult.get("cursor"));
            } catch (MongoException me) {
                System.err.println("An error occurred: " + me);
            }
        }
    }

    public static void usersInfo() {
        // Replace the uri string with your MongoDB deployment's connection string
        String uri = "mongodb://root:123456@127.0.0.1:27017/test";
        try (MongoClient mongoClient = MongoClients.create(uri)) {
            MongoDatabase database = mongoClient.getDatabase("test");
            try {
                Bson command = new BsonDocument("usersInfo", new BsonInt64(1));
                Document commandResult = database.runCommand(command);
                System.out.println("usersInfo: " + commandResult.toJson());
            } catch (MongoException me) {
                System.err.println("An error occurred: " + me);
            }
        }
    }

    public static void dbStats() {
        // Replace the uri string with your MongoDB deployment's connection string
        String uri = "mongodb://root:123456@127.0.0.1:27017/test";
        try (MongoClient mongoClient = MongoClients.create(uri)) {
            MongoDatabase database = mongoClient.getDatabase("test");
            try {
                Bson command = new BsonDocument("dbStats", new BsonInt64(1));
                Document commandResult = database.runCommand(command);
                System.out.println("dbStats: " + commandResult.toJson());
            } catch (MongoException me) {
                System.err.println("An error occurred: " + me);
            }
        }
    }

}
