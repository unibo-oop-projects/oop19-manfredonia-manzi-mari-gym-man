package gymman.tools;

public class TypeImpl implements Type {

   private final String name;

   public TypeImpl (final String name) {
       this.name = name;
   }

    @Override
    public String getName() {
        return this.name;
   }

    @Override
    public boolean equals(final Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof TypeImpl)) {
            return false;
        }
        return this.name.equals(((TypeImpl) other).getName());
    }

    @Override
    public int hashCode() {
        return this.name.hashCode();
    }

    @Override
    public String toString() {
        return String.format("%s", this.name);
    }

}
