package peaksoft.finalprojectinstagram.pagination;

import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
public class PaginationResponse<T> {

    private List<T> content;
    private int page;
    private int totalPages;
    private long totalElements;

}