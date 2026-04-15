interface Bebida {
    String getDescricao();
    double getCusto();
}

class Espresso implements Bebida {
    public String getDescricao() {
        return "Espresso";
    }

    public double getCusto() {
        return 5.0;
    }
}

class Cha implements Bebida {
    public String getDescricao() {
        return "Chá";
    }

    public double getCusto() {
        return 3.0;
    }
}

abstract class AdicionalDecorator implements Bebida {
    protected Bebida bebida;

    public AdicionalDecorator(Bebida bebida) {
        this.bebida = bebida;
    }
}

class Leite extends AdicionalDecorator {
    public Leite(Bebida bebida) {
        super(bebida);
    }

    public String getDescricao() {
        return bebida.getDescricao() + ", leite";
    }

    public double getCusto() {
        return bebida.getCusto() + 1.5;
    }
}

class Chantilly extends AdicionalDecorator {
    public Chantilly(Bebida bebida) {
        super(bebida);
    }

    public String getDescricao() {
        return bebida.getDescricao() + ", chantilly";
    }

    public double getCusto() {
        return bebida.getCusto() + 2.0;
    }
}

class Canela extends AdicionalDecorator {
    public Canela(Bebida bebida) {
        super(bebida);
    }

    public String getDescricao() {
        return bebida.getDescricao() + ", canela";
    }

    public double getCusto() {
        return bebida.getCusto() + 0.5;
    }
}
