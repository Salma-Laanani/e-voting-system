package org.vote.resultservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.vote.resultservice.entities.VoteResult;

public interface VoteResultRepository extends JpaRepository<VoteResult,String> {
}
