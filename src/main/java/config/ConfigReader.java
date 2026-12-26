package config;

import io.cucumber.messages.ndjson.internal.com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;
import java.util.Map;

public class ConfigReader {

    private static final String CONFIG_FILE = "env/environmentConfig.json";
    private static final Logger logger = LoggerFactory.getLogger(ConfigReader.class);
    private static RootConfig config;

    static {
        LoadConfiguration();

    }

    private static void LoadConfiguration() {

        System.out.println("Checking configuration file...");

        System.out.println("File location: " +
                ConfigReader.class.getClassLoader()
                        .getResource("environmentConfig.json"));
        try (InputStream stream = ConfigReader.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (stream == null) {
                System.err.println("config file is not found");
                logger.error("config file is not found");
                throw new RuntimeException("Configuration file - environmentConfig.json is not found");
            }
            ObjectMapper mapper = new ObjectMapper();
            config = mapper.readValue(stream, RootConfig.class);
            System.out.println("Configuration is loaded successfully");
            logger.info("Configuration is loaded successfully");

        } catch (Exception e) {
            System.err.println("failed to load the configuration from environmentConfig file");
            throw new RuntimeException("Configuration loading failed", e);

        }
    }

    public static EnvironmentConfig getActiveEnvironment() {
        String runtime = System.getProperty("env");

        String selectedEnv = (runtime !=null ) ? runtime : config.getDefaultEnv();
        System.out.println("selected environment is" + selectedEnv );

        Map<String,EnvironmentConfig> environments = config.getEnvironments();
        EnvironmentConfig environmentConfig = getActiveEnvironmentOrNull(environments,selectedEnv);
        if(environmentConfig == null)
        {
            System.err.println("Environment is not found in configuration for " + selectedEnv +
                    "and the available environments ara" + environments.keySet());
        }
        else{
            System.out.println("Environment is successfully loaded for selected environment - " + selectedEnv);
        }
        return environmentConfig;

    }
    public static EnvironmentConfig getActiveEnvironmentOrNull(Map<String,EnvironmentConfig> environments,String envName){
        if(environments == null || environments.isEmpty()){
            System.err.println("Environments map is null or empty");
            return null;
        }
        EnvironmentConfig env = environments.get(envName);
        if(env == null){
            System.err.println("Environment is not found for " + envName);
        }
        return env;

    }

}


