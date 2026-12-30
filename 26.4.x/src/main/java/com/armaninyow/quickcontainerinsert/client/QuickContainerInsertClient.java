package com.armaninyow.quickcontainerinsert.client;

import com.armaninyow.quickcontainerinsert.network.QCINetworking;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.core.WritableRegistry;
import net.minecraft.world.level.block.entity.BlockEntityTypes;

@Environment(EnvType.CLIENT)
public class QuickContainerInsertClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		QCINetworking.registerClientPackets();
		QCIClientHandler.register();
		HudElementRegistry.addLast(QCIHudRenderer.ID, QCIHudRenderer::render);

		@SuppressWarnings("unchecked")
		WritableRegistry<BlockEntityRendererProvider<?, ?>> renderers =
			(WritableRegistry<BlockEntityRendererProvider<?, ?>>) BuiltInClientRegistries.BLOCK_ENTITY_RENDERER;

		BlockEntityRenderers.register(renderers, BlockEntityTypes.BARREL, QCIBlockEntityRenderer::new);
		BlockEntityRenderers.register(renderers, BlockEntityTypes.HOPPER, QCIBlockEntityRenderer::new);
		BlockEntityRenderers.register(renderers, BlockEntityTypes.DISPENSER, QCIBlockEntityRenderer::new);
		BlockEntityRenderers.register(renderers, BlockEntityTypes.DROPPER, QCIBlockEntityRenderer::new);
		BlockEntityRenderers.register(renderers, BlockEntityTypes.BREWING_STAND, QCIBlockEntityRenderer::new);
		BlockEntityRenderers.register(renderers, BlockEntityTypes.FURNACE, QCIBlockEntityRenderer::new);
		BlockEntityRenderers.register(renderers, BlockEntityTypes.BLAST_FURNACE, QCIBlockEntityRenderer::new);
		BlockEntityRenderers.register(renderers, BlockEntityTypes.SMOKER, QCIBlockEntityRenderer::new);
	}
}