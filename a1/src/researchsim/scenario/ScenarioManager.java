package researchsim.scenario;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Singleton class which manages all the scenarios items.
 * All Scenarios loaded in a Java session (each session is when you run the project) 
 * must be registered with this manager using addScenario(Scenario), which will allow 
 * other classes in the project to access the scenario's information during run time.
 */
public class ScenarioManager {

    /** The instance of the ScenarioManager class. */
    private static ScenarioManager scenarioInstance = null;

    /** The current Scenario in the ScenarioManager. */
    private Scenario currentScenario;

    /** The dictionary of the Scenarios loaded to the ScenarioManager. */
    private Map<String, Scenario> scenarioMap = new LinkedHashMap<>();

    /**
     * Creates an instance of the ScenarioManager.
     */
    private ScenarioManager() {
    }

    /**
     * Returns the singleton instance of the scenario manager.
     * @return singleton instance
     */
    public static ScenarioManager getInstance() {
        if (scenarioInstance == null) {
            return new ScenarioManager();
        }
        return scenarioInstance;
    }

    /**
     * Gets the current scenario from the manager.
     * @return current scenario or null if none has been set
     */
    public Scenario getScenario() {
        return this.currentScenario;
    }

    /**
     * Sets the current scenario from the manager.
     * @param scenarioName the name of the scenario to set
     */
    public void setScenario(String scenarioName) {
        this.currentScenario = scenarioMap.get(scenarioName);
    }

    /**
     * Gets all the loaded scenarios in a map.
     * The order that the items should appear in the map should be the same as the order the
     * scenarios were loaded (insertion order).
     * Adding or removing elements from the returned map should not affect the original map.
     * @return all the scenarios that have been loaded
     */
    public Map<String, Scenario> getLoadedScenarios() {
        Map<String, Scenario> copyOfMap = new LinkedHashMap<>();

        for (Map.Entry<String, Scenario> entry : this.scenarioMap.entrySet()) {
            String scenarioName = entry.getKey();
            Scenario scenario = entry.getValue();

            copyOfMap.put(scenarioName, scenario);
        }

        return copyOfMap;
    }

    /**
     * Registers a scenario with the manager.
     * The Scenario should be added to a Map with its name (Scenario.getName()) as the key.
     * If a scenario with the given name has previously been added it is replaced 
     * by the new addition.
     * Upon adding a scenario it should be set as the "active" scenario (that is, 
     * it should be returned by calling getScenario()).
     * @param scenario a scenario to register with the manager
     */
    public void addScenario(Scenario scenario) {
        String scenarioName = scenario.getName();
        if (this.scenarioMap.get(scenarioName) != null) {
            this.scenarioMap.remove(scenarioName);
        }
        this.scenarioMap.put(scenarioName, scenario);
        this.setScenario(scenarioName);
    }

    /**
     * Resets the singleton by clearing all recorded scenarios.
     * That is, the Map of all scenarios that have been loaded should be empty (size() returns 0).
     */
    public void reset() {
        this.scenarioMap.clear();
        this.currentScenario = null;
    }

}
