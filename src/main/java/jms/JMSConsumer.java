package jms;

import org.apache.activemq.ActiveMQConnectionFactory;

import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.MessageConsumer;
import javax.jms.MessageListener;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.jms.Topic;

/**
 * Consommateur JMS : s'abonne au Topic "DTopic" et reçoit
 * les messages de manière asynchrone grâce à un MessageListener.
 */
public class JMSConsumer {

    public static void main(String[] args) {
        try {
            // 4. ConnectionFactory avec l'URL du broker
            ConnectionFactory factory = new ActiveMQConnectionFactory("tcp://localhost:61616");

            // 5. Créer la connexion
            Connection connection = factory.createConnection();

            // 6. Créer la session
            Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);

            // 7. Créer la destination (même Topic que le producer)
            Topic topic = session.createTopic("DTopic");

            // 8. Créer le consommateur
            MessageConsumer consumer = session.createConsumer(topic);

            // 10. Listener pour la réception asynchrone
            consumer.setMessageListener(new MessageListener() {
                @Override
                public void onMessage(Message message) {
                    try {
                        if (message instanceof TextMessage) {
                            TextMessage textMessage = (TextMessage) message;
                            System.out.println("Message reçu : " + textMessage.getText());
                        }
                    } catch (JMSException e) {
                        e.printStackTrace();
                    }
                }
            });

            // 9. Démarrer la connexion
            connection.start();
            System.out.println("Consommateur en attente de messages...");

            // Garde le programme actif pour continuer à recevoir
            Thread.currentThread().join();

        } catch (Exception e) {
            System.out.println("Caught: " + e);
            e.printStackTrace();
        }
    }
}