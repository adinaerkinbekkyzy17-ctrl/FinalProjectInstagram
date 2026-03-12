package peaksoft.finalprojectinstagram.service;


import peaksoft.finalprojectinstagram.dto.like.LikeResponse;

public interface LikeService {
    LikeResponse toggleLike(Long postId); // Лайк кошуу же алып салуу
}