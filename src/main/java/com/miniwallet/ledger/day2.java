package com.miniwallet.ledger;

public class day2 {
    public static void main(String[] args) {
        Account a = new Account("A1", "An");
        Account b = new Account("A1", "An");

//        System.out.println(a);
//        System.out.println("a == b      : " + (a == b));
//        System.out.println("a.equals(b) : " + a.equals(b));
//
//        java.util.Set<Account> set = new java.util.HashSet<>();
//        set.add(a);
//        set.add(b);
//        System.out.println("set.size()  : " + set.size());
//        System.out.println("a.hashCode(): " + a.hashCode());
//        System.out.println("b.hashCode(): " + b.hashCode());
//
//
//        AccountRecord r1 = new  AccountRecord("A1","An");
//        AccountRecord r2 = new  AccountRecord("A1","An");
//        AccountRecord r3 = new  AccountRecord("A1","Binh");
//
//        System.out.println(r1);
//        System.out.println("r1 == r2      : " + (r1 == r2));
//        System.out.println("r1.equals(r2) : " + r1.equals(r2));
//        System.out.println("r1.equals(r3) : " + r1.equals(r3));

        AccountRepository repo = new InMemoryAccountRepository();
        repo.save(new Account("A1", "An"));
        repo.save(new Account("A2", "Binh"));

        System.out.println(repo.findById("A1"));
        System.out.println(repo.findById("A9"));
        System.out.println(repo.findAll().size());

    }
}
