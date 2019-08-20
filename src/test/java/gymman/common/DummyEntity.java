package gymman.common;

public class DummyEntity extends BaseEntity {
	private String name;
	
	public DummyEntity(String name) {
		this.name = name;
	}
	
	public DummyEntity(String id, String name) {
		super(id);
		this.name = name;
	}
	
	public String getName() {
		return this.name;
	}
}
