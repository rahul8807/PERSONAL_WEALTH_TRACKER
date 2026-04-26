package com.finance.tracker.mapper;

import com.finance.tracker.model.dto.AccountResponse;
import com.finance.tracker.model.dto.CreateAccountRequest;
import com.finance.tracker.model.dto.UpdateAccountRequest;
import com.finance.tracker.model.entity.Account;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-03T21:02:41+0530",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 24.0.1 (Oracle Corporation)"
)
@Component
public class AccountMapperImpl implements AccountMapper {

    @Override
    public AccountResponse toResponse(Account account) {
        if ( account == null ) {
            return null;
        }

        AccountResponse accountResponse = new AccountResponse();

        accountResponse.setId( account.getId() );
        accountResponse.setUserId( account.getUserId() );
        accountResponse.setName( account.getName() );
        accountResponse.setType( account.getType() );
        accountResponse.setCurrency( account.getCurrency() );
        accountResponse.setCurrentBalance( account.getCurrentBalance() );
        accountResponse.setIsActive( account.getIsActive() );
        accountResponse.setCreatedAt( account.getCreatedAt() );
        accountResponse.setUpdatedAt( account.getUpdatedAt() );

        return accountResponse;
    }

    @Override
    public List<AccountResponse> toResponses(List<Account> accounts) {
        if ( accounts == null ) {
            return null;
        }

        List<AccountResponse> list = new ArrayList<AccountResponse>( accounts.size() );
        for ( Account account : accounts ) {
            list.add( toResponse( account ) );
        }

        return list;
    }

    @Override
    public Account toEntity(CreateAccountRequest dto) {
        if ( dto == null ) {
            return null;
        }

        Account account = new Account();

        account.setName( dto.getName() );
        account.setType( dto.getType() );
        account.setCurrency( dto.getCurrency() );
        account.setCurrentBalance( dto.getCurrentBalance() );
        account.setIsActive( dto.getIsActive() );

        return account;
    }

    @Override
    public void updateEntityFromRequest(UpdateAccountRequest dto, Account account) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getName() != null ) {
            account.setName( dto.getName() );
        }
        if ( dto.getCurrency() != null ) {
            account.setCurrency( dto.getCurrency() );
        }
        if ( dto.getCurrentBalance() != null ) {
            account.setCurrentBalance( dto.getCurrentBalance() );
        }
        if ( dto.getIsActive() != null ) {
            account.setIsActive( dto.getIsActive() );
        }
    }
}
