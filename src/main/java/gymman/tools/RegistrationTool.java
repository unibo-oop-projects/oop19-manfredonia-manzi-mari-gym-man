package gymman.tools;

public interface RegistrationTool {

    /**
     * Gets the toolname.
     *
     * @return the toolname
     */
    String getName();
    /**
     * Gets the id.
     *
     * @return the id
     */
    String getNumSerial();

    /**
     * Gets the Num seriale.
     *
     * @return the Num seriale
     */
    String getDesc();

    /**
     * Gets the maintenance.
     *
     * @return the maintenance
     */
    int getMaintenance();

    /**
     * Gets the type tools.
     *
     * @return type tools
     */
    int getShoulders();
    int getTriceps();
    int getBiceps();
    int getDorsal();
    int getAbdominals();
    int getLegs();


    /**
     * Checks if is active.
     *
     * @return true, if is active
     */
    boolean isActive();
}
