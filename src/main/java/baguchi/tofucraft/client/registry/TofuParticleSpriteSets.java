package baguchi.tofucraft.client.registry;

import baguchi.tofucraft.TofuCraftReload;
import baguchi.tofucraft.client.particle.ParticleSimpleStink;
import baguchi.tofucraft.client.particle.ParticleStink;
import baguchi.tofucraft.client.particle.ParticleZundaCloud;
import baguchi.tofucraft.client.particle.SoymilkDripParticle;
import baguchi.tofucraft.client.particle.SoymilkSplashParticle;
import baguchi.tofucraft.client.particle.TofuPortalParticle;
import baguchi.tofucraft.client.particle.ZundaExplosionParticle;
import baguchi.tofucraft.client.particle.ZundaExplosionSeedParticle;
import baguchi.tofucraft.registry.TofuParticleTypes;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class TofuParticleSpriteSets {
	public static final DependentDeferredRegister.ParticleProviders PARTICLE_SPRITE_SETS = DependentDeferredRegister.createParticleProviders(TofuCraftReload.MODID);
	public static final DeferredHolder<ParticleProvider<?>, ParticleProvider<SimpleParticleType>> TOFU_PORTAL = register(TofuParticleTypes.TOFU_PORTAL, TofuPortalParticle.Provider::new);
	public static final DeferredHolder<ParticleProvider<?>, ParticleProvider<SimpleParticleType>> DRIP_SOYMILK_HANG = register(TofuParticleTypes.DRIP_SOYMILK_HANG, SoymilkDripParticle.SoymilkHangProvider::new);
	public static final DeferredHolder<ParticleProvider<?>, ParticleProvider<SimpleParticleType>> DRIP_SOYMILK_FALL = register(TofuParticleTypes.DRIP_SOYMILK_FALL, SoymilkDripParticle.SoymilkFallProvider::new);
	public static final DeferredHolder<ParticleProvider<?>, ParticleProvider<SimpleParticleType>> DRIP_SOYSAUCE_HANG = register(TofuParticleTypes.DRIP_SOYSAUCE_HANG, SoymilkDripParticle.SoysauceHangProvider::new);
	public static final DeferredHolder<ParticleProvider<?>, ParticleProvider<SimpleParticleType>> DRIP_SOYSAUCE_FALL = register(TofuParticleTypes.DRIP_SOYSAUCE_FALL, SoymilkDripParticle.SoysauceFallProvider::new);
	public static final DeferredHolder<ParticleProvider<?>, ParticleProvider<SimpleParticleType>> SOYMILK_SPLASH = register(TofuParticleTypes.SOYMILK_SPLASH, SoymilkSplashParticle.Provider::new);
	public static final DeferredHolder<ParticleProvider<?>, ParticleProvider<SimpleParticleType>> SOYSAUCE_SPLASH = register(TofuParticleTypes.SOYSAUCE_SPLASH, SoymilkSplashParticle.SoysauceProvider::new);
	public static final DeferredHolder<ParticleProvider<?>, ParticleProvider<SimpleParticleType>> ZUNDA_CLOUD = register(TofuParticleTypes.ZUNDA_CLOUD, ParticleZundaCloud.CloudFactory::new);
	public static final DeferredHolder<ParticleProvider<?>, ParticleProvider<SimpleParticleType>> STINK = register(TofuParticleTypes.STINK, ParticleStink.StinkFactory::new);
	public static final DeferredHolder<ParticleProvider<?>, ParticleProvider<SimpleParticleType>> ZUNDA_EXPLOSION = register(TofuParticleTypes.ZUNDA_EXPLOSION, ZundaExplosionParticle.Provider::new);
	public static final DeferredHolder<ParticleProvider<?>, ParticleProvider<SimpleParticleType>> ZUNDA_EMIT = register(TofuParticleTypes.ZUNDA_EMIT, (c) -> new ZundaExplosionSeedParticle.Provider<>());
	public static final DeferredHolder<ParticleProvider<?>, ParticleProvider<SimpleParticleType>> SIMPLE_STINKE = register(TofuParticleTypes.SIMPLE_STINKE, ParticleSimpleStink.Provider::new);

	private static <T extends ParticleOptions> DeferredHolder<ParticleProvider<?>, ParticleProvider<T>> register(
			DeferredHolder<ParticleType<?>, ParticleType<T>> type, ParticleResources.SpriteParticleRegistration<T> provider
	) {
		return PARTICLE_SPRITE_SETS.registerSpriteRegistration(type, provider);
	}
}