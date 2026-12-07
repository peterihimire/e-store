package com.benkih.estore.business.service;

import com.benkih.estore.business.entity.Business;
import com.benkih.estore.business.entity.BusinessBalance;
import com.benkih.estore.business.repository.BusinessBalanceRepository;
import com.benkih.estore.common.enums.CurrencyCode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BusinessBalanceServiceImplTest {

  @Mock
  private BusinessBalanceRepository repository;

  private BusinessBalanceServiceImpl service;
  private Business business;
  private BusinessBalance balance;

  @BeforeEach
  void setUp(){
    service = new BusinessBalanceServiceImpl(repository);
    business = new Business();
    business.setId(1L);
    balance = new BusinessBalance();
    balance.setBusiness(business);
    balance.setCurrency(CurrencyCode.NGN);
    balance.setAvailableBalance(bd("100000.00"));
    balance.setReservedBalance(bd("0.00"));

    when(repository.findByBusinessIdAndCurrency(1L, CurrencyCode.NGN)).thenReturn(Optional.of(balance));
    when(repository.save(any(BusinessBalance.class))).thenAnswer(inv -> inv.getArgument(0));
  }


  private static void assertMoney(String expected, BigDecimal actual){
    assertEquals(0, new BigDecimal(expected).compareTo(actual), "Expected " + expected + " but found " + actual);
  }

  private static BigDecimal bd(String value){
    return new BigDecimal(value);
  }
}
