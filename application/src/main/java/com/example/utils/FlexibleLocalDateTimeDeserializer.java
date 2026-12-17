package com.example.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeParseException;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.ValueDeserializer;

public class FlexibleLocalDateTimeDeserializer extends ValueDeserializer<LocalDateTime> {
  @Override
  public LocalDateTime deserialize(JsonParser parser, DeserializationContext context)
      throws JacksonException {

    String value = parser.getString();
    if (value == null || value.isBlank()) {
      return null;
    }
    value = value.trim();

    try {
      return convertToLocalDateTime(OffsetDateTime.parse(value));
    } catch (DateTimeParseException ignored) {
    }

    try {
      return LocalDateTime.parse(value);
    } catch (DateTimeParseException ignored) {
    }

    try {
      return LocalDate.parse(value).atStartOfDay();
    } catch (DateTimeParseException ignored) {
    }

    throw context.weirdStringException(value, LocalDateTime.class, "Unsupported date/time format");
  }

  public LocalDateTime convertToLocalDateTime(OffsetDateTime offsetDateTime) {
    if (offsetDateTime != null) {
      return offsetDateTime.atZoneSameInstant(ZoneId.of("Europe/Oslo")).toLocalDateTime();
    }
    return null;
  }
}
