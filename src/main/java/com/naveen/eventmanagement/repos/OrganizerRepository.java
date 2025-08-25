package com.naveen.eventmanagement.repos;


import com.naveen.eventmanagement.entities.Organizer;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface OrganizerRepository extends PagingAndSortingRepository<Organizer, Long> {

}
