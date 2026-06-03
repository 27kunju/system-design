package StructuralPattern.Bridge;

/*

1. Notification service should be decoupled from main application
2. service should support multiple types of notification like text or qr code
3. service should support multiple ways of sending notifications like text ,email, whatsapp
4. Each type can have its own processor
5. Processors should not be tightly coupled as in future we may need to support additional ways like telegram message
 what bridge design pattern does is,create bridge between Abstraction , its implementation


 why bridge pattern was chosen
 1. since service supports multiple types of notifications
 2. each type can be implemented in multiple ways , based on where to send to message
 3. seems like we need to create N*M classes, where N = number of types M= number of ways
 4. bridge pattern to rescue just create ->N+M classes
 */
public class BridgePattern {
}
