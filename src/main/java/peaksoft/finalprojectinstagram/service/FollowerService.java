package peaksoft.finalprojectinstagram.service;


import peaksoft.finalprojectinstagram.entity.User;

import java.util.List;



public interface FollowerService {
    List<User> search(String query);
    String subscribe(Long userId); // "Подписаться" же "Отменить подписку"
    List<User> getAllSubscribersByUserId(Long userId);
    List<User> getAllSubscriptionsByUserId(Long userId);
}