package com.example.restaurant.mapper;

import com.example.restaurant.dto.OrderDto;
import com.example.restaurant.model.Order;
import com.example.restaurant.model.Product;
import com.example.restaurant.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(source = "products", target = "products")
    @Mapping(source = "user", target = "user")
    Order toEntity(OrderDto dto, List<Product> products, User user);

    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "products", target = "productIds", qualifiedByName = "mapProductIds")
    @Mapping(target = "id", source = "id")
    OrderDto toDto(Order order);

    List<OrderDto> toDtoList(List<Order> orders);

    @Named("mapProductIds")
    default List<Long> mapProductIds(List<Product> products) {
        if (products == null) return null;
        return products.stream().map(Product::getId).collect(Collectors.toList());
    }
}
