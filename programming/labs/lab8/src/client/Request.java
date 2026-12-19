package client;

import commands.AbstractCommand;
import design.Color;

import java.io.*;
import java.net.*;
import java.util.*;

public class Request {
    public static void request(Container<? extends AbstractCommand> container, List<String> hosts) throws IOException {
        if (container == null)
            throw new IllegalArgumentException(Color.RED + "container cannot be null");
        if (hosts == null || hosts.isEmpty())
            throw new IllegalArgumentException(Color.RED + "host list cannot be empty");
        String cmdName = container.getCommand().getCommandName();
        boolean isMutating = !Set.of("help", "info", "show", "min_by_coordinates", "filter_contains_name", "filter_starts_with_name").contains(cmdName);
        InetAddress firstAddress = null;
        int firstPort = -1;
        byte[] data;
        Object response = null;
        boolean sentToAny = false;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream)) {
            objectOutputStream.writeObject(container);
        }
        data = byteArrayOutputStream.toByteArray();
        for (String hostPort : hosts) {
            String[] parts = hostPort.split(":");
            if (parts.length != 2) continue;
            String host = parts[0];
            int port;
            try {
                port = Integer.parseInt(parts[1]);
            } catch (NumberFormatException e) {
                continue;
            }
            try (DatagramSocket socket = new DatagramSocket()) {
                socket.setSoTimeout(2000);
                InetAddress address = InetAddress.getByName(host);
                DatagramPacket sendPacket = new DatagramPacket(data, data.length, address, port);
                socket.send(sendPacket);
                byte[] receiveBuff = new byte[60000];
                DatagramPacket receivePacket = new DatagramPacket(receiveBuff, receiveBuff.length);
                socket.receive(receivePacket);
                try (var bais = new ByteArrayInputStream(receivePacket.getData(), 0, receivePacket.getLength());
                     var ois = new ObjectInputStream(bais)) {
                    response = ois.readObject();
                } catch (ClassNotFoundException e) {
                    System.err.println(Color.RED + "response deserialization error: " + e.getMessage());
                }
                firstAddress = address;
                firstPort = port;
                sentToAny = true;
                break;
            } catch (IOException e) {
                //try the next server
            }
        }

        if (!sentToAny)
            throw new IOException(Color.RED + "none of the servers in the list is available");
        if (cmdName.equals("exit")) return;
        System.out.println(Color.RESET + "request sent, waiting for a response...");
        System.out.println(Color.RESET + "response received, size: " + (response != null ? response.toString().length() : 0));
        if (response instanceof List<?> list) {
            if (list.isEmpty())
                System.out.println(Color.GREY + "empty response from the server");
            else {
                for (Object line : list)
                    System.out.println(Color.BLUE + line);
            }
        } else {
            System.out.println(response);
        }
        if (isMutating) {
            for (String hostPort : hosts) {
                String[] parts = hostPort.split(":");
                if (parts.length != 2) continue;
                String host = parts[0];
                int port;
                try {
                    port = Integer.parseInt(parts[1]);
                } catch (NumberFormatException e) {
                    continue;
                }
                if (host.equals(firstAddress.getHostAddress()) && port == firstPort) continue;
                try (DatagramSocket socket = new DatagramSocket()) {
                    socket.setSoTimeout(1000);
                    InetAddress address = InetAddress.getByName(host);
                    DatagramPacket sendPacket = new DatagramPacket(data, data.length, address, port);
                    socket.send(sendPacket);
                    byte[] receiveBuff = new byte[60000];
                    DatagramPacket receivePacket = new DatagramPacket(receiveBuff, receiveBuff.length);
                    socket.receive(receivePacket);
                } catch (IOException e) {
                    System.err.println(Color.RED + "failed to synchronize with server " + hostPort + ": " + e.getMessage());
                }
            }
        }
    }
}