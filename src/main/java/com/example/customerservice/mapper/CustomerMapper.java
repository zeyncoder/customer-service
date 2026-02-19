
package com.example.customerservice.mapper;

import com.example.customerservice.dto.CustomerDto;
import com.example.customerservice.entity.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    CustomerDto toDto(Customer customer);
    Customer toEntity(CustomerDto customerDto);
}
