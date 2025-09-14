package co.spring.websocket.handler;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

@Configuration
public class WebSocketHandler extends TextWebSocketHandler{

    Logger logger = LoggerFactory.getLogger(WebSocketHandler.class);

    private WebSocketSession webSocketSession;

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        
        logger.info("Connection succes");
        webSocketSession = session;

    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        
        logger.info("Receive message");
        String aMessage = message.getPayload();

        System.out.println("Message: "+aMessage);

        session.sendMessage(new TextMessage("Receive "+aMessage));

    }



}
