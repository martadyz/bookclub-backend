package com.apps.bookclub.dtos;

import java.time.LocalDate;

public record MemberRatingsResponse(Long id,
                                    Long bookId,
                                    String bookTitle,
                                    LocalDate meetingDate,
                                    Double score) {
}
