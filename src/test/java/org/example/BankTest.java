package org.example;


import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

/**
 * Unit test for simple App.
 */
public class BankTest {
    static Bank b = new Bank();

    @BeforeAll
    public static void checkDBInitialBal(){
        assertNotNull(b.getCon());
        b = new Bank(101, 5000, "Sam", "sam@123");
        assertTrue(b.getBalance() >= 1500);
    }

    @BeforeEach
    public void checkWithdrawDeposit(){
        assertTrue(b.getBalance() >= 1500);
    }
    @Test
    public void checkWithdraw(){
        b.withdraw(200);
        assertEquals(4800, b.getBalance());
    }
    @Test
    public void checkDeposit(){
        b.deposit(200);
        assertEquals(5000, b.getBalance());
    }

    @AfterEach
    public void checkMinBal(){
        assertTrue(b.getBalance() >= 1500);
    }
    @AfterAll
    public static void checkClean(){
        b.setCon(null);
        assertNull(b.getCon());
    }
}