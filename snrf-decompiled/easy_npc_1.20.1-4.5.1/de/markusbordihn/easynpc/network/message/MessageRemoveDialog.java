/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraftforge.network.NetworkEvent$Context
 */
package de.markusbordihn.easynpc.network.message;

import de.markusbordihn.easynpc.entity.LivingEntityManager;
import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import de.markusbordihn.easynpc.entity.easynpc.data.DialogData;
import de.markusbordihn.easynpc.network.NetworkMessage;
import java.util.UUID;
import java.util.function.Supplier;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

public class MessageRemoveDialog
extends NetworkMessage {
    protected final UUID dialogId;

    public MessageRemoveDialog(UUID uuid, UUID dialogId) {
        super(uuid);
        this.dialogId = dialogId;
    }

    public static MessageRemoveDialog decode(FriendlyByteBuf buffer) {
        return new MessageRemoveDialog(buffer.m_130259_(), buffer.m_130259_());
    }

    public static void encode(MessageRemoveDialog message, FriendlyByteBuf buffer) {
        buffer.m_130077_(message.uuid);
        buffer.m_130077_(message.getDialogId());
    }

    public static void handle(MessageRemoveDialog message, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> MessageRemoveDialog.handlePacket(message, context));
        context.setPacketHandled(true);
    }

    public static void handlePacket(MessageRemoveDialog message, NetworkEvent.Context context) {
        ServerPlayer serverPlayer = context.getSender();
        UUID uuid = message.getUUID();
        if (serverPlayer == null || !NetworkMessage.checkAccess(uuid, serverPlayer)) {
            log.error("Unable to remove dialog with message {} from {}", (Object)message, (Object)context);
            return;
        }
        UUID dialogId = message.getDialogId();
        if (dialogId == null) {
            log.error("Invalid dialog id for {} from {}", (Object)message, (Object)context);
            return;
        }
        EasyNPC<?> easyNPC = LivingEntityManager.getEasyNPCEntityByUUID(uuid, serverPlayer);
        if (easyNPC == null) {
            log.error("Unable to get valid entity with UUID {} for {}", (Object)uuid, (Object)serverPlayer);
            return;
        }
        DialogData<?> dialogData = easyNPC.getEasyNPCDialogData();
        if (dialogData == null) {
            log.error("Invalid dialog data for {} from {}", (Object)message, (Object)context);
            return;
        }
        if (!dialogData.hasDialog(dialogId)) {
            log.error("Unknown delete dialog request for dialog {} for {} from {}", (Object)dialogId, (Object)uuid, (Object)serverPlayer);
            return;
        }
        if (dialogData.removeDialog(dialogId)) {
            log.info("Removed dialog {} for {} from {}", (Object)dialogId, easyNPC, (Object)serverPlayer);
        } else {
            log.warn("Unable to remove dialog {} for {} from {}", (Object)dialogId, easyNPC, (Object)serverPlayer);
        }
    }

    public UUID getDialogId() {
        return this.dialogId;
    }
}

