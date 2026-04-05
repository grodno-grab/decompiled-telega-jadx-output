package org.telegram.ui.Components;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.LeadingMarginSpan;
import android.text.style.LineHeightSpan;
import android.text.style.MetricAffectingSpan;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.graphics.ColorUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeSet;
import kotlin.KotlinVersion;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AnimatedTextView;

/* JADX INFO: loaded from: classes6.dex */
public class QuoteSpan implements LeadingMarginSpan {
    public static int COLLAPSE_LINES = 3;
    public boolean adaptLineHeight = true;
    private final Paint backgroundPaint;
    private final Path backgroundPath;
    private final float[] backgroundPathRadii;
    public QuoteCollapsedPart collapsedSpan;
    private int color;
    public final boolean edit;
    public int end;
    private ButtonBounce expandBounce;
    private ExpandDrawable expandDrawable;
    private boolean expandPressed;
    private AnimatedFloat expandScale;
    private AnimatedTextView.AnimatedTextDrawable expandText;
    private boolean expandTextCollapsed;
    private int expandTextWidth;
    public boolean first;
    public boolean isCollapsing;
    public boolean last;
    private final Paint linePaint;
    private final Path linePath;
    private final float[] linePathRadii;
    private SpannableString newline;
    private final Drawable quoteDrawable;
    public boolean rtl;
    public boolean singleLine;
    public int start;
    public final QuoteStyleSpan styleSpan;

    public static class QuoteButtonNewLineSpan extends CharacterStyle {
        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
    }

    public QuoteSpan(boolean z, boolean z2, QuoteStyleSpan quoteStyleSpan) {
        Paint paint = new Paint(1);
        this.backgroundPaint = paint;
        this.backgroundPathRadii = new float[8];
        this.backgroundPath = new Path();
        Paint paint2 = new Paint(1);
        this.linePaint = paint2;
        this.linePathRadii = new float[8];
        this.linePath = new Path();
        this.color = -1;
        this.edit = z;
        this.styleSpan = quoteStyleSpan;
        this.isCollapsing = z2;
        this.quoteDrawable = ApplicationLoader.applicationContext.getResources().getDrawable(R.drawable.mini_quote).mutate();
        paint2.setColor(this.color);
        paint.setColor(ColorUtils.setAlphaComponent(this.color, 30));
    }

