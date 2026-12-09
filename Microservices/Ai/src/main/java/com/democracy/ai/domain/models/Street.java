package com.democracy.ai.domain.models;


import com.democracy.ai.domain.enums.StreetType;
import lombok.*;
import lombok.experimental.Accessors;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;

@ToString
@Getter
@Setter
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode
@Node("Street")
public class Street {

    @Id
    private String      streetId;
    private String 		streetName;
    private StreetType  streetType;
}
