package betterwithmods.util;


import betterwithmods.BWMod;


public class ReflectionLib {

    public static final String[] POTIONHELPER_TYPE_CONVERSIONS = new String[]{"field_185213_a", "POTION_TYPE_CONVERSIONS"};
    public static final String[] POTIONHELPER_ITEM_CONVERSIONS = new String[]{"field_185214_b", "POTION_ITEM_CONVERSIONS"};

    public static final String[] MIXPREDICATE_INPUT = new String[]{"field_185198_a", "input"};

    public static final String[] MIXPREDICATE_OUTPUT = new String[]{"field_185200_c", "output"};

    public static final String[] MIXPREDICATE_REAGENT = new String[]{"reagent", "field_185199_b"};

    public static Class<Object> CLAZZ_MIXPREDICATE;

    static {
        try {
            CLAZZ_MIXPREDICATE = (Class<Object>) Class.forName("net.minecraft.potion.PotionHelper$MixPredicate");
        } catch (ClassNotFoundException e) {
            BWMod.logger.error("Failed to find MixPredicate class");
        }
    }

}
