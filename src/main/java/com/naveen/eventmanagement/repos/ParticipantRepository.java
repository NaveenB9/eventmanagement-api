package com.naveen.eventmanagement.repos;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.naveen.eventmanagement.entities.Participant;

public interface ParticipantRepository extends PagingAndSortingRepository<Participant, Long> {

}
