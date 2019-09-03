package gymman.tools;

import gymman.common.BaseEntity;

public class RegistrationToolImpl extends BaseEntity implements RegistrationTool {

    /** Name */
    private String name;
    /** Desc tool */
    private String desc;
    /** Serial Number tool */
    private String numseriale;
    /** maintenance period */
    private int maintenance;
    /** type of tools */
    private int shoulders;
    private int triceps;
    private int biceps;
    private int dorsal;
    private int abdominals;
    private int legs;


    public RegistrationToolImpl(String name, String desc, String numseriale, int maintenance) {
        this.name = name;
        this.desc = desc;
        this.numseriale = numseriale;
        this.maintenance = maintenance;
        this.maintenance = 0;
        this.shoulders = 0;
        this.triceps = 0;
        this.biceps = 0;
        this.dorsal = 0;
        this.abdominals = 0;
        this.legs = 0;
    }


    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getNumSerial() {
        return this.numseriale;
    }

    @Override
    public String getDesc() {
        return this.desc;
    }

    @Override
    public int getMaintenance() {
        return this.maintenance;
    }

    @Override
    public int getShoulders() {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public int getTriceps() {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public int getBiceps() {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public int getDorsal() {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public int getAbdominals() {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public int getLegs() {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public boolean isActive() {
        return false;
    }

}
