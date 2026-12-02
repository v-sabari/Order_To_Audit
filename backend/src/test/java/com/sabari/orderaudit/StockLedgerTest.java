package com.sabari.orderaudit;

import com.sabari.orderaudit.repository.ItemRepository;
import com.sabari.orderaudit.repository.StockMovementRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.sabari.orderaudit.entity.Item;
import com.sabari.orderaudit.entity.StockMovement;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Transactional
public class StockLedgerTest {
    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private StockMovementRepository stockMovementRepository;

    @Test
    void flourBalanceIsOpeningPlusPurchaseMinusIssue() {
        Item item = new Item();                  // 1. create an item
        item.setCode("FLOUR");               //    code must be unique
        item.setName("flour");
        item.setItemType("RAW");                 //    must match the CHECK constraint
        item.setUomId(1L);
        Item saved = itemRepository.save(item);
        stockMovementRepository.save(new StockMovement(saved.getId(), LocalDate.now(), new BigDecimal("100"), null, null, "OPENING", null));
        stockMovementRepository.save(new StockMovement(saved.getId(), LocalDate.now(), new BigDecimal("60"), null, null, "PURCHASE", null));
        stockMovementRepository.save(new StockMovement(saved.getId(), LocalDate.now(), null, new BigDecimal("40"), null, "PRODUCTION_ISSUE", null));
        BigDecimal balance = stockMovementRepository.balanceOf(saved.getId());  // the SUM query from Task 4
        assertEquals(0, balance.compareTo(new BigDecimal("120")));              // 100 + 60 - 40; compareTo ignores scale
    }

    @Test
    void balanceIsZeroWhenItemHasNoMovements() {
        Item item = new Item();                  // 1. create an item
        item.setCode("TEST_ITEM");               //    code must be unique
        item.setName("Test item");
        item.setItemType("RAW");                 //    must match the CHECK constraint
        item.setUomId(1L);                       //    kg, must exist in uom
        Item saved = itemRepository.save(item);  // 2. save it; the returned object holds the generated id
        BigDecimal balance = stockMovementRepository.balanceOf(saved.getId());  // 3. ask for the balance
        assertEquals(0, balance.compareTo(BigDecimal.ZERO));
    }

}
