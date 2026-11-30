package com.tuusuario.bossmod;

import com.tuusuario.bossmod.entity.BolaPiedrasEntity;
import com.tuusuario.bossmod.entity.VehiculoHibridoEntity;
import com.tuusuario.bossmod.item.BolaPiedrasItem;
import com.tuusuario.bossmod.item.FlautaOscuraItem;
import com.tuusuario.bossmod.item.NieblaItem;
import com.tuusuario.bossmod.item.SerpentinaItem;
import com.tuusuario.bossmod.item.TirachinaItem;
import com.tuusuario.bossmod.item.TotemItem;
import com.tuusuario.bossmod.network.ToggleModoVehiculoPayload;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BossMod implements ModInitializer {
    public static final String MOD_ID = "bossmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final Item TOTEM = Registry.register(
            Registries.ITEM, Identifier.of(MOD_ID, "totem"),
            new TotemItem(new Item.Settings().maxCount(1))
    );

    public static final Item TIRACHINA = Registry.register(
            Registries.ITEM, Identifier.of(MOD_ID, "tirachina"),
            new TirachinaItem(new Item.Settings().maxCount(1))
    );

    public static final Item BOLA_DE_PIEDRAS = Registry.register(
            Registries.ITEM, Identifier.of(MOD_ID, "bola_de_piedras"),
            new BolaPiedrasItem(new Item.Settings().maxCount(64))
    );

    public static final Item NIEBLA = Registry.register(
            Registries.ITEM, Identifier.of(MOD_ID, "niebla"),
            new NieblaItem(new Item.Settings().maxCount(16))
    );

    public static final Item FLAUTA_OSCURA = Registry.register(
            Registries.ITEM, Identifier.of(MOD_ID, "flauta_oscura"),
            new FlautaOscuraItem(new Item.Settings().maxCount(1))
    );

    public static final Item SERPENTINA = Registry.register(
            Registries.ITEM, Identifier.of(MOD_ID, "serpentina"),
            new SerpentinaItem(new Item.Settings().maxCount(64))
    );

    public static final EntityType<BolaPiedrasEntity> BOLA_PIEDRAS_ENTITY = Registry.register(
            Registries.ENTITY_TYPE, Identifier.of(MOD_ID, "bola_piedras"),
            EntityType.Builder.<BolaPiedrasEntity>create(BolaPiedrasEntity::new, SpawnGroup.MISC)
                    .dimensions(0.35f, 0.35f)
                    .build()
    );

    public static final EntityType<VehiculoHibridoEntity> SUV_HELICOPTERO = Registry.register(
            Registries.ENTITY_TYPE, Identifier.of(MOD_ID, "suv_helicoptero"),
            EntityType.Builder.create(VehiculoHibridoEntity::new, SpawnGroup.MISC)
                    .dimensions(1.8f, 1.6f)
                    .build()
    );

    public static final EntityType<VehiculoHibridoEntity> DEPORTIVO_VOLADOR = Registry.register(
            Registries.ENTITY_TYPE, Identifier.of(MOD_ID, "deportivo_volador"),
            EntityType.Builder.create(VehiculoHibridoEntity::new, SpawnGroup.MISC)
                    .dimensions(1.8f, 1.3f)
                    .build()
    );

    @Override
    public void onInitialize() {
        LOGGER.info("Inicializando BossMod...");

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
            entries.add(TOTEM);
            entries.add(TIRACHINA);
            entries.add(BOLA_DE_PIEDRAS);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.add(NIEBLA);
            entries.add(FLAUTA_OSCURA);
            entries.add(SERPENTINA);
        });

        PayloadTypeRegistry.playC2S().register(ToggleModoVehiculoPayload.ID, ToggleModoVehiculoPayload.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(ToggleModoVehiculoPayload.ID, (payload, context) -> {
            context.server().execute(() -> {
                if (context.player().getVehicle() instanceof VehiculoHibridoEntity vehiculo
                        && vehiculo.getControllingPassenger() == context.player()) {
                    if (payload.alternarModo()) {
                        vehiculo.alternarModo(context.player());
                    }
                    vehiculo.setInputsVerticales(payload.subir(), payload.bajar());
                }
            });
        });
    }
}
