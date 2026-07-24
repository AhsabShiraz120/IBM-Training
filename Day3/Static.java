class Static {

    static int staticVar = 0;   
    int normalVar = 0;          

    void increment() {
        staticVar++;
        normalVar++;

        System.out.println("Static Variable = " + staticVar);
        System.out.println("Normal Variable = " + normalVar);
        
    }

    public static void main(String[] args) {

        Static d1 = new Static();
        Static d2 = new Static();

        d1.increment();
        d2.increment();
    }
}