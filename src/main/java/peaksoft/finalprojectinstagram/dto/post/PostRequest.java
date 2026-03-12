package peaksoft.finalprojectinstagram.dto.post;

public record PostRequest(
        String title,
        String description,
        String image
) {}