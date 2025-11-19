package org.vote.voteservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.vote.voteservice.entities.Vote;

public interface VoteRepository extends JpaRepository<Vote, Long> {
}
