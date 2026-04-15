package com.almeida.socialsyncbe.infrastructure.dto;

import com.almeida.socialsyncbe.domain.enums.Category;
import com.almeida.socialsyncbe.domain.enums.CountryCode;
import com.almeida.socialsyncbe.domain.enums.WeekDays;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public record EventDTO(
        String eventId,
        String city,
        String description,
        String location,
        String name,
        List<String> keywords,
        Category category,
        CountryCode countryCode,
        String host,
        boolean recurring,
        LocalDate date,
        WeekDays weekday,
        LocalTime startsAt,
        LocalTime endsAt,
        int capacity,
        List<String> images
) {
}
