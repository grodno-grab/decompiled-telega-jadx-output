package org.telegram.ui.Components;

import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class CornerPath extends Path {
    private static ArrayList recycled;
    private boolean isPathCreated;
    private int paddingX;
    private int paddingY;
    private final ArrayList rects;
    private float rectsUnionDiffDelta;
    protected boolean useCornerPathImplementation;

    public CornerPath() {
        this.isPathCreated = false;
        this.useCornerPathImplementation = true;
        this.rectsUnionDiffDelta = 0.0f;
        this.rects = new ArrayList(1);
    }

    public CornerPath(int i) {
        this.isPathCreated = false;
        this.useCornerPathImplementation = true;
        this.rectsUnionDiffDelta = 0.0f;
        this.rects = new ArrayList(i);
    }

    public void setPadding(int i, int i2) {
        this.paddingX = i;
        this.paddingY = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007e  */
    @Override // android.graphics.Path
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void addRect(android.graphics.RectF r9, android.graphics.Path.Direction r10) {
        /*
            r8 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto La1
            boolean r0 = r8.useCornerPathImplementation
            if (r0 != 0) goto Lc
            goto La1
        Lc:
            java.util.ArrayList r10 = r8.rects
            int r10 = r10.size()
            if (r10 <= 0) goto L29
            java.util.ArrayList r10 = r8.rects
            int r0 = r10.size()
            int r0 = r0 + (-1)
            java.lang.Object r10 = r10.get(r0)
            android.graphics.RectF r10 = (android.graphics.RectF) r10
            boolean r10 = r10.contains(r9)
            if (r10 == 0) goto L29
            return
        L29:
            java.util.ArrayList r10 = r8.rects
            int r10 = r10.size()
            r0 = 0
            if (r10 <= 0) goto L7e
            float r10 = r9.top
            java.util.ArrayList r1 = r8.rects
            int r2 = r1.size()
            int r2 = r2 + (-1)
            java.lang.Object r1 = r1.get(r2)
            android.graphics.RectF r1 = (android.graphics.RectF) r1
            float r1 = r1.top
            float r10 = r10 - r1
            float r10 = java.lang.Math.abs(r10)
            float r1 = r8.rectsUnionDiffDelta
            int r10 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r10 > 0) goto L7e
            float r10 = r9.bottom
            java.util.ArrayList r1 = r8.rects
            int r2 = r1.size()
            int r2 = r2 + (-1)
            java.lang.Object r1 = r1.get(r2)
            android.graphics.RectF r1 = (android.graphics.RectF) r1
            float r1 = r1.bottom
            float r10 = r10 - r1
            float r10 = java.lang.Math.abs(r10)
            float r1 = r8.rectsUnionDiffDelta
            int r10 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r10 > 0) goto L7e
            java.util.ArrayList r10 = r8.rects
            int r1 = r10.size()
            int r1 = r1 + (-1)
            java.lang.Object r10 = r10.get(r1)
            android.graphics.RectF r10 = (android.graphics.RectF) r10
            r10.union(r9)
            goto L9e
        L7e:
            java.util.ArrayList r10 = org.telegram.ui.Components.CornerPath.recycled
            if (r10 == 0) goto L91
            int r10 = r10.size()
            if (r10 <= 0) goto L91
            java.util.ArrayList r10 = org.telegram.ui.Components.CornerPath.recycled
            java.lang.Object r10 = r10.remove(r0)
            android.graphics.RectF r10 = (android.graphics.RectF) r10
            goto L96
        L91:
            android.graphics.RectF r10 = new android.graphics.RectF
            r10.<init>()
        L96:
            r10.set(r9)
            java.util.ArrayList r9 = r8.rects
            r9.add(r10)
        L9e:
            r8.isPathCreated = r0
            goto Lbc
        La1:
            float r0 = r9.left
            int r1 = r8.paddingX
            float r1 = (float) r1
            float r3 = r0 - r1
            float r0 = r9.top
            int r2 = r8.paddingY
            float r2 = (float) r2
            float r4 = r0 - r2
            float r0 = r9.right
            float r5 = r0 + r1
            float r9 = r9.bottom
            float r6 = r9 + r2
            r2 = r8
            r7 = r10
            super.addRect(r3, r4, r5, r6, r7)
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.CornerPath.addRect(android.graphics.RectF, android.graphics.Path$Direction):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007c  */
    @Override // android.graphics.Path
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void addRect(float r8, float r9, float r10, float r11, android.graphics.Path.Direction r12) {
        /*
            r7 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L9f
            boolean r0 = r7.useCornerPathImplementation
            if (r0 != 0) goto Lc
            goto L9f
        Lc:
            java.util.ArrayList r12 = r7.rects
            int r12 = r12.size()
            if (r12 <= 0) goto L29
            java.util.ArrayList r12 = r7.rects
            int r0 = r12.size()
            int r0 = r0 + (-1)
            java.lang.Object r12 = r12.get(r0)
            android.graphics.RectF r12 = (android.graphics.RectF) r12
            boolean r12 = r12.contains(r8, r9, r10, r11)
            if (r12 == 0) goto L29
            return
        L29:
            java.util.ArrayList r12 = r7.rects
            int r12 = r12.size()
            r0 = 0
            if (r12 <= 0) goto L7c
            java.util.ArrayList r12 = r7.rects
            int r1 = r12.size()
            int r1 = r1 + (-1)
            java.lang.Object r12 = r12.get(r1)
            android.graphics.RectF r12 = (android.graphics.RectF) r12
            float r12 = r12.top
            float r12 = r9 - r12
            float r12 = java.lang.Math.abs(r12)
            float r1 = r7.rectsUnionDiffDelta
            int r12 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r12 > 0) goto L7c
            java.util.ArrayList r12 = r7.rects
            int r1 = r12.size()
            int r1 = r1 + (-1)
            java.lang.Object r12 = r12.get(r1)
            android.graphics.RectF r12 = (android.graphics.RectF) r12
            float r12 = r12.bottom
            float r12 = r11 - r12
            float r12 = java.lang.Math.abs(r12)
            float r1 = r7.rectsUnionDiffDelta
            int r12 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r12 > 0) goto L7c
            java.util.ArrayList r12 = r7.rects
            int r1 = r12.size()
            int r1 = r1 + (-1)
            java.lang.Object r12 = r12.get(r1)
            android.graphics.RectF r12 = (android.graphics.RectF) r12
            r12.union(r8, r9, r10, r11)
            goto L9c
        L7c:
            java.util.ArrayList r12 = org.telegram.ui.Components.CornerPath.recycled
            if (r12 == 0) goto L8f
            int r12 = r12.size()
            if (r12 <= 0) goto L8f
            java.util.ArrayList r12 = org.telegram.ui.Components.CornerPath.recycled
            java.lang.Object r12 = r12.remove(r0)
            android.graphics.RectF r12 = (android.graphics.RectF) r12
            goto L94
        L8f:
            android.graphics.RectF r12 = new android.graphics.RectF
            r12.<init>()
        L94:
            r12.set(r8, r9, r10, r11)
            java.util.ArrayList r8 = r7.rects
            r8.add(r12)
        L9c:
            r7.isPathCreated = r0
            goto Lb2
        L9f:
            int r0 = r7.paddingX
            float r0 = (float) r0
            float r2 = r8 - r0
            int r8 = r7.paddingY
            float r8 = (float) r8
            float r3 = r9 - r8
            float r4 = r10 + r0
            float r5 = r11 + r8
            r1 = r7
            r6 = r12
            super.addRect(r2, r3, r4, r5, r6)
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.CornerPath.addRect(float, float, float, float, android.graphics.Path$Direction):void");
    }

    @Override // android.graphics.Path
    public void reset() {
        super.reset();
        if (Build.VERSION.SDK_INT < 34 || !this.useCornerPathImplementation) {
            return;
        }
        resetRects();
    }

    @Override // android.graphics.Path
    public void rewind() {
        super.rewind();
        if (Build.VERSION.SDK_INT < 34 || !this.useCornerPathImplementation) {
            return;
        }
        resetRects();
    }

    private void resetRects() {
        if (recycled == null) {
            recycled = new ArrayList(this.rects.size());
        }
        recycled.addAll(this.rects);
        this.rects.clear();
        this.isPathCreated = false;
    }

    public void closeRects() {
        if (Build.VERSION.SDK_INT < 34 || !this.useCornerPathImplementation || this.isPathCreated) {
            return;
        }
        createClosedPathsFromRects(this.rects);
        this.isPathCreated = true;
    }

    public void setUseCornerPathImplementation(boolean z) {
        this.useCornerPathImplementation = z;
    }

    public void setRectsUnionDiffDelta(float f) {
        this.rectsUnionDiffDelta = f;
    }

    private void createClosedPathsFromRects(List list) {
        if (list.isEmpty()) {
            return;
        }
        boolean z = false;
        if (list.size() == 1) {
            super.addRect(((RectF) list.get(0)).left - this.paddingX, ((RectF) list.get(0)).top - this.paddingY, ((RectF) list.get(0)).right + this.paddingX, ((RectF) list.get(0)).bottom + this.paddingY, Path.Direction.CW);
            return;
        }
        RectF rectF = (RectF) list.get(0);
        int size = list.size() - 1;
        super.moveTo(rectF.left - this.paddingX, rectF.top - this.paddingY);
        for (int i = 1; i < list.size(); i++) {
            RectF rectF2 = (RectF) list.get(i);
            if (rectF2.width() != 0.0f) {
                float f = rectF.bottom;
                float f2 = this.paddingY;
                float f3 = f + f2;
                float f4 = rectF2.top;
                if (f3 >= f4 - f2) {
                    float f5 = rectF.left;
                    if (f5 <= rectF2.right) {
                        float f6 = rectF.right;
                        float f7 = rectF2.left;
                        if (f6 >= f7) {
                            if (f5 != f7) {
                                super.lineTo(f5 - this.paddingX, f4);
                                super.lineTo(rectF2.left - this.paddingX, rectF2.top);
                            }
                            rectF = rectF2;
                        }
                    }
                }
                z = true;
                size = i;
                break;
            }
        }
        super.lineTo(rectF.left - this.paddingX, rectF.bottom + this.paddingY);
        super.lineTo(rectF.right + this.paddingX, rectF.bottom + this.paddingY);
        for (int i2 = size - 1; i2 >= 0; i2--) {
            RectF rectF3 = (RectF) list.get(i2);
            if (rectF3.width() != 0.0f) {
                float f8 = rectF.right;
                if (f8 != rectF3.right) {
                    super.lineTo(f8 + this.paddingX, rectF.top);
                    super.lineTo(rectF3.right + this.paddingX, rectF.top);
                }
                rectF = rectF3;
            }
        }
        super.lineTo(rectF.right + this.paddingX, rectF.top - this.paddingY);
        super.close();
        if (z) {
            createClosedPathsFromRects(list.subList(size, list.size()));
        }
    }
}
