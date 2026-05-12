import { Injectable } from '@angular/core';
import { Client } from '@stomp/stompjs';
import SockJS from 'sockjs-client';

@Injectable({
  providedIn: 'root'
})
export class ChatService {

  private client!: Client;

  connect(callback: (message: any) => void) {

    this.client = new Client({
      webSocketFactory: () => new SockJS('http://localhost:8082/chat'),
      reconnectDelay: 5000
    });

    this.client.onConnect = () => {

      console.log('Connecté au WebSocket');

      this.client.subscribe('/topic/messages', (msg) => {
        callback(JSON.parse(msg.body));
      });

    };

    this.client.activate();
  }

  sendMessage(message: any) {

    this.client.publish({
      destination: '/app/sendMessage',
      body: JSON.stringify(message)
    });

  }

}