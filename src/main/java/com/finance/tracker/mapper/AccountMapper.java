package com.finance.tracker.mapper;

import com.finance.tracker.model.dto.AccountResponse;
import com.finance.tracker.model.dto.CreateAccountRequest;
import com.finance.tracker.model.dto.UpdateAccountRequest;
import com.finance.tracker.model.entity.Account;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import java.util.List;

@Mapper(
    componentModel = "spring",
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface AccountMapper {

  AccountResponse toResponse(Account account);

  List<AccountResponse> toResponses(List<Account> accounts);

  Account toEntity(CreateAccountRequest dto);

  void updateEntityFromRequest(UpdateAccountRequest dto, @MappingTarget Account account);
}
