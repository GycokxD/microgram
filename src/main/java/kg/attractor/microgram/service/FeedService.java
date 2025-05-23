package kg.attractor.microgram.service;

import kg.attractor.microgram.dto.FeedPostDto;

import java.util.List;

public interface FeedService {
    List<FeedPostDto> getFeedPosts(String email);
}
