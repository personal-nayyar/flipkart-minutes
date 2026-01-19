package flipkartminutes.model;

import lombok.Getter;

@Getter
public abstract class User {
     /*
     We use protected field here so that subclasses can access these fields
     directly, without having to go through the getter methods. This is useful
     when we want to use the fields in the subclasses, but we don't want
     them to be accessible from outside the class hierarchy.
     We use protected and final fields here, so that subclasses can't
     modify the values of these fields. This is useful when we want to
     ensure that the values of these fields are constant throughout the
     class hierarchy.
     We could also use private fields here, and use getter methods to
     access them. However, using protected fields is more convenient when
     we want to use the fields in the subclasses.
     */
    protected final String id;
    protected final String name;
    // other parameter

    protected User(String id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return String.format("%s{id=%s, name=%s}", getClass().getSimpleName(), id, name);
    }
}