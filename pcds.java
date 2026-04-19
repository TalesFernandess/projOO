interface Subject {
    void addObserver(Observer o);
    void removeObserver(Observer o);
    void notifyObservers();
}

interface Observer {
    void update(DadosRio dados);
}  

class DadosRio {
    double temperatura;
    double ph;
    double pressao;

    public DadosRio(double temperatura, double ph, double pressao) {
        this.temperatura = temperatura;
        this.ph = ph;
        this.pressao = pressao;
    }
}

class PCD implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private DadosRio dados;

    public void setDados(DadosRio dados) {
        this.dados = dados;
        notifyObservers();
    }

    public void addObserver(Observer o) {
        observers.add(o);
    }

    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    public void notifyObservers() {
        for (Observer o : observers) {
            o.update(dados);
        }
    }
}

class FaculdadeSP implements Observer {
    public void update(DadosRio dados) {
        System.out.println("SP recebeu: Temp=" + dados.temperatura);
    }
}

class FaculdadeRJ implements Observer {
    public void update(DadosRio dados) {
        System.out.println("RJ recebeu: pH=" + dados.ph);
    }
}

public class Main {
    public static void main(String[] args) {
        PCD pcd = new PCD();

        Observer sp = new FaculdadeSP();
        Observer rj = new FaculdadeRJ();

        pcd.addObserver(sp);
        pcd.addObserver(rj);

        pcd.setDados(new DadosRio(25.0, 7.2, 1013));
    }
}
