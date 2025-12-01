package co.com.flexiespumas.erp.objects;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class Meta {
    public float getWidth() {
        return width;
    }

    public void setWidth(float width) {
        this.width = width;
    }

    public float getHeight() {
        return height;
    }

    public void setHeight(float height) {
        this.height = height;
    }

    public float getDepth() {
        return depth;
    }

    public void setDepth(float depth) {
        this.depth = depth;
    }

    public float getDensity() {
        return density;
    }

    public void setDensity(float density) {
        this.density = density;
    }

    @NotNull(message = "The width cannot be empty or null")
    private float width;
    @NotNull(message = "The height cannot be empty or null")
    private float height;
    @NotNull(message = "The depth cannot be empty or null")
    private float depth;
    @NotNull(message = "The density cannot be empty or null")
    private float density;
}
