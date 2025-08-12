package in.ashokit.generator;

import java.io.Serializable;

import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.IdentifierGenerator;

public class CustomGenerator implements IdentifierGenerator {

	private int count=1;
	
	public CustomGenerator() {
		
	}
	
	@Override
	public Serializable generate(SharedSessionContractImplementor session, Object object) {
		String prefix = "CUST";
        String id = prefix + +
        return id;
	}

}
