
package com.communityandengagement.community.events.repository;

import com.communityandengagement.community.events.entity.Event;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EventRepository extends MongoRepository<Event, String> {

}
