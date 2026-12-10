package com.democracy.ai.infrastructure.repository.neo4j;

import com.democracy.ai.domain.models.Street;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.config.EnableNeo4jRepositories;
import org.springframework.data.neo4j.repository.query.Query;

import java.util.List;

@EnableNeo4jRepositories
public interface StreetN4jRepository extends Neo4jRepository<Street, String> {
    @Query("MATCH (s:Street)\n" +
            "WHERE s.streetId IN $reviewIds\n" +
            "RETURN s\n")
    List<Street> findStreets(List<String> reviewIds);


    @Query("MATCH (s:Street)\n" +
            "RETURN s\n")
    List<Street>findAll();

    @Query("MATCH (s:Street)\n" +
            "RETURN count(s) AS totalRegistros\n")
    Integer selectCount();
}
