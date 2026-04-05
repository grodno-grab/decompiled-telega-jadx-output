package org.telegram.ui.Components.Premium;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import androidx.core.graphics.ColorUtils;
import java.util.ArrayList;
import kotlin.KotlinVersion;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.Theme;

/* JADX INFO: loaded from: classes6.dex */
public class MatrixParticlesDrawable {
    MatrixTextParticle[][] matrixTextParticles;
    ArrayList[] particles;
    int size;
    RectF excludeRect = new RectF();
    Bitmap[] bitmaps = new Bitmap[16];
    Rect drawingRect = new Rect();
    Paint paint = new Paint();

    void init() {
        this.size = AndroidUtilities.dp(16.0f);
        TextPaint textPaint = new TextPaint(65);
        textPaint.setTypeface(AndroidUtilities.getTypeface("fonts/rcondensedbold.ttf"));
        textPaint.setTextSize(this.size);
        textPaint.setColor(ColorUtils.setAlphaComponent(Theme.getColor(Theme.key_premiumStartSmallStarsColor2), 30));
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i = 0;
        while (i < 16) {
            int i2 = i < 10 ? i + 48 : i + 55;
            Bitmap[] bitmapArr = this.bitmaps;
            int i3 = this.size;
            bitmapArr[i] = Bitmap.createBitmap(i3, i3, Bitmap.Config.ARGB_8888);
            new Canvas(this.bitmaps[i]).drawText(Character.toString((char) i2), r4 >> 1, this.size, textPaint);
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    void onDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        Particle particle;
        int iWidth = this.drawingRect.width() / this.size;
        int iHeight = this.drawingRect.height() / this.size;
        if (iWidth == 0 || iHeight == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList[] arrayListArr = this.particles;
        ParticleIA particleIA = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (arrayListArr == null || arrayListArr.length != iWidth + 1) {
            this.particles = new ArrayList[iWidth + 1];
            for (int i4 = 0; i4 <= iWidth; i4++) {
                this.particles[i4] = new ArrayList();
                Particle particle2 = new Particle();
                particle2.init(iHeight, jCurrentTimeMillis);
                this.particles[i4].add(particle2);
            }
        }
        MatrixTextParticle[][] matrixTextParticleArr = this.matrixTextParticles;
        if (matrixTextParticleArr == null || matrixTextParticleArr.length != iWidth + 1 || matrixTextParticleArr[0].length != iHeight + 1) {
            this.matrixTextParticles = new MatrixTextParticle[iWidth + 1][];
            for (int i5 = 0; i5 <= iWidth; i5++) {
                this.matrixTextParticles[i5] = new MatrixTextParticle[iHeight + 1];
                for (int i6 = 0; i6 <= iHeight; i6++) {
                    this.matrixTextParticles[i5][i6] = new MatrixTextParticle();
                    this.matrixTextParticles[i5][i6].init(jCurrentTimeMillis);
                }
            }
        }
        int i7 = 0;
        while (i7 <= iWidth) {
            ArrayList arrayList = this.particles[i7];
            int i8 = 0;
            while (i8 < arrayList.size()) {
                Particle particle3 = (Particle) arrayList.get(i8);
                int i9 = 1;
                if (jCurrentTimeMillis - particle3.time > 50) {
                    int i10 = particle3.y + 1;
                    particle3.y = i10;
                    particle3.time = jCurrentTimeMillis;
                    if (i10 - particle3.len >= iHeight) {
                        if (arrayList.size() == 1) {
                            particle3.reset(jCurrentTimeMillis);
                        } else {
                            arrayList.remove(particle3);
                            i8--;
                        }
                    }
                    if (particle3.y > particle3.len && i8 == arrayList.size() - 1 && Math.abs(Utilities.fastRandom.nextInt(4)) == 0) {
                        Particle particle4 = new Particle();
                        particle4.reset(jCurrentTimeMillis);
                        arrayList.add(particle4);
                    }
                }
                int i11 = i8;
                int iMin = Math.min(particle3.y, iHeight + 1);
                int iMax = Math.max(0, particle3.y - particle3.len);
                while (iMax < iMin) {
                    int i12 = this.size;
                    float f = i12 * i7;
                    float f2 = i12 * iMax;
                    if (this.excludeRect.contains(f, f2)) {
                        i = iMax;
                        i2 = i9;
                        i3 = iMin;
                        particle = particle3;
                    } else {
                        i = iMax;
                        i3 = iMin;
                        i2 = 1;
                        particle = particle3;
                        this.matrixTextParticles[i7][iMax].draw(canvas, f, f2, jCurrentTimeMillis, Utilities.clamp(((1.0f - ((particle3.y - iMax) / (particle3.len - i9))) * 0.8f) + 0.2f, 1.0f, 0.0f));
                    }
                    iMax = i + 1;
                    i9 = i2;
                    iMin = i3;
                    particle3 = particle;
                }
                i8 = i11 + 1;
                particleIA = null;
            }
            i7++;
            particleIA = null;
        }
    }

    private class Particle {
        int len;
        long time;
        int y;

        private Particle(MatrixParticlesDrawable matrixParticlesDrawable) {
            this.len = 5;
        }

        public void init(int i, long j) {
            this.y = Math.abs(Utilities.fastRandom.nextInt() % i);
            this.time = j;
            this.len = Math.abs(Utilities.fastRandom.nextInt() % 6) + 4;
        }

        public void reset(long j) {
            this.y = 0;
            this.time = j;
            this.len = Math.abs(Utilities.fastRandom.nextInt() % 6) + 4;
        }
    }

    private class MatrixTextParticle {
        int index;
        long lastUpdateTime;
        int nextIndex;
        long nextUpdateTime;

        private MatrixTextParticle() {
        }

        public void init(long j) {
            this.index = Math.abs(Utilities.fastRandom.nextInt() % 16);
            this.nextIndex = Math.abs(Utilities.fastRandom.nextInt() % 16);
            this.lastUpdateTime = j;
            this.nextUpdateTime = j + ((long) Math.abs(Utilities.fastRandom.nextInt() % 300)) + 150;
        }

        public void draw(Canvas canvas, float f, float f2, long j, float f3) {
            long j2 = this.nextUpdateTime - j;
            if (j2 < 150) {
                float fClamp = Utilities.clamp(1.0f - (j2 / 150.0f), 1.0f, 0.0f);
                MatrixParticlesDrawable.this.paint.setAlpha((int) ((1.0f - fClamp) * f3 * 255.0f));
                MatrixParticlesDrawable matrixParticlesDrawable = MatrixParticlesDrawable.this;
                canvas.drawBitmap(matrixParticlesDrawable.bitmaps[this.index], f, f2, matrixParticlesDrawable.paint);
                MatrixParticlesDrawable.this.paint.setAlpha((int) (f3 * fClamp * 255.0f));
                MatrixParticlesDrawable matrixParticlesDrawable2 = MatrixParticlesDrawable.this;
                canvas.drawBitmap(matrixParticlesDrawable2.bitmaps[this.nextIndex], f, f2, matrixParticlesDrawable2.paint);
                MatrixParticlesDrawable.this.paint.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
                if (fClamp >= 1.0f) {
                    this.index = this.nextIndex;
                    this.lastUpdateTime = j;
                    this.nextIndex = Math.abs(Utilities.fastRandom.nextInt() % 16);
                    this.nextUpdateTime = j + ((long) Math.abs(Utilities.fastRandom.nextInt() % 300)) + 150;
                    return;
                }
                return;
            }
            MatrixParticlesDrawable.this.paint.setAlpha((int) (f3 * 255.0f));
            MatrixParticlesDrawable matrixParticlesDrawable3 = MatrixParticlesDrawable.this;
            canvas.drawBitmap(matrixParticlesDrawable3.bitmaps[this.index], f, f2, matrixParticlesDrawable3.paint);
        }
    }
}
