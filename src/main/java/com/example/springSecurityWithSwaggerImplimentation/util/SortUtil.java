package com.example.springSecurityWithSwaggerImplimentation.util;

import org.springframework.data.domain.Sort;

public class SortUtil {
    /**
     * Returns Sort object dynamically based on field + direction
     */
    public static Sort getSort(String sortBy, String direction) {
        if (sortBy == null || sortBy.isBlank()) sortBy = "id";
        if (direction == null || direction.isBlank()) direction = "asc";

        return direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
    }
}
