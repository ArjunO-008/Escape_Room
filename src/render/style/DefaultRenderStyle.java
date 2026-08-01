package render.style;

import map.model.RenderStyle;

public class DefaultRenderStyle {

    public static RenderStyle get() {
        RenderStyle style = new RenderStyle();

        style.setWidth(32);
        style.setHeight(32);
        style.setOffsetX(0);
        style.setOffsetY(0);
        style.setRotation(0.0);
        style.setVisible(true);
        style.setOpacity(1.0f);
        style.setFlipX(false);
        style.setFlipY(false);

        return style;

    }

}
