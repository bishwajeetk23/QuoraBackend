package com.example.Quora_Backend.configuations;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.EnableReactiveMongoAuditing;

@Configuration
@EnableReactiveMongoAuditing
public class MongoConfig {
    // this can also be annotated at root class like other projects for JPA auditing but we can also create config like this.
}
