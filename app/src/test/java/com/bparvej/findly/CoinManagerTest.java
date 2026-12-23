package com.bparvej.findly;

import com.bparvej.findly.managers.CoinManager;
import com.bparvej.findly.models.PlayerProgressEntity;

import org.junit.Test;

import static org.junit.Assert.*;

public class CoinManagerTest {

    @Test
    public void testAffordAndDeductHintCoins() {
        PlayerProgressEntity player = new PlayerProgressEntity();
        player.coins = 100;

        assertTrue(CoinManager.canAffordHint(player));
        boolean success = CoinManager.deductHintCoins(player);

        assertTrue(success);
        assertEquals(50, player.coins);
    }

    @Test
    public void testInsufficientCoinsDeductionFails() {
        PlayerProgressEntity player = new PlayerProgressEntity();
        player.coins = 30;

        assertFalse(CoinManager.canAffordHint(player));
        boolean success = CoinManager.deductHintCoins(player);

        assertFalse(success);
        assertEquals(30, player.coins);
    }

    @Test
    public void testAddCoins() {
        PlayerProgressEntity player = new PlayerProgressEntity();
        player.coins = 200;

        CoinManager.addCoins(player, 50);
        assertEquals(250, player.coins);
    }
}
