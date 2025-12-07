package org.rhm.detailab_compat.neoforge;

import com.redlimerl.detailab.api.DetailArmorBarAPI;
import com.redlimerl.detailab.api.render.ArmorBarRenderManager;
import com.redlimerl.detailab.api.render.ItemBarRenderManager;
import com.redlimerl.detailab.api.render.TextureOffset;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import org.rhm.detailab_compat.DetailArmorBarCompatCommon;

import java.awt.*;
import java.util.Optional;

@Mod(DetailArmorBarCompatCommon.MOD_ID)
public class DetailArmorBarCompatNeoForge {
    public DetailArmorBarCompatNeoForge(IEventBus modEventBus) {
        modEventBus.addListener(this::onClientSetup);
    }

    public void onClientSetup(FMLClientSetupEvent event) {
        DetailArmorBarCompatCommon.MOD_COMPATS.forEach((itemId, info) -> {
            Optional<Holder.Reference<Item>> optionalItem = BuiltInRegistries.ITEM.get(itemId);
            if (optionalItem.isEmpty())
                return;
            Item item = optionalItem.get().value();

            if (item.getDefaultInstance().has(DataComponents.EQUIPPABLE)) {
                DetailArmorBarAPI.customArmorBarBuilder().armor(item).render((stack) -> new ArmorBarRenderManager(
                        info.getLocation(),
                        info.getSize(),
                        info.getSize(),
                        new TextureOffset(info.getFullOffset().getKey(), info.getFullOffset().getValue()),
                        new TextureOffset(info.getHalfOffset().getKey(), info.getHalfOffset().getValue()),
                        new TextureOffset(info.getFullOutlineOffset().getKey(), info.getFullOutlineOffset().getValue()),
                        new TextureOffset(info.getHalfOutlineOffset().getKey(), info.getHalfOutlineOffset().getValue())
                )).register();
            } else {
                DetailArmorBarAPI.customItemBarBuilder().item(item).render((stack) -> new ItemBarRenderManager(
                        info.getLocation(),
                        info.getSize(),
                        info.getSize() / 2,
                        new TextureOffset(info.getFullOffset().getKey(), info.getFullOffset().getValue()),
                        new TextureOffset(info.getFullOutlineOffset().getKey(), info.getFullOutlineOffset().getValue()),
                        true,
                        Color.WHITE
                )).register();
            }
        });
    }
}
