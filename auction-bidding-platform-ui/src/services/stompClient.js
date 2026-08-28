import { Client } from '@stomp/stompjs';
import SockJS from 'sockjs-client';

export const createStompClient = (onBidReceived) => {
  const client = new Client({
    webSocketFactory: () => new SockJS('http://localhost:8080/ws-auction'),
    reconnectDelay: 5000,
    heartbeatIncoming: 4000,
    heartbeatOutgoing: 4000,
  });

  client.onConnect = () => {
    client.subscribe('/topic/lots/+/bids', (message) => {
      if (message.body && onBidReceived) {
        onBidReceived(JSON.parse(message.body));
      }
    });
  };

  client.activate();
  return client;
};
