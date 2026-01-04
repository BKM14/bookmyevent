package com.bfhl.bookmyevent.domain.dtos.search;

import com.bfhl.bookmyevent.domain.enums.Genre;
import com.bfhl.bookmyevent.domain.enums.Language;
import com.bfhl.bookmyevent.domain.models.Event;
import jakarta.persistence.criteria.Join;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;

public class EventSpecifications {

    public static Specification<Event> hasGenre(Genre genre) {
        return ((root, query, criteriaBuilder) ->
                genre == null ? null : criteriaBuilder.equal(root.get("genre"), genre));
    }

    public static Specification<Event> hasLanguage(Language language) {
        return (root, query, cb) ->
                language == null ? null : cb.equal(root.get("language"), language);
    }

    public static Specification<Event> isInCity(String city) {
        return (root, query, cb) -> {
            if (city == null) return null;

            Join<Object, Object> show = root.join("shows");
            Join<Object, Object> auditorium = show.join("auditorium");
            Join<Object, Object> venue = auditorium.join("venue");

            return cb.equal(venue.get("city"), city);
        };
    }

    public static Specification<Event> betweenDates(
            LocalDateTime start, LocalDateTime end) {

        return (root, query, cb) -> {
            if (start == null && end == null) return null;

            Join<Object, Object> show = root.join("shows");

            if (start != null && end != null) {
                return cb.between(show.get("startTime"), start, end);
            }
            if (start != null) {
                return cb.greaterThanOrEqualTo(show.get("startTime"), start);
            }
            return cb.lessThanOrEqualTo(show.get("startTime"), end);
        };
    }

}
