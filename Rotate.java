class Rotate {
    public static void main(String[] args) {
        int num = 123456789;
        int roac = 4;

        for (int i = 0; i < roac; i++) {
            int lastDigit = num % 10;
            num = (lastDigit * 100000000) + (num / 10);
        }
        System.out.println(num);
    }
}

