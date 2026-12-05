package immersive_melodies.network.c2s;

import immersive_melodies.network.ImmersivePayload;
import immersive_melodies.network.Network;
import immersive_melodies.network.s2c.NoteMessage;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.gameevent.GameEvent;

public record NoteBroadcastRequest(int tone, int velocity) implements ImmersivePayload {
    public NoteBroadcastRequest(FriendlyByteBuf b) {
        this(b.readInt(), b.readInt());
    }

    @Override
    public void encode(FriendlyByteBuf b) {
        b.writeInt(tone);
        b.writeInt(velocity);
    }

    @Override
    public void handle(Player e) {
        if (e instanceof ServerPlayer se) {
            se.serverLevel().players().stream()
                    .filter(player -> player != e && player.distanceTo(e) < 64)
                    .forEach(player -> Network.sendToPlayer(new NoteMessage(e.getId(), tone, velocity), player));

            if (velocity > 0) {
                se.gameEvent(GameEvent.INSTRUMENT_PLAY);
            }
        }
    }
}
