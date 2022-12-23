package org.liu.mongo;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.junit.Test;

/**
 * @Author lzs
 * @Date 2022/12/9 18:06
 **/
public class FindTest {

    String uri = "mongodb://root:123456@127.0.0.1:27017/admin";
    String databaseName = "test";

    @Test
    public void find(){
        MongoClient mongoClient = MongoClients.create(uri);
        MongoDatabase database = mongoClient.getDatabase(databaseName);
        MongoCollection<Document> collection = database.getCollection("movies");
        collection.find().first();
    }

}
