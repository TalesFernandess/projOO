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
