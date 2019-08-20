package model;

// TODO: Auto-generated Javadoc
/**
 * The Interface CostumerRepository.
 */
public interface CostumerRepository {

    /**
     * Gets the by username.
     *
     * @param username the username
     * @return the by username
     */
    CostumerImpl getByUsername(String username);

    /**
     * Checks for username.
     *
     * @param username the username
     * @return true, if successful
     */
    boolean hasUsername(String username);
}
