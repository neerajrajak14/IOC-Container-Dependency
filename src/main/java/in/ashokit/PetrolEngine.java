package in.ashokit;

public class PetrolEngine implements IEngine  {

	@Override
	public int  start() {
		System.out.println("Petrol Engine is started..");
		return 1;
	}
}
