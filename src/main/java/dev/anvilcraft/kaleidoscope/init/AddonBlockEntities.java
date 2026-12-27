package dev.anvilcraft.kaleidoscope.init;

import com.github.ysbbbbbb.kaleidoscopedoll.event.ModRegisterEvent;
import dev.anvilcraft.kaleidoscope.block.entity.DollBlockEntity;
import dev.anvilcraft.kaleidoscope.client.renderer.DollBlockEntityRenderer;
import dev.anvilcraft.lib.v2.registrum.Registrum;
import dev.anvilcraft.lib.v2.registrum.builders.BlockEntityBuilder;
import dev.anvilcraft.lib.v2.registrum.util.entry.BlockEntityEntry;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.RegisterEvent;

import static dev.anvilcraft.kaleidoscope.AnvilCraftKaleidoscope.REGISTRATE;

public class AddonBlockEntities {
    public static final BlockEntityBuilder<DollBlockEntity, Registrum> DOLL_BLOCK_BUILDER;

    static {
        DOLL_BLOCK_BUILDER = REGISTRATE.blockEntity(
                "doll_block",
                DollBlockEntity::new
            )
            .renderer(() -> DollBlockEntityRenderer::new);
    }

    public static final BlockEntityEntry<DollBlockEntity> DOLL_BLOCK = DOLL_BLOCK_BUILDER.register();

    public static void init(IEventBus modEventBus) {
        modEventBus.addListener(EventPriority.LOWEST, RegisterEvent.class, AddonBlockEntities::onRegister);
    }

    private static void onRegister(RegisterEvent event) {
        if (!event.getRegistryKey().equals(Registries.BLOCK)) return;
        ModRegisterEvent.DOLL_BLOCKS.values().forEach(block -> DOLL_BLOCK_BUILDER.validBlock(() -> block));
    }
}
