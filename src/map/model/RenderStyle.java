package map.model;

public class RenderStyle {
    private Integer width;
    private Integer height;
    private Integer offsetX;
    private Integer offsetY;
    private Double rotation;
    private Boolean visible;
    private Float opacity;
    private Boolean flipX;
    private Boolean flipY;

    public Integer getWidth() {
        return width;
    }

    public void setWidth(Integer width) {
        this.width = width;
    }

    public Integer getHeight() {
        return height;
    }

    public void setHeight(Integer height) {
        this.height = height;
    }

    public Integer getOffsetX() {
        return offsetX;
    }

    public void setOffsetX(Integer offsetX) {
        this.offsetX = offsetX;
    }

    public Integer getOffsetY() {
        return offsetY;
    }

    public void setOffsetY(Integer offsetY) {
        this.offsetY = offsetY;
    }

    public Double getRotation() {
        return rotation;
    }

    public void setRotation(Double rotation) {
        this.rotation = rotation;
    }

    public Boolean getVisible() {
        return visible;
    }

    public void setVisible(Boolean visible) {
        this.visible = visible;
    }

    public Float getOpacity() {
        return opacity;
    }

    public void setOpacity(Float opacity) {
        this.opacity = opacity;
    }
    public Boolean getFlipX(){
        return flipX;
    }
    public void setFlipX(Boolean flipX){
        this.flipX = flipX;
    }
    public Boolean getFlipY(){
        return flipY;
    }
    public void setFlipY(Boolean flipY){
        this.flipY = flipY;
    }

}
