package com.naveen.eventmanagement.repos;

import java.time.ZoneId;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.naveen.eventmanagement.entities.Event;

public interface EventCrudRepository extends CrudRepository<Event, Long> {
	
    Page<Event>  findByName(@Param("name") String name, Pageable pageable);
	
    Page<Event> findByNameAndZoneId(@Param("name") String name, @Param("zoneId") ZoneId zoneId, Pageable pageable);

}
