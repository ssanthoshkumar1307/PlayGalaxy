
package com.communityandengagement.community.events.service;

import com.communityandengagement.community.events.entity.Event;
import com.communityandengagement.community.events.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    // Get all events
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    // Add a new event
    public Event addEvent(Event event) {
        return eventRepository.save(event);
    }

    // Update an existing event
    public Event updateEvent(String id, Event updatedEvent) {

        return eventRepository.findById(id).map(event -> {

            event.setTitle(updatedEvent.getTitle());
            event.setDescription(updatedEvent.getDescription());
            event.setGameName(updatedEvent.getGameName());
            event.setEventDate(updatedEvent.getEventDate());
            event.setLocation(updatedEvent.getLocation());
            event.setOrganizer(updatedEvent.getOrganizer());
            event.setStatus(updatedEvent.getStatus());

            return eventRepository.save(event);

        }).orElse(null);
    }

    // Delete an event
    public boolean deleteEvent(String id) {

        if (!eventRepository.existsById(id)) {
            return false;
        }

        eventRepository.deleteById(id);
        return true;
    }
}
