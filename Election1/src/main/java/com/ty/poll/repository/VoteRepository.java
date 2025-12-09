package com.ty.poll.repository;

import com.ty.poll.model.Vote;
import com.ty.poll.model.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VoteRepository extends JpaRepository<Vote, Long> {
    long countByCandidate(Candidate candidate);
    List<Vote> findByVoterId(Long voterId);
}
