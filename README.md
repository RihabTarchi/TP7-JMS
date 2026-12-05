# TP7 : Système distribué asynchrone JMS avec ActiveMQ

**Matière** : Développement d'applications réparties

**Groupe** LSI3-2-2

**Réalisé par** : Tarchi Rihab

## Objectif
Mettre en œuvre une communication asynchrone producteur/consommateur avec JMS et ActiveMQ (modèle Publish/Subscribe, Topic).


## Structure
- `EmbededActiveMQ` : broker embarqué (BrokerService, TCP 61616)
- `JMSProducer` : publie "Hello World! From: ..." sur le topic TP7.TOPIC
- `JMSConsumer` : s'abonne au topic avec un MessageListener
- 

## Captures d'écran
1. Dépendances Maven / JARs ajoutés  ![](screenshots/1.png)
2. Démarrage du broker               ![](screenshots/2.png)
3. Consommateur en attente           ![](screenshots/3.png)
4. Envoi du message (producteur)     ![](screenshots/5.png)
5. Réception du message              ![](screenshots/4.png)

## Synthèse
JMS permet une communication asynchrone et découplée : le producteur
n'a pas besoin que le consommateur soit disponible au même instant
que lui, ni de le connaître. Dans ce TP, le broker joue le rôle
d'intermédiaire. Le Topic implémente le modèle publish/subscribe :
chaque abonné actif reçoit une copie du message. Le MessageListener
permet une réception réactive, sans bloquer le consommateur. La
session du producteur étant transactionnelle, un commit() est
nécessaire pour valider l'envoi. Les messages sont non persistants :
ils sont perdus si aucun abonné n'est connecté ou si le broker s'arrête.