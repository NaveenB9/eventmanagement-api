package com.naveen.eventmanagement.repos;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.naveen.eventmanagement.entities.Venue;

public interface VenueRepository extends PagingAndSortingRepository<Venue, Long> {

}
