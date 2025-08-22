package com.example.metricstestproject.repository;

import com.example.metricstestproject.model.entity.FirebaseEvent;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public interface FireBaseEventRepository extends MongoRepository<FirebaseEvent, String> {

    List<FirebaseEvent> findByEventName(String eventName);

    Long countByEventName(String eventName);
    Long countByDevice(String device);
    Long countByCountry(String country);

    @Query(value = "{'timestamp': {$gte: ?0, $lt: ?1}}", fields = "{'userId': 1}")
    List<FirebaseEvent> findUsersByDateRange(LocalDateTime start, LocalDateTime end);

    default List<String> findDistinctUsersByDate(LocalDate date) {
        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = start.plusDays(1);
        return findUsersByDateRange(start, end)
                .stream()
                .map(FirebaseEvent::getUserId)
                .distinct()
                .collect(Collectors.toList());
    }

    @Aggregation(pipeline = {
            "{ $group: { _id: '$country', count: { $addToSet: '$userId' } } }",
            "{ $project: { _id: 0, country: '$_id', usersCount: { $size: '$count' } } }"
    })
    List<CountryCount> countUsersByCountry();

    interface CountryCount {
        String getCountry();
        int getUsersCount();
    }

}
