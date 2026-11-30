package com.fzfstudio.ezw_ble.ble

import com.fzfstudio.ezw_ble.ble.models.BleConfig
import com.fzfstudio.ezw_ble.ble.models.BleDevice
import com.fzfstudio.ezw_ble.ble.models.enums.BleConnectState
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BleEnterpriseScanIdentityTest {
    @Test fun samePairSnDoesNotLetTheOtherLegSatisfyAConnect() {
        val right = BleDevice(BleConfig.empty().copy(name = "G2"), "Even G2", "AA:BB:CC:DD:EE:FF",
            "S211GABE130301", -50, BleConnectState.NONE)
        assertTrue(right.matchesEnterpriseEndpoint("G2", "aa:bb:cc:dd:ee:ff", "S211GABE130301"))
        assertFalse(right.matchesEnterpriseEndpoint("G2", "AA:BB:CC:DD:EE:00", "S211GABE130301"))
        assertFalse(right.matchesEnterpriseEndpoint("G2", right.uuid, "S211GABE130302"))
        assertFalse(right.matchesEnterpriseEndpoint("R1", right.uuid, right.sn))
        assertFalse(right.matchesEnterpriseEndpoint("G2", right.uuid, ""))
    }

    @Test fun scanHandleRequiresARecentMonotonicTimestamp() {
        assertTrue(isFreshEnterpriseScan(20_000, 5_000_000_000))
        assertFalse(isFreshEnterpriseScan(20_001, 5_000_000_000))
        assertFalse(isFreshEnterpriseScan(20_000, 20_001_000_000))
        assertFalse(isFreshEnterpriseScan(1_000, 0))
    }
}
