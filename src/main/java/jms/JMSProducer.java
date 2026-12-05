package jms;

import org.apache.activemq.ActiveMQConnectionFactory;

import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.DeliveryMode;
import javax.jms.MessageProducer;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.jms.Topic;

/**
 * Producteur JMS : publie le message "Hello World! From: [NomDeLExpéditeur]"
 * sur le Topic "DTopic".
 */
public class JMSProducer {

    // Nom de l'expéditeur : à remplacer par votre nom et prénom
    private static final String NOM_EXPEDITEUR = "Rihab Tarchi";

    // URL du broker : adresse IP de la machine du broker, port, protocole TCP
    private static final String BROKER_URL = "tcp://localhost:61616";

    public static void main(String[] args) {
        try {
            // 2-4. Créer la ConnectionFactory avec l'URL du broker
            ConnectionFactory factory = new ActiveMQConnectionFactory(BROKER_URL);

            // 5. Créer la connexion et la démarrer
            Connection connection = factory.createConnection();
            connection.start();

            // 6. Créer la session : transactionnelle + AUTO_ACKNOWLEDGE
            Session session = connection.createSession(true, Session.AUTO_ACKNOWLEDGE);

            // 7. Créer la destination de type Topic
            Topic topic = session.createTopic("DTopic");

            // 8. Créer le producteur, en mode non persistant
            MessageProducer producer = session.createProducer(topic);
            producer.setDeliveryMode(DeliveryMode.NON_PERSISTENT);

            // 9. Créer le message "Hello World! From: [NomDeLExpéditeur]"
            String text = "Hello World! From: " + NOM_EXPEDITEUR;
            TextMessage message = session.createTextMessage(text);

            // Envoi du message vers le broker
            producer.send(message);
            System.out.println("Sent message: " + message.getText());

            // Session transactionnelle : l'envoi n'est effectif qu'après commit()
            session.commit();

            // 10. Fermer la session
            session.close();

            // 11. Fermer la connexion
            connection.close();

        } catch (Exception e) {
            System.out.println("Caught: " + e);
            e.printStackTrace();
        }
    }
}