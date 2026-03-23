package com.example.demo.repository;

import com.example.demo.model.Player;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;

public interface PlayerRepository extends MongoRepository<Player, String> {
    @Query("{ '_id': { $in: ?0 } }")
    List<Player> findByIds(List<String> ids);
}
