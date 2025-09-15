package co.spring.websocket.handler;


import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

@Configuration
public class WebSocketHandler extends TextWebSocketHandler{

    Logger logger = LoggerFactory.getLogger(WebSocketHandler.class);

    private List<WebSocketSession> listWebSocketSession = new ArrayList<>();

    @Scheduled(fixedRate = 5000)
    public void notifyTime() throws IOException{

        String textCurrentTime = new SimpleDateFormat("HH:mm:ss").format(new Date());

        if(!listWebSocketSession.isEmpty()){
            for (WebSocketSession webSocketSession : listWebSocketSession) {
                webSocketSession.sendMessage(new TextMessage(textCurrentTime));
            }
        }
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        
        logger.info("Connection succes");
        listWebSocketSession.add(session);

    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        
        logger.info("Receive message");
        String aMessage = message.getPayload();

        System.out.println("Message: "+aMessage);

        session.sendMessage(new TextMessage("Recebeid: "+aMessage));                


    }



}
