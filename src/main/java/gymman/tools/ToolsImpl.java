package gymman.tools;

import java.util.HashSet;
import java.util.Set;

import gymman.common.BaseEntity;

public class ToolsImpl extends BaseEntity implements Tools {

    private Set<Tipologia> tipologia;

    /** Name */
    private String name;
    /** Desc tool */
    private String desc;
    /** Serial Number tool */
    private String numseriale;
    /** maintenance period */
    private int maintenance;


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
    public boolean isActive() {
        return false;
    }

    public ToolsImpl(String name, String desc, String numseriale, int maintenance) {
        this.name = name;
        this.desc = desc;
        this.numseriale = numseriale;
        this.maintenance = maintenance;
        this.maintenance = 0;
    }



    public boolean hasTipologia(final Tipologia tipologia) {
        return this.tipologia.contains(tipologia);
    }

    public void addTipologia(final Tipologia tipologia) {
        this.tipologia.add(tipologia);
    }

    public void removeTipologia(final Tipologia tipologia) {
        this.tipologia.remove(tipologia);
    }

    public Set<Tipologia> getTipologia() {
        return new HashSet<Tipologia>(this.tipologia);
    }


}
