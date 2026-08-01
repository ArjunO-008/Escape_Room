package map.model.runtime;

import map.model.TileProperties;

public class TileInstance {
    private String spriteId;
    private String instanceId;
    private TileProperties properties;

    public String getSpriteId() {
        return spriteId;
    }

    public void setSpriteId(String spriteId) {
        this.spriteId = spriteId;
    }

    public String getInstanceId() {
        return instanceId;
    }

    public void setInstanceId(String instanceId) {
        this.instanceId = instanceId;
    }

    public TileProperties getProperties() {
        return properties;
    }

    public void setProperties(TileProperties properties) {
        this.properties = properties;
    }

}
