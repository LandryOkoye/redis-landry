package com.landryokoye;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.StandardSocketOptions;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;


public class RedisServer {
    private static final int REDIS_PORT = 6379;
    private static final String msgPostfix = "\r\n";
    private static final String msgPrefix = "$";
    
    
    public static void main( String[] args ){
      // The current way the project handles multiple client is Non-Blocking I/O with Event Loops, but i will implement Blocking I/O with Threads in the future
      serve();
    }

    private static void serve(){
        try {
            ServerSocketChannel serverSocketChannel = ServerSocketChannel.open();
            serverSocketChannel.setOption(StandardSocketOptions.SO_REUSEADDR, true);
            serverSocketChannel.configureBlocking(false);
            serverSocketChannel.bind(new InetSocketAddress("0.0.0.0", REDIS_PORT));

            Selector selector = Selector.open();

            serverSocketChannel.register(selector, SelectionKey.OP_ACCEPT);

            System.out.println("Landry-Redis Server connecte to port: " + REDIS_PORT);

            while (true) {
                selector.select();

                Set<SelectionKey> selectionKeys = selector.selectedKeys();
                Iterator<SelectionKey> iterator = selectionKeys.iterator();

                while (iterator.hasNext()) {
                    SelectionKey key = iterator.next();

                    if ((key.readyOps() & SelectionKey.OP_ACCEPT) == SelectionKey.OP_ACCEPT) {
                        acceptNewConnection(key, selector);
                    } else if ((key.readyOps() & SelectionKey.OP_READ) == SelectionKey.OP_READ) {
                        String message = readNewMessage(key);
                        System.out.println(message);
                                            
                        writeResponse(key);
                    }

                    iterator.remove();
                }
                
            }
            
        } catch (Exception e) {
	// TODO: handle exception
        }
    }


    private static void acceptNewConnection(SelectionKey key, Selector selector) throws IOException{
        ServerSocketChannel ssc = (ServerSocketChannel) key.channel();
        SocketChannel sc = ssc.accept();

        sc.configureBlocking(false);
        sc.register(selector, SelectionKey.OP_READ);
    }

    private static String readNewMessage(SelectionKey key) throws IOException{
        SocketChannel sc = (SocketChannel) key.channel();
        ByteBuffer bufferReader = ByteBuffer.allocate(256);
        sc.read(bufferReader);

        return new String(bufferReader.array()).trim();
    }

    private static void writeResponse(SelectionKey key){
        
    }
}
