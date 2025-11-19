package org.vote.voteservice.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.hateoas.PagedModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.vote.voteservice.model.Voter;

@FeignClient(name = "voter-service",url = "")
public interface VoterRestClient {
    @GetMapping("/voters/{id}")
    public Voter getVoterById(@PathVariable Long id);


    @GetMapping("/voters")
    PagedModel<Voter> getVoters();
}
