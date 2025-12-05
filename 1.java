interface Calculator {
    int calculate();
}

class Adder implements Calculator {
    private int a, b;

    public Adder(int a, int b) {
        this.a = a;
        this.b = b;
    }

    public int calculate() {
        return a + b;
    }
}

class Multiplier implements Calculator {
    private int a, b;

    public Multiplier(int a, int b) {
        this.a = a;
        this.b = b;
    }

    public int calculate() {
        return a * b;
    }
}

class SimpleLSP {
    void main(String[] args) {
        Calculator add = new Adder(5, 3);
        Calculator mult = new Multiplier(5, 3);

        // Можно использовать любой калькулятор
        int result1 = add.calculate();
        int result2 = mult.calculate();
    }
}