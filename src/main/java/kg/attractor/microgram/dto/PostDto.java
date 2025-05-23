package kg.attractor.microgram.dto;

import lombok.*;


import java.time.LocalDateTime;
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PostDto {
    private Long id;
    private Long userId;
    private String imageUrl;
    private String caption;
    private LocalDateTime createdAt;
    private int likeCount;
    private boolean liked;
}
