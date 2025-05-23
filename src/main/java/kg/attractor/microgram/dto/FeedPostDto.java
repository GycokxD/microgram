package kg.attractor.microgram.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FeedPostDto {
    private Long id;
    private String imageUrl;
    private String caption;
    private LocalDateTime createdAt;
    private int likeCount;
    private boolean LikedByCurrentUser;
    private String userUsername;
    private String userFullName;
    private String userAvatarUrl;
}