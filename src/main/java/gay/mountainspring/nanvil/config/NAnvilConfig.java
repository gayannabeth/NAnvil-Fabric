package gay.mountainspring.nanvil.config;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Paths;

import com.google.gson.Gson;
import com.google.gson.InstanceCreator;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;

import gay.mountainspring.nanvil.NAnvil;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.text.Text;
import net.minecraft.util.JsonHelper;
import net.minecraft.util.math.MathHelper;

public class NAnvilConfig {
	private NAnvilConfig() {}
	
	public static NAnvilConfig getInstance() {return INSTANCE;}
	
	private static NAnvilConfig INSTANCE = new NAnvilConfig();
	
	private static final NAnvilConfig.Serializer SERIALIZER = new NAnvilConfig.Serializer();
	
	public float getNoRepairCostChance() {
		return this.netheriteAnvilNoRepairCostChance;
	}
	
	public float getNetheriteAnvilAdditionalDamage() {
		return this.netheriteAnvilAdditionalDamage;
	}
	
	private float netheriteAnvilNoRepairCostChance = 0.5f;
	private float netheriteAnvilAdditionalDamage = 2.0f;
	
	public static void init() {
		File file = Paths.get("config/nanvil.json").toFile();
		Gson gson = NAnvil.GSON;
		
		try {
			if (!file.exists()) createNewConfigFile(file);
			FileReader fileReader = new FileReader(file);
			
			INSTANCE = gson.fromJson(fileReader, NAnvilConfig.class);
			
			if (INSTANCE == null) INSTANCE = new NAnvilConfig();
			
			INSTANCE.netheriteAnvilNoRepairCostChance = MathHelper.clamp(INSTANCE.netheriteAnvilNoRepairCostChance, 0.0f, 1.0f);
			INSTANCE.netheriteAnvilAdditionalDamage = MathHelper.clamp(INSTANCE.netheriteAnvilAdditionalDamage, 0.0f, 1000.0f);
			
			fileReader.close();
		} catch (IOException ioe) {
			ioe.printStackTrace();
		}
		
		NAnvil.LOGGER.info("Chance of not increasing item repair cost when using netherite anvil: " + INSTANCE.netheriteAnvilNoRepairCostChance);
		NAnvil.LOGGER.info("Damage from falling netherite anvil: " + (INSTANCE.netheriteAnvilAdditionalDamage + 2.0f));
	}
	
	public static void save() {
		File file = Paths.get("config/nanvil.json").toFile();
		Gson gson = NAnvil.GSON;
		
		try {
			if (!file.exists()) file.createNewFile();
			FileWriter fileWriter = new FileWriter(file, false);
			
			gson.toJson(INSTANCE, fileWriter);
			
			fileWriter.close();
		} catch (IOException ioe) {
			ioe.printStackTrace();
		}
	}
	
	private static void createNewConfigFile(File file) throws IOException {
		file.createNewFile();
		FileWriter fileWriter = new FileWriter(file);
		Gson gson = NAnvil.GSON;
		gson.toJson(new NAnvilConfig(), fileWriter);
		fileWriter.close();
	}
	
	public static ConfigBuilder getConfigBuilder() {
		ConfigBuilder builder =  ConfigBuilder.create()
				.setTitle(Text.translatable(NAnvil.MOD_ID + ".config"))
				.setSavingRunnable(new Runnable() {
					@Override
					public void run() {
						save();
					}
				});
		
		ConfigCategory cat = builder.getOrCreateCategory(Text.of("dummy"));
		
		ConfigEntryBuilder entryBuilder = builder.entryBuilder();
		
		cat.addEntry(entryBuilder.startFloatField(Text.translatable(NAnvil.MOD_ID + ".config.netherite_anvil.no_repair_cost_chance"), INSTANCE.netheriteAnvilNoRepairCostChance)
				.setDefaultValue(0.5f)
				.setTooltip(Text.translatable(NAnvil.MOD_ID + ".config.netherite_anvil.no_repair_cost_chance.tooltip"))
				.setSaveConsumer(f -> INSTANCE.netheriteAnvilNoRepairCostChance = f)
				.build())
		.addEntry(entryBuilder.startFloatField(Text.translatable(NAnvil.MOD_ID + ".config.netherite_anvil.extra_damage"), INSTANCE.netheriteAnvilAdditionalDamage)
				.setDefaultValue(2.0f)
				.setTooltip(Text.translatable(NAnvil.MOD_ID + ".config.netherite_anvil.extra_damage.tooltip"))
				.setSaveConsumer(f -> INSTANCE.netheriteAnvilAdditionalDamage = f)
				.build());
		
		return builder;
	}
	
	public static NAnvilConfig.Serializer getSerializer() {
		return SERIALIZER;
	}
	
	private static class Serializer implements JsonSerializer<NAnvilConfig>, JsonDeserializer<NAnvilConfig>, InstanceCreator<NAnvilConfig> {
		@Override
		public NAnvilConfig createInstance(Type type) {
			return new NAnvilConfig();
		}
		
		@Override
		public NAnvilConfig deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
			if (json.isJsonObject()) {
				JsonObject jsonObject = json.getAsJsonObject();
				float noRepairCostChance = JsonHelper.getFloat(jsonObject, "netherite_anvil_no_repair_cost_chance", 0.5f);
				float netheriteAnvilExtraFallDamage = JsonHelper.getFloat(jsonObject, "netherite_anvil_additional_damage", 2.0f);
				NAnvilConfig config = new NAnvilConfig();
				config.netheriteAnvilNoRepairCostChance = MathHelper.clamp(noRepairCostChance, 0.0f, 1.0f);
				config.netheriteAnvilAdditionalDamage = netheriteAnvilExtraFallDamage < 0.0f ? 0.0f : netheriteAnvilExtraFallDamage;
				return config;
			} else {
				throw new JsonParseException("Given json element is not a json object!");
			}
		}
		
		@Override
		public JsonElement serialize(NAnvilConfig src, Type typeOfSrc, JsonSerializationContext context) {
			JsonObject jsonObject = new JsonObject();
			jsonObject.addProperty("netherite_anvil_no_repair_cost_chance", src.netheriteAnvilNoRepairCostChance);
			jsonObject.addProperty("netherite_anvil_additional_damage", src.netheriteAnvilAdditionalDamage);
			return jsonObject;
		}
	}
}