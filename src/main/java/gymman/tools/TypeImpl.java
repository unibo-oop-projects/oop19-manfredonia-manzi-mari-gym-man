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
    public String toString() {
        return String.format("%s", this.name);
    }

}
