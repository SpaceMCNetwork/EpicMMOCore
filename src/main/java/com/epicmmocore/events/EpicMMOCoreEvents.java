
package com.epicmmocore.events;

import com.epicmmocore.integration.IntegrationStatus;

public class EpicMMOCoreEvents {

    private EpicMMOCoreEvents() {
    }

    public static void checkIntegrations() {

        if (!IntegrationStatus.isEpicFightLoaded()) {
            System.out.println(
                "[EpicMMOCore] Epic Fight was not detected."
            );
        }

        if (!IntegrationStatus.isMMOCoreLoaded()) {
            System.out.println(
                "[EpicMMOCore] MMOCore was not detected."
            );
        }
    }
}
