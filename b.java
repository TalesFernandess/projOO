interface Notificacao {
    void send (String msg);
}

class EmailNotificacao implements Notificacao {
    public void send(String msg){
        System.out.println("Email: " + msg);
    }
}

class SmsNotificacao implements Notificacao {
    public void send(String msg){
        System.out.println("SMS: " + msg);
    }
}

class NotificacaoFactory {
    public static Notificacao create(String tipo) {
        switch (tipo.ToLowerCase()) {
            case "email": return new EmailNotificacao();
            case "sms" : return new SmsNotificacao();
            default: throw new IllegalArgumentException("Tipo desconhecido: " + tipo);
        }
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
        System.out.println("[LOG] " + msg);
    }
}
 
class ApiSmsExterna {
    public void disparar(String destino, String conteudo) {
        System.out.println("API Externa SMS -> " + destino + ": " + conteudo);
    }
}
 
class SmsAdapter implements Notificacao {
    private ApiSmsExterna apiExterna;
    private String destino;
 
    public SmsAdapter(ApiSmsExterna apiExterna, String destino) {
        this.apiExterna = apiExterna;
        this.destino = destino;
    }
 
    public void send(String msg) {
        apiExterna.disparar(destino, msg);
    }
}
 
class NotificacaoProxy implements Notificacao {
    private Notificacao notificacaoReal;
    private Logger logger;
    private int tentativas;
    private static final int MAX_TENTATIVAS = 3;
 
    public NotificacaoProxy(Notificacao notificacaoReal) {
        this.notificacaoReal = notificacaoReal;
        this.logger = Logger.getInstance();
        this.tentativas = 0;
    }
 
    public void send(String msg) {
        if (msg == null || msg.isEmpty()) {
            logger.log("Mensagem inválida.");
            return;
        }

        if (tentativas >= MAX_TENTATIVAS) {
            logger.log("Limite de tentativas atingido.");
            return;
        }
 
        logger.log("Enviando mensagem (tentativa " + (tentativas + 1) + ")...");

        notificacaoReal.send(msg);
        tentativas++;

        logger.log("Mensagem enviada com sucesso.");
    }
}
 
public class atividade {
    public static void main(String[] args) {
 
        ApiSmsExterna apiExterna = new ApiSmsExterna();
        Notificacao smsAdaptado = new SmsAdapter(apiExterna, "+5511999999999");
        smsAdaptado.send("Mensagem via API externa adaptada");

        Notificacao emailComProxy = new NotificacaoProxy(NotificacaoFactory.create("email"));
        emailComProxy.send("Primeiro envio");
        emailComProxy.send("Segundo envio");
        emailComProxy.send("");  
        emailComProxy.send("Terceiro envio");
        emailComProxy.send("Quarto envio"); 
    }
}
