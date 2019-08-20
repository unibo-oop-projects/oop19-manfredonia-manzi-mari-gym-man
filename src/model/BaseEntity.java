package model;

import java.util.UUID;

// TODO: Auto-generated Javadoc
/**
 * The Class BaseEntity.
 */
public abstract class BaseEntity implements Entity {

    /** The id. */
    protected String id;

    /**
     * Instantiates a new base entity.
     */
    public BaseEntity() {
        this.id = UUID.randomUUID().toString();
    }

    /**
     * Instantiates a new base entity.
     *
     * @param entity the entity
     */
    public BaseEntity(final Entity entity) {
        this.id = entity.getId();
    }
 
    /**
     * Instantiates a new base entity.
     *
     * @param id the id
     */
    public BaseEntity(final String id) {
        this.id = id;
    }

    /* (non-Javadoc)
     * @see model.Entity#getId()
     */
    @Override
    public String getId() {
        return this.id;
    }

    /* (non-Javadoc)
     * @see java.lang.Object#hashCode()
     */
    @Override
    public int hashCode() {
        return this.id.hashCode();
    }

    /* (non-Javadoc)
     * @see java.lang.Object#equals(java.lang.Object)
     */
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseEntity)) {
            return false;
        }

        BaseEntity otherEntity = (BaseEntity) other;
        return this.getId().equals(otherEntity.getId());
    }
}
