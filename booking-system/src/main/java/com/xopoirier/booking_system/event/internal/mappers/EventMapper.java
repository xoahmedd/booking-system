package com.xopoirier.booking_system.event.internal.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.xopoirier.booking_system.event.internal.dtos.CategoryDto;
import com.xopoirier.booking_system.event.internal.dtos.EventDto;
import com.xopoirier.booking_system.event.internal.dtos.EventSummaryDto;
import com.xopoirier.booking_system.event.internal.dtos.TicketTierDto;
import com.xopoirier.booking_system.event.internal.entities.Category;
import com.xopoirier.booking_system.event.internal.entities.Event;
import com.xopoirier.booking_system.event.internal.entities.TicketTier;

@Mapper(componentModel = "spring")
public interface EventMapper {

    CategoryDto toCategoryDto(Category category);

    @Mapping(target = "categoryId", ignore = true)
    @Mapping(target = "events", ignore = true)
    Category toCategory(CategoryDto categoryDto);

    @Mapping(target = "categoryId", ignore = true)
    @Mapping(target = "events", ignore = true)
    void updateCategoryFromDto(CategoryDto categoryDto, @MappingTarget Category category);

    @Mapping(source = "event.eventId", target = "eventId")
    TicketTierDto toTicketTierDto(TicketTier tier);

    @Mapping(target = "ticketTierId", ignore = true)
    @Mapping(target = "event", ignore = true)
    TicketTier toTicketTier(TicketTierDto ticketTierDto);

    @Mapping(target = "ticketTierId", ignore = true)
    @Mapping(target = "event", ignore = true)
    void updateTicketTierFromDto(TicketTierDto ticketTierDto, @MappingTarget TicketTier tier);

    @Mapping(source = "category.categoryId", target = "categoryId")
    @Mapping(source = "category.name", target = "categoryName")
    EventSummaryDto toSummaryDto(Event event);

    @Mapping(source = "category.categoryId", target = "categoryId")
    @Mapping(source = "category.name", target = "categoryName")
    EventDto toDetailDto(Event event);

    @Mapping(target = "eventId", ignore = true)
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "ticketTiers", ignore = true)
    Event toEvent(EventDto eventDto);

    @Mapping(target = "eventId", ignore = true)
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "ticketTiers", ignore = true)
    void updateEventFromDto(EventDto eventDto, @MappingTarget Event event);
}