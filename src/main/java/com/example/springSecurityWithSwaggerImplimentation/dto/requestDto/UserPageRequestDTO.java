package com.example.springSecurityWithSwaggerImplimentation.dto.requestDto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserPageRequestDTO  {

    // Pagination
    private int page = 0;       // Default page number
    private int size = 5;       // Default page size

    // Sorting
    private String sortBy = "id";       // Field to sort by
    private String direction = "asc";   // Sort direction: "asc" or "desc"

    // Optional filtering
    private String byName;       // Filter by username
    private String byRole;       // Filter by role

}
