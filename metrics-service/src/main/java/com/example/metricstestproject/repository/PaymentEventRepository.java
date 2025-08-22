package com.example.metricstestproject.repository;

import com.example.metricstestproject.model.entity.PaymentEvent;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.math.BigDecimal;
import java.util.List;

public interface PaymentEventRepository extends MongoRepository<PaymentEvent, String> {

    @Aggregation(pipeline = {
            "{ $match: { status: 'SUCCESS' } }",
            "{ $group: { _id: null, total: { $sum: '$amount' } } }"
    })
    Double  getTotalRevenue();

    @Aggregation(pipeline = {
            "{ $match: { status: 'SUCCESS' } }",
            "{ $group: { _id: '$type', total: { $sum: '$amount' } } }"
    })
    List<RevenueByType> getRevenueByType();

    @Aggregation(pipeline = {
            "{ $group: { _id: '$tariff', count: { $sum: 1 } } }"
    })
    List<TariffDistribution> getTariffDistribution();

    @Aggregation(pipeline = {
            "{ $match: { status: 'SUCCESS' } }",
            "{ $group: { _id: null, total: { $sum: '$amount' }, users: { $addToSet: '$userId' } } }",
            "{ $project: { arppu: { $divide: ['$total', { $size: '$users' }] } }}"
    })
    Double  getARPPU();

    Long countByStatus(PaymentEvent.PaymentStatus status);

    interface RevenueByType {
        PaymentEvent.PaymentType getType();
        Double  getTotal();
    }

    interface TariffDistribution {
        PaymentEvent.TariffPlan getTariff();
        Long getCount();
    }

}
