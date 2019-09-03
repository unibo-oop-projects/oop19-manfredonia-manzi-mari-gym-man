package gymman.tools;

public interface Tools {

    /**
    * @return tools name
    */
   
   String getname();

   /**
    * @return tool description
    */
   
   String getdesc();

   /**
    * @return tool maintenance period
    */
   
   public int getmaintenance();
   
   /**
    * @return type of tool use
    */
   public int getshoulders();
   public int gettriceps();
   public int getbiceps();
   public int getdorsal();
   public int getabdominals();
   public int getlegs();

}
