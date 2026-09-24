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
      System.out.println("Hello World!!");
    };

    
