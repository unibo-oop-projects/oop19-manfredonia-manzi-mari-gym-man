package gymman.tools;

import gymman.common.Entity;

public interface Tools extends Entity {


    /**
     * Gets the toolname.
     *
     * @return the toolname
     */
    String getName();

    /**
     * Gets the Description Tools.
     *
     * @return the Description Tools
     */
    String getDesc();
    /**
     * Gets the Num seriale.
     *
     * @return the Num seriale
     */
    String getNumSerial();
    /**
     * Gets the maintenance.
     *
     * @return the maintenance
     */
    Integer getMaintenance();

    /**
     * Checks if is active.
     *
     * @return true, if is active
     */
    boolean isActive();
}
