package com.esgiG5.library_api.dto.response;

import java.util.List;

public record CategoryMsg(
        Long id,
        String name,
        String description,
        List<BookSummaryMsg> books
) {
    public record BookSummaryMsg(
            Long id,
            String title,
            String author,
            String isbn
    ) {
    }
}