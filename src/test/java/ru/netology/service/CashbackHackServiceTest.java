package ru.netology.service;


import org.junit.Assert;
import org.junit.Test;
import ru.netology.QA.CashbackHackService;

public class CashbackHackServiceTest {
    CashbackHackService service = new CashbackHackService();
    @Test
    public void shouldCalculateWhereAmountBiggerThanBoundaryWithReminder(){
        int amount = 1700;
        int expected = 300;

        Assert.assertEquals(expected,service.remain(amount));

    }

    @Test
    public void shouldCalculateWhereAmountLowerThanBoundary(){
        int amount = 450;
        int expected = 550;

        Assert.assertEquals(expected,service.remain(amount));
    }
    @Test
    public void shouldCalculateWhereAmountEqualsBoundary(){
        int amount = 1000;
        int expected = 0;

        Assert.assertEquals(expected,service.remain(amount));
    }
}