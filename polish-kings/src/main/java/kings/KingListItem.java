package kings;

import java.util.UUID;

// Lab 5, task 1: collection read DTO of a king - one element of the JSON arrays of GET /api/kings
// and GET /api/dynasties/{dynastyId}/kings
public record KingListItem(UUID id, String name) {}
