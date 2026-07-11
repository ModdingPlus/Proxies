package moe.qbyte.proxies.configuration;

import com.google.common.collect.Lists;
import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

import java.util.List;

public class ServerConfiguration {

    public static class Configuration {
        public final ModConfigSpec.IntValue chain_length_limit;
        public final ModConfigSpec.ConfigValue<List<? extends String>> banned_proxy_targets;

        public Configuration(ModConfigSpec.Builder builder) {
            chain_length_limit = builder
                    .comment("The maximum length of proxy chains, lower values can save resources")
                    .defineInRange(
                            "chain_length_limit",
                            256,
                            0,
                            Integer.MAX_VALUE
                    );

            banned_proxy_targets = builder
                    .comment("IDs of block entities that proxies can't interact with")
                    .defineList(
                            "banned_proxy_targets",
                            Lists::newArrayList,
                            o -> true
                    );
        }
    }

    public static final Configuration CONFIGURATION;
    public static final ModConfigSpec CONFIGURATION_SPEC;
    static {
        final Pair<Configuration, ModConfigSpec> specPair = new ModConfigSpec.Builder().configure(Configuration::new);
        CONFIGURATION = specPair.getLeft();
        CONFIGURATION_SPEC = specPair.getRight();
    }
}
