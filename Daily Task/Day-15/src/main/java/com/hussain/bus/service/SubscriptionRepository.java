
package com.hussain.bus.service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import com.hussain.bus.model.Subscription;

public class SubscriptionRepository {

    private final Map<Integer, Subscription> subscriptions =
            new HashMap<>();

    public void save(Subscription subscription) {
        subscriptions.put(
                subscription.getSubscriptionId(),
                subscription
        );
    }

    public Optional<Subscription> findById(int id) {
        return Optional.ofNullable(
                subscriptions.get(id)
        );
    }
}