    public void setColor(int i) {
        if (this.color != i) {
            Drawable drawable = this.quoteDrawable;
            this.color = i;
            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            this.linePaint.setColor(i);
            this.backgroundPaint.setColor(ColorUtils.setAlphaComponent(i, 30));
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return AndroidUtilities.dp(this.adaptLineHeight ? 8.0f : 10.0f);
    }

    public static class QuoteStyleSpan extends MetricAffectingSpan implements LineHeightSpan {
        public QuoteSpan span;

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            if (textPaint == null) {
                return;
            }
            textPaint.setTextSize(AndroidUtilities.dp(this.span.edit ? 16.0f : SharedConfig.fontSize - 2));
        }

        @Override // android.text.style.MetricAffectingSpan
        public void updateMeasureState(TextPaint textPaint) {
            textPaint.setTextSize(AndroidUtilities.dp(this.span.edit ? 16.0f : SharedConfig.fontSize - 2));
            textPaint.setTextScaleX(this.span.edit ? 1.1f : 1.0f);
        }

        @Override // android.text.style.LineHeightSpan
        public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
            QuoteSpan quoteSpan = this.span;
            if (quoteSpan.adaptLineHeight) {
                int i5 = quoteSpan.singleLine ? 7 : 2;
                if (i <= quoteSpan.start) {
                    fontMetricsInt.ascent -= AndroidUtilities.dp((quoteSpan.last ? 2 : 0) + i5);
                    fontMetricsInt.top -= AndroidUtilities.dp((this.span.last ? 2 : 0) + i5);
                }
                if (i2 >= this.span.end) {
                    float f = i5;
                    fontMetricsInt.descent += AndroidUtilities.dp(f);
                    fontMetricsInt.bottom += AndroidUtilities.dp(f);
                }
            }
        }
    }

    public static int putQuote(Spannable spannable, int i, int i2, boolean z) {
        if (spannable == null) {
            return -1;
        }
        QuoteSpan[] quoteSpanArr = (QuoteSpan[]) spannable.getSpans(i, i2, QuoteSpan.class);
        if (quoteSpanArr != null && quoteSpanArr.length > 0) {
            return -1;
        }
        int iClamp = Utilities.clamp(i, spannable.length(), 0);
        int iClamp2 = Utilities.clamp(i2, spannable.length(), 0);
        QuoteStyleSpan quoteStyleSpan = new QuoteStyleSpan();
        QuoteSpan quoteSpan = new QuoteSpan(false, z, quoteStyleSpan);
        quoteStyleSpan.span = quoteSpan;
        quoteSpan.start = iClamp;
        quoteSpan.end = iClamp2;
        spannable.setSpan(quoteStyleSpan, iClamp, iClamp2, 33);
        spannable.setSpan(quoteSpan, iClamp, iClamp2, 33);
        return iClamp2;
    }

    public static int putQuoteToEditable(Editable editable, int i, int i2, boolean z) {
        if (editable == null) {
            return -1;
        }
        int iClamp = Utilities.clamp(i, editable.length(), 0);
        int iClamp2 = Utilities.clamp(i2, editable.length(), 0);
        if (iClamp > 0 && editable.charAt(iClamp - 1) != '\n') {
            editable.insert(iClamp, "\n");
            iClamp++;
            iClamp2++;
        }
        int i3 = iClamp2 + 1;
        if (iClamp2 >= editable.length() || editable.charAt(iClamp2) != '\n') {
            editable.insert(iClamp2, "\n");
        }
        QuoteStyleSpan quoteStyleSpan = new QuoteStyleSpan();
        QuoteSpan quoteSpan = new QuoteSpan(true, z, quoteStyleSpan);
        quoteStyleSpan.span = quoteSpan;
        quoteSpan.start = iClamp;
        quoteSpan.end = iClamp2;
        editable.setSpan(quoteSpan, Utilities.clamp(iClamp, editable.length(), 0), Utilities.clamp(iClamp2, editable.length(), 0), 33);
        editable.setSpan(quoteStyleSpan, Utilities.clamp(iClamp, editable.length(), 0), Utilities.clamp(iClamp2, editable.length(), 0), 33);
        editable.insert(Utilities.clamp(iClamp2, editable.length(), 0), "\ufeff");
        editable.delete(Utilities.clamp(iClamp2, editable.length(), 0), Utilities.clamp(i3, editable.length(), 0));
        return i3;
    }

    public static void removeQuoteFromEditable(Editable editable, int i, int i2) {
        if (editable == null) {
            return;
        }
        int iClamp = Utilities.clamp(i, editable.length(), 0);
        int iClamp2 = Utilities.clamp(i2, editable.length(), 0);
        QuoteSpan[] quoteSpanArr = (QuoteSpan[]) editable.getSpans(iClamp, iClamp2, QuoteSpan.class);
        for (QuoteSpan quoteSpan : quoteSpanArr) {
            int spanStart = editable.getSpanStart(quoteSpan);
            int spanEnd = editable.getSpanEnd(quoteSpan);
            editable.removeSpan(quoteSpan);
            Object obj = quoteSpan.styleSpan;
            if (obj != null) {
                editable.removeSpan(obj);
            }
            Object obj2 = quoteSpan.collapsedSpan;
            if (obj2 != null) {
                editable.removeSpan(obj2);
            }
            if (spanStart > 0 && spanStart < editable.length()) {
                int i3 = spanStart - 1;
                if (editable.charAt(i3) == '\n') {
                    editable.delete(i3, spanStart);
                    spanEnd--;
                }
            }
            if (spanEnd < editable.length() && editable.charAt(spanEnd) == '\n') {
                editable.delete(spanEnd, spanEnd + 1);
            }
        }
        if (quoteSpanArr.length <= 0 || iClamp2 > editable.length()) {
            return;
        }
        editable.insert(iClamp2, "\ufeff");
        editable.delete(iClamp2, iClamp2 + 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList updateQuoteBlocks(android.view.View r17, android.text.Layout r18, java.util.ArrayList r19, boolean[] r20) {
        /*
            Method dump skipped, instruction units count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.QuoteSpan.updateQuoteBlocks(android.view.View, android.text.Layout, java.util.ArrayList, boolean[]):java.util.ArrayList");
    }

    public static ArrayList updateQuoteBlocksSpanned(Layout layout, ArrayList arrayList) {
        if (layout == null) {
            if (arrayList != null) {
                arrayList.clear();
            }
            return arrayList;
        }
        CharSequence text = layout.getText();
        if (text == null || !(text instanceof Spanned)) {
            if (arrayList != null) {
                arrayList.clear();
            }
            return arrayList;
        }
        Spanned spanned = (Spanned) text;
        if (arrayList != null) {
            arrayList.clear();
        }
        for (QuoteSpan quoteSpan : (QuoteSpan[]) spanned.getSpans(0, spanned.length(), QuoteSpan.class)) {
            boolean z = quoteSpan.last;
            Block block = new Block(null, layout, spanned, quoteSpan);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(block);
        }
        return arrayList;
    }

    public static class Block {
        public final int bottom;
        public RectF collapseButtonBounds;
        public final TextPaint paint;
        public final QuoteSpan span;
        public final int top;
        public final View view;
        public final int width;

        public Block(View view, Layout layout, Spanned spanned, QuoteSpan quoteSpan) {
            int i;
            int i2;
            this.view = view;
            this.span = quoteSpan;
            this.paint = layout.getPaint();
            quoteSpan.start = spanned.getSpanStart(quoteSpan);
            int spanEnd = spanned.getSpanEnd(quoteSpan);
            quoteSpan.end = spanEnd;
            if (spanEnd - 1 >= 0 && spanEnd < spanned.length() && spanned.charAt(quoteSpan.end) != '\n' && spanned.charAt(quoteSpan.end - 1) == '\n') {
                quoteSpan.end--;
            }
            int lineForOffset = layout.getLineForOffset(quoteSpan.start);
            int lineForOffset2 = layout.getLineForOffset(quoteSpan.end);
            quoteSpan.singleLine = lineForOffset2 - lineForOffset < 1;
            quoteSpan.first = lineForOffset <= 0;
            quoteSpan.last = lineForOffset2 + 1 >= layout.getLineCount();
            if (quoteSpan.edit) {
                int lineTop = layout.getLineTop(lineForOffset);
                if (quoteSpan.singleLine) {
                    i = 0;
                } else {
                    i = (quoteSpan.first ? 2 : 0) + 3;
                }
                this.top = lineTop + AndroidUtilities.dp(3 - i);
                int lineBottom = layout.getLineBottom(lineForOffset2);
                if (quoteSpan.singleLine) {
                    i2 = 0;
                } else {
                    i2 = (quoteSpan.last ? 2 : 0) + 3;
                }
                this.bottom = lineBottom - AndroidUtilities.dp(2 - i2);
            } else {
                this.top = layout.getLineTop(lineForOffset) + AndroidUtilities.dp(3 - (quoteSpan.singleLine ? 1 : 2));
                this.bottom = layout.getLineBottom(lineForOffset2) - AndroidUtilities.dp(2 - (quoteSpan.singleLine ? 1 : 2));
            }
            quoteSpan.rtl = false;
            float fMax = 0.0f;
            while (lineForOffset <= lineForOffset2) {
                fMax = Math.max(fMax, layout.getLineRight(lineForOffset));
                if (layout.getLineLeft(lineForOffset) > 0.0f) {
                    quoteSpan.rtl = true;
                }
                lineForOffset++;
            }
            this.width = (int) Math.ceil(fMax);
            if (!quoteSpan.edit || view == null) {
                return;
            }
            if (quoteSpan.expandScale == null) {
                quoteSpan.expandScale = new AnimatedFloat(view, 350L, CubicBezierInterpolator.EASE_OUT_QUINT);
            }
            if (quoteSpan.expandDrawable == null) {
                quoteSpan.expandDrawable = new ExpandDrawable(view);
            }
            if (quoteSpan.expandText == null) {
                AnimatedTextView.AnimatedTextDrawable animatedTextDrawable = new AnimatedTextView.AnimatedTextDrawable();
                quoteSpan.expandText = animatedTextDrawable;
                animatedTextDrawable.setTextSize(AndroidUtilities.dp(11.0f));
                quoteSpan.expandText.setHacks(true, true, true);
                quoteSpan.expandText.setCallback(view);
                quoteSpan.expandText.setOverrideFullWidth((int) (AndroidUtilities.displaySize.x * 0.3f));
                AnimatedTextView.AnimatedTextDrawable animatedTextDrawable2 = quoteSpan.expandText;
                quoteSpan.expandTextCollapsed = false;
                animatedTextDrawable2.setText(LocaleController.getString(R.string.QuoteCollapse), false);
                quoteSpan.expandTextWidth = (int) Math.ceil(Math.max(quoteSpan.expandText.getPaint().measureText(LocaleController.getString(R.string.QuoteExpand)), quoteSpan.expandText.getPaint().measureText(LocaleController.getString(r9))));
            }
            if (quoteSpan.expandBounce == null) {
                quoteSpan.expandBounce = new ButtonBounce(view);
            }
        }

        public void draw(Canvas canvas, float f, int i, int i2, float f2, TextPaint textPaint) {
            this.span.setColor(i2);
            int iDp = this.span.edit ? i : this.width + AndroidUtilities.dp(32.0f);
            if (iDp >= ((double) i) * 0.95d) {
                iDp = i;
            }
            canvas.save();
            canvas.translate(0.0f, f);
            RectF rectF = AndroidUtilities.rectTmp;
            rectF.set(0.0f, this.top, iDp, this.bottom);
            float[] fArr = this.span.backgroundPathRadii;
            fArr[7] = 0.0f;
            fArr[6] = 0.0f;
            fArr[1] = 0.0f;
            fArr[0] = 0.0f;
            float fDp = AndroidUtilities.dp(4.0f);
            fArr[5] = fDp;
            fArr[4] = fDp;
            fArr[3] = fDp;
            fArr[2] = fDp;
            this.span.backgroundPath.rewind();
            QuoteSpan quoteSpan = this.span;
            Path path = quoteSpan.backgroundPath;
            float[] fArr2 = quoteSpan.backgroundPathRadii;
            Path.Direction direction = Path.Direction.CW;
            path.addRoundRect(rectF, fArr2, direction);
            QuoteSpan quoteSpan2 = this.span;
            canvas.drawPath(quoteSpan2.backgroundPath, quoteSpan2.backgroundPaint);
            QuoteSpan quoteSpan3 = this.span;
            if (quoteSpan3.edit && this.view != null) {
                boolean z = quoteSpan3.isCollapsing;
                if (z != quoteSpan3.expandTextCollapsed) {
                    AnimatedTextView.AnimatedTextDrawable animatedTextDrawable = quoteSpan3.expandText;
                    quoteSpan3.expandTextCollapsed = z;
                    animatedTextDrawable.setText(LocaleController.getString(z ? R.string.QuoteExpand : R.string.QuoteCollapse), true);
                }
                int iDp2 = (int) (AndroidUtilities.dp(23.66f) + this.span.expandText.getCurrentWidth());
                int iDp3 = AndroidUtilities.dp(17.66f);
                int iDp4 = AndroidUtilities.dp(3.333f);
                if (this.collapseButtonBounds == null) {
                    this.collapseButtonBounds = new RectF();
                }
                float f3 = iDp - iDp4;
                this.collapseButtonBounds.set(r10 - iDp2, r8 - iDp3, f3, this.bottom - iDp4);
                float scale = this.span.expandScale.set(hasButton()) * this.span.expandBounce.getScale(0.02f);
                if (scale > 0.0f) {
                    canvas.save();
                    canvas.scale(scale, scale, f3, this.bottom - iDp4);
                    float f4 = iDp3 / 2.0f;
                    canvas.drawRoundRect(this.collapseButtonBounds, f4, f4, this.span.backgroundPaint);
                    AnimatedTextView.AnimatedTextDrawable animatedTextDrawable2 = this.span.expandText;
                    int iDp5 = (int) (this.collapseButtonBounds.left + AndroidUtilities.dp(6.0f));
                    RectF rectF2 = this.collapseButtonBounds;
                    animatedTextDrawable2.setBounds(iDp5, (int) rectF2.top, (int) (rectF2.right - AndroidUtilities.dp(17.66f)), (int) this.collapseButtonBounds.bottom);
                    this.span.expandText.setTextColor(i2);
                    this.span.expandText.draw(canvas);
                    int iDp6 = AndroidUtilities.dp(14.0f);
                    ExpandDrawable expandDrawable = this.span.expandDrawable;
                    float f5 = iDp6;
                    int iDp7 = (int) ((this.collapseButtonBounds.right - AndroidUtilities.dp(3.33f)) - f5);
                    float f6 = f5 / 2.0f;
                    expandDrawable.setBounds(iDp7, (int) ((this.collapseButtonBounds.centerY() - f6) + AndroidUtilities.dp(0.33f)), (int) (this.collapseButtonBounds.right - AndroidUtilities.dp(3.33f)), (int) (this.collapseButtonBounds.centerY() + f6 + AndroidUtilities.dp(0.33f)));
                    this.span.expandDrawable.setColor(i2);
                    this.span.expandDrawable.setState(!r2.isCollapsing);
                    this.span.expandDrawable.draw(canvas);
                    canvas.restore();
                }
            }
            rectF.set(-AndroidUtilities.dp(3.0f), this.top, 0.0f, this.bottom);
            float[] fArr3 = this.span.linePathRadii;
            float fDp2 = AndroidUtilities.dp(4.0f);
            fArr3[7] = fDp2;
            fArr3[6] = fDp2;
            fArr3[1] = fDp2;
            fArr3[0] = fDp2;
            QuoteSpan quoteSpan4 = this.span;
            float[] fArr4 = quoteSpan4.linePathRadii;
            fArr4[5] = 0.0f;
            fArr4[4] = 0.0f;
            fArr4[3] = 0.0f;
            fArr4[2] = 0.0f;
            quoteSpan4.linePath.rewind();
            QuoteSpan quoteSpan5 = this.span;
            quoteSpan5.linePath.addRoundRect(rectF, quoteSpan5.linePathRadii, direction);
            QuoteSpan quoteSpan6 = this.span;
            canvas.drawPath(quoteSpan6.linePath, quoteSpan6.linePaint);
            if (!this.span.rtl) {
                int intrinsicHeight = (int) (((this.top + this.bottom) - r2.quoteDrawable.getIntrinsicHeight()) / 2.0f);
                if (intrinsicHeight > this.top + AndroidUtilities.dp(8.0f)) {
                    intrinsicHeight = this.top + AndroidUtilities.dp(4.0f);
                }
                Drawable drawable = this.span.quoteDrawable;
                drawable.setBounds((iDp - drawable.getIntrinsicWidth()) - AndroidUtilities.dp(4.0f), intrinsicHeight, iDp - AndroidUtilities.dp(4.0f), this.span.quoteDrawable.getIntrinsicHeight() + intrinsicHeight);
                this.span.quoteDrawable.setAlpha((int) (255.0f * f2));
                this.span.quoteDrawable.draw(canvas);
            }
            canvas.restore();
        }

        public int buttonWidth() {
            return AndroidUtilities.dp(23.66f) + this.span.expandTextWidth + (AndroidUtilities.dp(3.333f) * 2);
        }

        public boolean hasButton() {
            return this.span.edit && ((float) (this.bottom - this.top)) > (this.paint.getTextSize() * 1.3f) * ((float) QuoteSpan.COLLAPSE_LINES);
        }
    }

    public static boolean onTouch(MotionEvent motionEvent, int i, ArrayList arrayList, Runnable runnable) {
        if (arrayList == null) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                Block block = (Block) it.next();
                boolean z2 = block.hasButton() && block.collapseButtonBounds.contains(motionEvent.getX(), motionEvent.getY() - ((float) i));
                if (motionEvent.getAction() == 0) {
                    QuoteSpan quoteSpan = block.span;
                    quoteSpan.expandPressed = z2;
                    ButtonBounce buttonBounce = quoteSpan.expandBounce;
                    if (buttonBounce != null) {
                        buttonBounce.setPressed(z2);
                    }
                } else if (motionEvent.getAction() == 1) {
                    QuoteSpan quoteSpan2 = block.span;
                    if (quoteSpan2.expandPressed && z2) {
                        quoteSpan2.isCollapsing = !quoteSpan2.isCollapsing;
                        if (runnable != null) {
                            runnable.run();
                        }
                        z = true;
                    }
                    QuoteSpan quoteSpan3 = block.span;
                    quoteSpan3.expandPressed = false;
                    ButtonBounce buttonBounce2 = quoteSpan3.expandBounce;
                    if (buttonBounce2 != null) {
                        buttonBounce2.setPressed(false);
                    }
                } else if (motionEvent.getAction() == 3) {
                    QuoteSpan quoteSpan4 = block.span;
                    quoteSpan4.expandPressed = false;
                    ButtonBounce buttonBounce3 = quoteSpan4.expandBounce;
                    if (buttonBounce3 != null) {
                        buttonBounce3.setPressed(false);
                    }
                }
                if (block.span.expandPressed || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    public static void mergeQuotes(SpannableStringBuilder spannableStringBuilder, ArrayList arrayList) {
        if (arrayList == null || spannableStringBuilder == null) {
            return;
        }
        TreeSet<Integer> treeSet = new TreeSet();
        HashMap map = new HashMap();
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                break;
            }
            TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i);
            if (messageEntity.offset + messageEntity.length <= spannableStringBuilder.length()) {
                int i2 = messageEntity.offset;
                int i3 = messageEntity.length + i2;
                if (messageEntity instanceof TLRPC.TL_messageEntityBlockquote) {
                    treeSet.add(Integer.valueOf(i2));
                    treeSet.add(Integer.valueOf(i3));
                    map.put(Integer.valueOf(i2), Integer.valueOf((map.containsKey(Integer.valueOf(i2)) ? ((Integer) map.get(Integer.valueOf(i2))).intValue() : 0) | (messageEntity.collapsed ? 16 : 1)));
                    map.put(Integer.valueOf(i3), Integer.valueOf((map.containsKey(Integer.valueOf(i3)) ? ((Integer) map.get(Integer.valueOf(i3))).intValue() : 0) | 2));
                }
            }
            i++;
        }
        int i4 = 0;
        int i5 = 0;
        boolean z = false;
        for (Integer num : treeSet) {
            int iIntValue = num.intValue();
            int iIntValue2 = ((Integer) map.get(num)).intValue();
            if (i4 != iIntValue) {
                int i6 = iIntValue - 1;
                int i7 = (i6 < 0 || i6 >= spannableStringBuilder.length() || spannableStringBuilder.charAt(i6) != '\n') ? iIntValue : iIntValue - 1;
                if (i5 > 0) {
                    putQuoteToEditable(spannableStringBuilder, i4, i7, z);
                }
                i4 = iIntValue + 1;
                if (i4 >= spannableStringBuilder.length() || spannableStringBuilder.charAt(iIntValue) != '\n') {
                    i4 = iIntValue;
                }
            }
            if ((iIntValue2 & 2) != 0) {
                i5--;
            }
            if ((iIntValue2 & 1) != 0 || (iIntValue2 & 16) != 0) {
                i5++;
                z = (iIntValue2 & 16) != 0;
            }
        }
        if (i4 >= spannableStringBuilder.length() || i5 <= 0) {
            return;
        }
        putQuoteToEditable(spannableStringBuilder, i4, spannableStringBuilder.length(), z);
    }

    public static void normalizeQuotes(Editable editable) {
        if (editable == null) {
            return;
        }
        TreeSet<Integer> treeSet = new TreeSet();
        HashMap map = new HashMap();
        QuoteStyleSpan[] quoteStyleSpanArr = (QuoteStyleSpan[]) editable.getSpans(0, editable.length(), QuoteStyleSpan.class);
        int i = 0;
        while (true) {
            if (i >= quoteStyleSpanArr.length) {
                break;
            }
            QuoteStyleSpan quoteStyleSpan = quoteStyleSpanArr[i];
            int spanStart = editable.getSpanStart(quoteStyleSpan);
            int spanEnd = editable.getSpanEnd(quoteStyleSpan);
            treeSet.add(Integer.valueOf(spanStart));
            map.put(Integer.valueOf(spanStart), Integer.valueOf((quoteStyleSpan.span.isCollapsing ? 16 : 1) | (map.containsKey(Integer.valueOf(spanStart)) ? ((Integer) map.get(Integer.valueOf(spanStart))).intValue() : 0)));
            treeSet.add(Integer.valueOf(spanEnd));
            map.put(Integer.valueOf(spanEnd), Integer.valueOf((map.containsKey(Integer.valueOf(spanEnd)) ? ((Integer) map.get(Integer.valueOf(spanEnd))).intValue() : 0) | 2));
            editable.removeSpan(quoteStyleSpan);
            editable.removeSpan(quoteStyleSpan.span);
            i++;
        }
        int i2 = 0;
        int i3 = 0;
        boolean z = false;
        for (Integer num : treeSet) {
            int iIntValue = num.intValue();
            int iIntValue2 = ((Integer) map.get(num)).intValue();
            if (i2 != iIntValue) {
                int i4 = iIntValue - 1;
                int i5 = (i4 < 0 || i4 >= editable.length() || editable.charAt(i4) != '\n') ? iIntValue : iIntValue - 1;
                if (i3 > 0) {
                    putQuoteToEditable(editable, i2, i5, z);
                }
                i2 = iIntValue + 1;
                if (i2 >= editable.length() || editable.charAt(iIntValue) != '\n') {
                    i2 = iIntValue;
                }
            }
            if ((iIntValue2 & 2) != 0) {
                i3--;
            }
            if ((iIntValue2 & 1) != 0 || (iIntValue2 & 16) != 0) {
                i3++;
                z = (iIntValue2 & 16) != 0;
            }
        }
        if (i2 >= editable.length() || i3 <= 0) {
            return;
        }
        putQuoteToEditable(editable, i2, editable.length(), z);
    }

    public SpannableString getNewlineHack() {
        if (this.newline == null) {
            SpannableString spannableString = new SpannableString("\n");
            this.newline = spannableString;
            spannableString.setSpan(new QuoteButtonNewLineSpan(), 0, this.newline.length(), 33);
        }
        return this.newline;
    }

    public static CharSequence stripNewlineHacks(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        QuoteButtonNewLineSpan[] quoteButtonNewLineSpanArr = (QuoteButtonNewLineSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), QuoteButtonNewLineSpan.class);
        for (int length = quoteButtonNewLineSpanArr.length - 1; length >= 0; length--) {
            QuoteButtonNewLineSpan quoteButtonNewLineSpan = quoteButtonNewLineSpanArr[length];
            int spanStart = spannableStringBuilder.getSpanStart(quoteButtonNewLineSpan);
            int spanEnd = spannableStringBuilder.getSpanEnd(quoteButtonNewLineSpan);
            spannableStringBuilder.removeSpan(quoteButtonNewLineSpan);
            spannableStringBuilder.delete(spanStart, spanEnd);
        }
        return spannableStringBuilder;
    }

    public static class QuoteCollapsedPart extends CharacterStyle {
        private final QuoteSpan span;

        public QuoteCollapsedPart(QuoteSpan quoteSpan) {
            this.span = quoteSpan;
        }

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setColor(Theme.blendOver(Theme.multAlpha(textPaint.getColor(), 0.55f), Theme.multAlpha(this.span.color, 0.4f)));
        }
    }

    public static class ExpandDrawable extends Drawable {
        private int alpha;
        private final AnimatedFloat animatedState;
        private final Paint paint;
        private final Path path;
        private boolean state;
        private final View view;

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -2;
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }

        public ExpandDrawable(View view) {
            Paint paint = new Paint(1);
            this.paint = paint;
            Path path = new Path();
            this.path = path;
            this.alpha = KotlinVersion.MAX_COMPONENT_VALUE;
            this.view = view;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setStrokeWidth(AndroidUtilities.dp(1.0f));
            this.animatedState = new AnimatedFloat(view, 0L, 350L, CubicBezierInterpolator.EASE_OUT_QUINT);
            float fDpf2 = AndroidUtilities.dpf2(4.66f);
            float fDpf22 = AndroidUtilities.dpf2(2.16f);
            path.rewind();
            path.moveTo(fDpf2 / 2.0f, 0.0f);
            float f = (-fDpf2) / 2.0f;
            path.lineTo(f, 0.0f);
            float f2 = f + fDpf22;
            path.lineTo(f2, -fDpf22);
            path.moveTo(f, 0.0f);
            path.lineTo(f2, fDpf22);
        }

        public void setColor(int i) {
            this.paint.setColor(i);
            this.paint.setAlpha(this.alpha);
        }

        public void setState(boolean z) {
            if (this.state != z) {
                this.state = z;
                this.view.invalidate();
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            int iCenterX = getBounds().centerX();
            int iCenterY = getBounds().centerY();
            float f = this.animatedState.set(this.state);
            float fDpf2 = AndroidUtilities.dpf2(2.51f);
            canvas.save();
            canvas.translate(iCenterX, iCenterY);
            canvas.save();
            canvas.translate(fDpf2, fDpf2);
            canvas.rotate(45.0f);
            canvas.scale(AndroidUtilities.lerp(-1.0f, 1.0f, f), 1.0f);
            canvas.drawPath(this.path, this.paint);
            canvas.restore();
            canvas.save();
            float f2 = -fDpf2;
            canvas.translate(f2, f2);
            canvas.rotate(225.0f);
            canvas.scale(AndroidUtilities.lerp(-1.0f, 1.0f, f), 1.0f);
            canvas.drawPath(this.path, this.paint);
            canvas.restore();
            canvas.restore();
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            Paint paint = this.paint;
            this.alpha = i;
            paint.setAlpha(i);
        }
    }
}
