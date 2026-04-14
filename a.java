interface Notificacao {
    void send(String msg);
}

class EmailNotificacao implements Notificacao {
    public void send(String msg) {
        System.out.println("Email: " + msg);
    }
}

class SmsNotificacao implements Notificacao {
    public void send(String msg) {
        System.out.println("SMS: " + msg);
    }
}

class NotificacaoFactory {
    public static Notificacao create(String tipo) {
        return new  Notificacao();
        }
}

class Logger {
    private static Logger instance;

    private Logger() {}

    public static Logger getInstance() {
        if (instance == null) instance = new Logger();
        return instance;
    }

    public void log(String msg) {
        System.out.println(msg);
    }
}

Notificacao n = NotificacaoFactory.create("email");
Logger log = Logger.getInstance();

n.send("teste");
log.log("funcionando");
