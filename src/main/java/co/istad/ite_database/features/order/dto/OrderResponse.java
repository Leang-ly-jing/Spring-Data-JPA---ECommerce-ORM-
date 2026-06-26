package co.istad.ite_database.features.order.dto;



import java.time.LocalDateTime;

import java.util.UUID;

public record OrderResponse(
    UUID id,
    String customerId,
    Float discount,
    String address,
    String remark,
    Boolean status,
    LocalDateTime orderedAt,
    Boolean isDeleted
) {
}
