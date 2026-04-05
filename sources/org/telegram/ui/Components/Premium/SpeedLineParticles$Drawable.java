package org.telegram.ui.Components.Premium;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.core.graphics.ColorUtils;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.Theme;

/* JADX INFO: loaded from: classes6.dex */
public class SpeedLineParticles$Drawable {
    public final int count;
    private int lastColor;
    private float[] lines;
    public boolean paused;
    long pausedTime;
    public RectF rect = new RectF();
    public RectF screenRect = new RectF();
    private Paint paint = new Paint();
    ArrayList particles = new ArrayList();
    public float speedScale = 1.0f;
    public int size1 = 14;
    public int size2 = 12;
    public int size3 = 10;
    public long minLifeTime = 2000;
    private final float dt = 1000.0f / AndroidUtilities.screenRefreshRate;

    public SpeedLineParticles$Drawable(int i) {
        this.count = i;
        this.lines = new float[i * 4];
    }

    public void init() {
        if (this.particles.isEmpty()) {
            for (int i = 0; i < this.count; i++) {
                this.particles.add(new Particle());
            }
        }
        updateColors();
    }

    public void updateColors() {
        int alphaComponent = ColorUtils.setAlphaComponent(Theme.getColor(Theme.key_premiumStartSmallStarsColor2), 80);
        if (this.lastColor != alphaComponent) {
            this.lastColor = alphaComponent;
            this.paint.setColor(alphaComponent);
        }
    }

    public void resetPositions() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (int i = 0; i < this.particles.size(); i++) {
            ((Particle) this.particles.get(i)).genPosition(jCurrentTimeMillis, true);
        }
    }

    public void onDraw(Canvas canvas) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (int i = 0; i < this.particles.size(); i++) {
            Particle particle = (Particle) this.particles.get(i);
            if (this.paused) {
                particle.draw(canvas, i, this.pausedTime);
            } else {
                particle.draw(canvas, i, jCurrentTimeMillis);
            }
            if (jCurrentTimeMillis > particle.lifeTime || !this.screenRect.contains(particle.x, particle.y)) {
                particle.genPosition(jCurrentTimeMillis, false);
            }
        }
        canvas.drawLines(this.lines, this.paint);
    }

    private class Particle {
        private int alpha;
        float inProgress;
        private long lifeTime;
        private float vecX;
        private float vecY;
        private float x;
        private float y;

        private Particle() {
        }

        public void draw(Canvas canvas, int i, long j) {
            float[] fArr = SpeedLineParticles$Drawable.this.lines;
            int i2 = i * 4;
            float f = this.x;
            fArr[i2] = f;
            fArr[i2 + 1] = this.y;
            fArr[i2 + 2] = f + (AndroidUtilities.dp(30.0f) * this.vecX);
            SpeedLineParticles$Drawable.this.lines[i2 + 3] = this.y + (AndroidUtilities.dp(30.0f) * this.vecY);
            if (SpeedLineParticles$Drawable.this.paused) {
                return;
            }
            float fDp = AndroidUtilities.dp(4.0f);
            SpeedLineParticles$Drawable speedLineParticles$Drawable = SpeedLineParticles$Drawable.this;
            float f2 = speedLineParticles$Drawable.dt;
            float f3 = fDp * (f2 / 660.0f) * speedLineParticles$Drawable.speedScale;
            this.x += this.vecX * f3;
            this.y += this.vecY * f3;
            float f4 = this.inProgress;
            if (f4 != 1.0f) {
                float f5 = f4 + (f2 / 200.0f);
                this.inProgress = f5;
                if (f5 > 1.0f) {
                    this.inProgress = 1.0f;
                }
            }
        }

        public void genPosition(long j, boolean z) {
            this.lifeTime = j + SpeedLineParticles$Drawable.this.minLifeTime + ((long) Utilities.fastRandom.nextInt(1000));
            RectF rectF = z ? SpeedLineParticles$Drawable.this.screenRect : SpeedLineParticles$Drawable.this.rect;
            float fAbs = rectF.left + Math.abs(Utilities.fastRandom.nextInt() % rectF.width());
            float fAbs2 = rectF.top + Math.abs(Utilities.fastRandom.nextInt() % rectF.height());
            this.x = fAbs;
            this.y = fAbs2;
            double dAtan2 = Math.atan2(fAbs - SpeedLineParticles$Drawable.this.rect.centerX(), this.y - SpeedLineParticles$Drawable.this.rect.centerY());
            this.vecX = (float) Math.sin(dAtan2);
            this.vecY = (float) Math.cos(dAtan2);
            this.alpha = (int) (((Utilities.fastRandom.nextInt(50) + 50) / 100.0f) * 255.0f);
            this.inProgress = 0.0f;
        }
    }
}
