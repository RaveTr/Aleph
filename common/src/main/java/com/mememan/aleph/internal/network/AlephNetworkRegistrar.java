package com.mememan.aleph.internal.network;

import com.mememan.aleph.AlephConstants;
import com.mememan.aleph.internal.network.packets.s2c.ArsResourceChunkSyncPacket;
import com.mememan.nexus.asm.annotations.NetworkRegistrarEntry;
import com.mememan.nexus.network.BasePacket;
import com.mememan.nexus.network.NetworkSide;
import com.mememan.nexus.platform.NexusServices;

/**
 * Internal API {@code class} containing all packet registrar definitions for Aleph. <b>Not to be interacted with
 * by any dependent mod.</b>
 */
@NetworkRegistrarEntry
public final class AlephNetworkRegistrar {

    public static final BasePacket<ArsResourceChunkSyncPacket> ARS_RESOURCE_CHUNK_SYNC_PACKET = NexusServices.NETWORK_MANAGER.registerPacket(new BasePacket<>(AlephConstants.MOD_ID, ArsResourceChunkSyncPacket.class, ArsResourceChunkSyncPacket::encode, ArsResourceChunkSyncPacket::decode, ArsResourceChunkSyncPacket::handle, NetworkSide.S2C));

}
