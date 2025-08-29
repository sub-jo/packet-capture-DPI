//package com.wrk.pcap.capturing.packet.service.utils;
//
//
//import com.sun.jna.Platform;
//import org.pcap4j.core.BpfProgram.BpfCompileMode;
//import org.pcap4j.core.PcapAddress;
//import org.pcap4j.core.PcapHandle;
//import org.pcap4j.core.PcapNetworkInterface;
//import org.pcap4j.core.PcapNetworkInterface.PromiscuousMode;
//import org.pcap4j.core.PcapStat;
//import org.pcap4j.core.Pcaps;
//import org.pcap4j.packet.*;
//import org.pcap4j.packet.namednumber.EtherType;
//
//@SuppressWarnings("javadoc")
//public class GetNextRawPacket {
//
//    private static final String COUNT_KEY = GetNextRawPacket.class.getName() + ".count";
//    private static final int COUNT = Integer.getInteger(COUNT_KEY, 5);
//
//    private static final String READ_TIMEOUT_KEY = GetNextRawPacket.class.getName() + ".readTimeout";
//    private static final int READ_TIMEOUT = Integer.getInteger(READ_TIMEOUT_KEY, 10); // [ms]
//
//    private static final String SNAPLEN_KEY = GetNextRawPacket.class.getName() + ".snaplen";
//    private static final int SNAPLEN = Integer.getInteger(SNAPLEN_KEY, 65536); // [bytes]
//
//    private static final String BUFFER_SIZE_KEY = GetNextRawPacket.class.getName() + ".bufferSize";
//    private static final int BUFFER_SIZE =
//            Integer.getInteger(BUFFER_SIZE_KEY, 1 * 1024 * 1024); // [bytes]
//
//    private static final String NIF_NAME_KEY = GetNextRawPacket.class.getName() + ".nifName";
//    private static final String NIF_NAME = System.getProperty(NIF_NAME_KEY);
//
//    private GetNextRawPacket() {}
//
//    public static void main(String[] args) throws Exception {
//        String filter = args.length != 0 ? args[0] : "";
//
//        System.out.println(COUNT_KEY + ": " + COUNT);
//        System.out.println(READ_TIMEOUT_KEY + ": " + READ_TIMEOUT);
//        System.out.println(SNAPLEN_KEY + ": " + SNAPLEN);
//        System.out.println(BUFFER_SIZE_KEY + ": " + BUFFER_SIZE);
//        System.out.println(NIF_NAME_KEY + ": " + NIF_NAME);
//        System.out.println("\n");
//
//        PcapNetworkInterface nif;
//        if (NIF_NAME != null) {
//            nif = Pcaps.getDevByName(NIF_NAME);
//        } else {
//            try {
////                nif = new NifSelector().selectNetworkInterface().getAddresses().;
//                nif = Pcaps.findAllDevs().get(0);
//            } catch (Exception e) {
//                e.printStackTrace();
//                return;
//            }
//
//            if (nif == null) {
//                return;
//            }
//        }
//
//        System.out.println(nif.getName() + " (" + nif.getDescription() + ")");
//        for (PcapAddress addr : nif.getAddresses()) {
//            if (addr.getAddress() != null) {
//                System.out.println("IP address: " + addr.getAddress());
//            }
//        }
//        System.out.println("");
//
//        PcapHandle handle =
//                new PcapHandle.Builder(nif.getName())
//                        .snaplen(SNAPLEN)
//                        .promiscuousMode(PromiscuousMode.PROMISCUOUS)
//                        .timeoutMillis(READ_TIMEOUT)
//                        .bufferSize(BUFFER_SIZE)
//                        .build();
//
//        handle.setFilter(filter, BpfCompileMode.OPTIMIZE);
//
//        int num = 0;
//        while (true) {
//            byte[] packet = handle.getNextRawPacket();
//            if (packet == null) {
//                continue;
//            } else {
//                System.out.println(handle.getTimestamp());
//                System.out.println("Datalink: " + handle.getDlt()); // Helps decide where to start parsing
////                System.out.println(ByteArrays.toHexString(packet, " "));
//                decodePacket(handle);
//                num++;
//                if (num >= COUNT) {
//                    break;
//                }
//            }
//        }
//
//        PcapStat ps = handle.getStats();
//        System.out.println("ps_recv: " + ps.getNumPacketsReceived());
//        System.out.println("ps_drop: " + ps.getNumPacketsDropped());
//        System.out.println("ps_ifdrop: " + ps);
//        if (Platform.isWindows()) {
//            System.out.println("bs_capt: " + ps.getNumPacketsCaptured());
//        }
//
//        handle.close();
//    }
//    public static void decodePacket(PcapHandle handle) throws Exception {
//        Packet packet = handle.getNextPacket();
//        if (packet == null) {
//            System.out.println("No packet captured.");
//            return;
//        }
//
//        // The packet might already be parsed; no need to re-parse from raw bytes
//        EthernetPacket ethernetPacket = packet.get(EthernetPacket.class);
//        if (ethernetPacket == null) {
//            System.out.println("Not an Ethernet packet.");
//            return;
//        }
//
//        EthernetPacket.EthernetHeader ethHeader = ethernetPacket.getHeader();
//        System.out.println("Src MAC: " + ethHeader.getSrcAddr());
//        System.out.println("Dst MAC: " + ethHeader.getDstAddr());
//        System.out.println("EtherType: " + ethHeader.getType());
//
//        // Check if EtherType indicates IPv4 (0x0800)
//        if (ethHeader.getType() == EtherType.IPV4) {
//            // Get the IPv4 packet
//            IpV4Packet ipv4Packet = ethernetPacket.get(IpV4Packet.class);
//            if (ipv4Packet == null) {
//                System.out.println("No IPv4 packet inside Ethernet frame.");
//                return;
//            }
//
//            IpV4Packet.IpV4Header ipHeader = ipv4Packet.getHeader();
//            System.out.println("Src IP: " + ipHeader.getSrcAddr());
//            System.out.println("Dst IP: " + ipHeader.getDstAddr());
//            System.out.println("Protocol: " + ipHeader.getProtocol());
//            System.out.println("TTL: " + ipHeader.getTtlAsInt());
//        } else {
//            System.out.println("Not an IPv4 packet.");
//        }
//    }
//    }