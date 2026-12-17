package com.miniwallet.ledger;

public class Account {
    private final String id;
    private final String ownerName;

    public Account(String id, String ownerName) {
        this.id = id;
        this.ownerName = ownerName;
    }

    public String id() {
        return id;
    }

    public String ownerName() {
        return ownerName;
    }

    @Override
    public String toString() {
        return "Account[id=" + id + ", owner=" + ownerName + "]";

    }

    @Override
    public boolean equals (Object o){
        if(this == o) return  true;

        if(!(o instanceof  Account other)) return  false;
        return  id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id);
    }
}
