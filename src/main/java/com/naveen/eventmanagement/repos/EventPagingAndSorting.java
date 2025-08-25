package com.naveen.eventmanagement.repos;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import com.naveen.eventmanagement.entities.Event;

import java.time.ZoneId;



public interface EventPagingAndSorting extends PagingAndSortingRepository<Event, Long> {
	
	//List<Event> findByName(@Param("name") String name);
	
	Page<Event>  findByName(@Param("name") String name, Pageable pageable);
	
    Page<Event> findByNameAndZoneId(@Param("name") String name, @Param("zoneId") ZoneId zoneId, Pageable pageable);

	Event findOne(Long id);

	
	
}
