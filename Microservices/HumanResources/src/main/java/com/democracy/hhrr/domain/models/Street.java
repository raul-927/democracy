package com.democracy.hhrr.domain.models;


import com.democracy.hhrr.domain.enums.StreetType;
import lombok.*;
import lombok.experimental.Accessors;
import org.springframework.data.neo4j.core.schema.Id; // o org.springframework.data.annotation.Id
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.GeneratedValue;

import java.util.UUID;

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
