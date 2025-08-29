//package com.wrk.pcap.capturing.packet.service.utils;
//import org.pcap4j.core.*;
//import org.pcap4j.packet.*;
//import org.pcap4j.packet.namednumbera.IpNumber;
//
//public class Pcap4JPacketInfo {
//
//    public static void main(String[] args) throws PcapNativeException, NotOpenException {
//        String nifName = "wlp0s20f3";  // Change to your network interface name
//        int snapLen = 65536;      // Capture full packet
//        int timeout = 10;         // 10 milliseconds timeout
//        PcapNetworkInterface nif = Pcaps.getDevByName(nifName);
//
//        if (nif == null) {
//            System.out.println("No such network interface found: " + nifName);
//            return;
//        }
//
//        PcapHandle handle = nif.openLive(snapLen, PcapNetworkInterface.PromiscuousMode.PROMISCUOUS, timeout);
//
//        System.out.println("Waiting for a packet...");
//        Packet packet = handle.getNextPacket();
//
//        if (packet == null) {
//            System.out.println("No packet captured.");
//            handle.close();
//            return;
//        }
//
//        // Print raw packet bytes in hex
//        byte[] rawData = packet.getRawData();
//        System.out.println("Raw Packet Data (Hex):");
//        for (byte b : rawData) {
//            System.out.printf("%02x ", b);
//        }
//        System.out.println("\n");
//
//        // Ethernet Header
//        if (packet.contains(EthernetPacket.class)) {
//            EthernetPacket eth = packet.get(EthernetPacket.class);
//            System.out.println("Ethernet Header:");
//            System.out.println("  Src MAC: " + eth.getHeader().getSrcAddr());
//            System.out.println("  Dst MAC: " + eth.getHeader().getDstAddr());
//            System.out.println("  EtherType: " + eth.getHeader().getType());
//            System.out.println();
//        }
//
//        // IPv4 Header
//        if (packet.contains(IpV4Packet.class)) {
//            IpV4Packet ipV4 = packet.get(IpV4Packet.class);
//            System.out.println("IPv4 Header:");
//            System.out.println("  Src IP: " + ipV4.getHeader().getSrcAddr());
//            System.out.println("  Dst IP: " + ipV4.getHeader().getDstAddr());
//            System.out.println("  Protocol: " + ipV4.getHeader().getProtocol());
//            System.out.println("  TTL: " + ipV4.getHeader().getTtl());
//            System.out.println();
//        }
//
//        // IPv6 Header
//        if (packet.contains(IpV6Packet.class)) {
//            IpV6Packet ipV6 = packet.get(IpV6Packet.class);
//            System.out.println("IPv6 Header:");
//            System.out.println("  Src IP: " + ipV6.getHeader().getSrcAddr());
//            System.out.println("  Dst IP: " + ipV6.getHeader().getDstAddr());
//            System.out.println("  Next Header: " + ipV6.getHeader().getNextHeader());
//            System.out.println("  Hop Limit: " + ipV6.getHeader().getHopLimit());
//            System.out.println();
//        }
//
//        // TCP Header
//        if (packet.contains(TcpPacket.class)) {
//            TcpPacket tcp = packet.get(TcpPacket.class);
//            System.out.println("TCP Header:");
//            System.out.println("  Src Port: " + tcp.getHeader().getSrcPort());
//            System.out.println("  Dst Port: " + tcp.getHeader().getDstPort());
//            System.out.println("  Seq Number: " + tcp.getHeader().getSequenceNumber());
//            System.out.println();
//        }
//
//        // UDP Header
//        if (packet.contains(UdpPacket.class)) {
//            UdpPacket udp = packet.get(UdpPacket.class);
//            System.out.println("UDP Header:");
//            System.out.println("  Src Port: " + udp.getHeader().getSrcPort());
//            System.out.println("  Dst Port: " + udp.getHeader().getDstPort());
//            System.out.println();
//        }
//
//        handle.close();
//    }
//}
