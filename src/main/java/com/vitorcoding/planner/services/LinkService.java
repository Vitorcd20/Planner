package com.vitorcoding.planner.services;

import com.vitorcoding.planner.domain.link.Link;
import com.vitorcoding.planner.domain.link.LinkData;
import com.vitorcoding.planner.domain.link.LinkRequestPayload;
import com.vitorcoding.planner.domain.link.LinkResponse;
import com.vitorcoding.planner.repositories.LinkRepository;
import com.vitorcoding.planner.domain.trip.Trip;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class LinkService {

    @Autowired
    private LinkRepository repository;

    public LinkResponse registerLink(LinkRequestPayload payload, Trip trip){
        Link newLink = new Link(payload.title(), payload.url(), trip);

        this.repository.save(newLink);

        return new LinkResponse(newLink.getId());

    }

    public List<LinkData> getAllLinksFromTrip(UUID tripId){
        return this.repository.findByTripId(tripId).stream().map(link -> new LinkData(link.getId(), link.getTitle(), link.getUrl())).toList();
    }
}
