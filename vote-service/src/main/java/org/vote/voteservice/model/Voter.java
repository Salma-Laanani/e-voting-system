package org.vote.voteservice.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Voter {
    private Long id;
    private String firstName;
    private String lastName;
}
