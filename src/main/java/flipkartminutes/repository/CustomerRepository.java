package flipkartminutes.repository;

import flipkartminutes.model.Customer;

public class CustomerRepository extends InMemoryRepository<Customer, String> {
    // singleton pattern
    private static CustomerRepository instance;

    private CustomerRepository() {}

    public static CustomerRepository getInstance() {
        if (instance == null) {
            instance = new CustomerRepository();
        }
        return instance;
    }
    @Override
    protected String getId(Customer entity) {
        return entity.getId();
    }
}