package peaksoft.finalprojectinstagram.service;


import peaksoft.finalprojectinstagram.dto.SimpleResponse;
import peaksoft.finalprojectinstagram.dto.post.PostRequest;
import peaksoft.finalprojectinstagram.dto.post.PostResponse;

import java.util.List;

public interface PostService {
    PostResponse save(PostRequest request);
    PostResponse findById(Long id);
    void update(Long id, PostRequest request);
    void deleteById(Long id);
    List<PostResponse> getUserFeed(); // Акыркы посттор биринчи
}

