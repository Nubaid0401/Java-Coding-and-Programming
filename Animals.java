class Animal {
    void eat() {
        System.out.println("Eating...Animal class...eat method");
    }
}

class Lion extends Animal {
    void roar() {
        System.out.println("Roar...Lion class...roar method");
    }
}

class BabyLion extends Lion {
    void weep() {
        System.out.println("Weeping...BabyLion class...weep method");
    }
}

class Animals {
    public static void main(String[] args) {
        BabyLion b = new BabyLion();

        b.eat();
        b.roar();
        b.weep();
    }
}

