package com.democracy.hhrr.infrastructure.repository.neo4j;

import java.util.List;
import com.democracy.hhrr.domain.models.Street;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.config.EnableNeo4jRepositories;
import org.springframework.data.neo4j.repository.query.Query;

@EnableNeo4jRepositories
public interface StreetN4jRepository extends Neo4jRepository<Street, String> {
    @Query("MATCH (b:Book)<-[rel:WRITTEN_FOR]-(r:Review) " +
            "WHERE r.id IN $reviewIds " +
            "OPTIONAL MATCH (b)<-[rel2:AUTHORED]-(a:Author) " +
            "RETURN b, collect(rel), collect(r), collect(rel2), collect(a);")
    List<Street> findStreets(List<String> reviewIds);
}
