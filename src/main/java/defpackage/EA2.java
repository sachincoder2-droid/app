package defpackage;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class EA2 {
    public final TextPaint a;
    public final boolean b;
    public final boolean d;
    public C5294jf0 e;
    public final Layout f;
    public final int g;
    public final int h;
    public final int i;
    public final float j;
    public final float k;
    public final boolean l;
    public final Paint.FontMetricsInt m;
    public final int n;
    public final CN0[] o;
    public C8890x5 q;
    public final boolean c = true;
    public final Rect p = new Rect();

    /* JADX WARN: Code duplicated, block: B:88:0x01dc  */
    public EA2(CharSequence charSequence, float f, TextPaint textPaint, int i, TextUtils.TruncateAt truncateAt, int i2, boolean z, int i3, int i4, int i5, int i6, int i7, int i8, C8948xI0 c8948xI0) {
        boolean z2;
        C5328jm2 c5328jm2;
        Layout layoutA;
        long j;
        int i9;
        Paint.FontMetricsInt fontMetricsInt;
        boolean zA;
        BoringLayout boringLayoutA;
        this.a = textPaint;
        this.b = z;
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicA = JA2.a(i2);
        Layout.Alignment alignment = AbstractC9399yz2.a;
        Layout.Alignment alignment2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? Layout.Alignment.ALIGN_NORMAL : AbstractC9399yz2.b : AbstractC9399yz2.a : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean z3 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, C6141mp.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsA = c8948xI0.a();
            double d = f;
            int iCeil = (int) Math.ceil(d);
            C5328jm2 c5328jm3 = AbstractC3013b73.a;
            if (metricsA == null || c8948xI0.b() > f || z3) {
                z2 = true;
                this.l = false;
                c5328jm2 = c5328jm3;
                layoutA = c5328jm2.a(new C6936pm2(charSequence, 0, charSequence.length(), textPaint, iCeil, textDirectionHeuristicA, alignment2, i3, truncateAt, (int) Math.ceil(d), 1.0f, 0.0f, i8, z, true, i4, i5, i6, i7, null, null));
            } else {
                this.l = true;
                if (iCeil < 0) {
                    throw new IllegalArgumentException("negative width".toString());
                }
                if (iCeil < 0) {
                    throw new IllegalArgumentException("negative ellipsized width".toString());
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    z2 = true;
                    boringLayoutA = AbstractC6953pr.a(charSequence, textPaint, iCeil, alignment2, 1.0f, 0.0f, metricsA, z, true, truncateAt, iCeil);
                } else {
                    z2 = true;
                    boringLayoutA = AbstractC7221qr.a(charSequence, textPaint, iCeil, alignment2, 1.0f, 0.0f, metricsA, z, truncateAt, iCeil);
                }
                layoutA = boringLayoutA;
                c5328jm2 = c5328jm3;
            }
            this.f = layoutA;
            Trace.endSection();
            int iMin = Math.min(layoutA.getLineCount(), i3);
            this.g = iMin;
            int i10 = iMin - 1;
            this.d = iMin >= i3 && (layoutA.getEllipsisCount(i10) > 0 || layoutA.getLineEnd(i10) != charSequence.length());
            long j2 = JA2.b;
            if (z) {
                j = j2;
            } else {
                if (this.l) {
                    zA = Build.VERSION.SDK_INT >= 33 ? AbstractC6953pr.c((BoringLayout) layoutA) : false;
                } else {
                    StaticLayout staticLayout = (StaticLayout) layoutA;
                    int i11 = Build.VERSION.SDK_INT;
                    zA = i11 >= 33 ? AbstractC6400nm2.a(staticLayout) : i11 >= 28 ? z2 : false;
                }
                if (zA) {
                    j = j2;
                } else {
                    TextPaint paint = layoutA.getPaint();
                    CharSequence text = layoutA.getText();
                    Rect rectB = AbstractC8755wa3.b(paint, text, layoutA.getLineStart(0), layoutA.getLineEnd(0));
                    int lineAscent = layoutA.getLineAscent(0);
                    int i12 = rectB.top;
                    int topPadding = i12 < lineAscent ? lineAscent - i12 : layoutA.getTopPadding();
                    rectB = iMin != 1 ? AbstractC8755wa3.b(paint, text, layoutA.getLineStart(i10), layoutA.getLineEnd(i10)) : rectB;
                    int lineDescent = layoutA.getLineDescent(i10);
                    int i13 = rectB.bottom;
                    int bottomPadding = i13 > lineDescent ? i13 - lineDescent : layoutA.getBottomPadding();
                    if (topPadding == 0 && bottomPadding == 0) {
                        j = j2;
                    } else {
                        j = (((long) bottomPadding) & 4294967295L) | (((long) topPadding) << 32);
                    }
                }
            }
            CN0[] cn0Arr = ((layoutA.getText() instanceof Spanned) && (AbstractC5927m13.b((Spanned) layoutA.getText(), CN0.class) || layoutA.getText().length() <= 0)) ? (CN0[]) ((Spanned) layoutA.getText()).getSpans(0, layoutA.getText().length(), CN0.class) : null;
            this.o = cn0Arr;
            if (cn0Arr != null) {
                int iMax = 0;
                int iMax2 = 0;
                for (CN0 cn0 : cn0Arr) {
                    int i14 = cn0.k;
                    iMax = i14 < 0 ? Math.max(iMax, Math.abs(i14)) : iMax;
                    int i15 = cn0.l;
                    if (i15 < 0) {
                        iMax2 = Math.max(iMax, Math.abs(i15));
                    }
                }
                j2 = (iMax == 0 && iMax2 == 0) ? JA2.b : (((long) iMax) << 32) | (((long) iMax2) & 4294967295L);
            }
            this.h = Math.max((int) (j >> 32), (int) (j2 >> 32));
            this.i = Math.max((int) (j & 4294967295L), (int) (j2 & 4294967295L));
            TextPaint textPaint2 = this.a;
            CN0[] cn0Arr2 = this.o;
            int i16 = this.g - 1;
            Layout layout = this.f;
            if (layout.getLineStart(i16) != layout.getLineEnd(i16) || cn0Arr2 == null || cn0Arr2.length == 0) {
                i9 = 0;
                fontMetricsInt = null;
            } else {
                SpannableString spannableString = new SpannableString("\u200b");
                if (cn0Arr2.length == 0) {
                    throw new NoSuchElementException("Array is empty.");
                }
                CN0 cn1 = cn0Arr2[0];
                spannableString.setSpan(new CN0(cn1.a, spannableString.length(), (i16 == 0 || !cn1.e) ? cn1.e : false, cn1.e, cn1.f), 0, spannableString.length(), 33);
                i9 = 0;
                StaticLayout staticLayoutA = c5328jm2.a(new C6936pm2(spannableString, 0, spannableString.length(), textPaint2, Reader.READ_DONE, textDirectionHeuristicA, AbstractC7608sI0.a, Reader.READ_DONE, null, Reader.READ_DONE, 1.0f, 0.0f, 0, this.b, this.c, 0, 0, 0, 0, null, null));
                fontMetricsInt = new Paint.FontMetricsInt();
                fontMetricsInt.ascent = staticLayoutA.getLineAscent(0);
                fontMetricsInt.descent = staticLayoutA.getLineDescent(0);
                fontMetricsInt.top = staticLayoutA.getLineTop(0);
                fontMetricsInt.bottom = staticLayoutA.getLineBottom(0);
            }
            this.n = fontMetricsInt != null ? fontMetricsInt.bottom - ((int) (e(i10) - g(i10))) : i9;
            this.m = fontMetricsInt;
            Layout layout2 = this.f;
            this.j = AbstractC5833lf3.c(layout2, i10, layout2.getPaint());
            Layout layout3 = this.f;
            this.k = AbstractC5833lf3.d(layout3, i10, layout3.getPaint());
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final int a() {
        boolean z = this.d;
        Layout layout = this.f;
        return (z ? layout.getLineBottom(this.g - 1) : layout.getHeight()) + this.h + this.i + this.n;
    }

    public final float b(int i) {
        if (i == this.g - 1) {
            return this.j + this.k;
        }
        return 0.0f;
    }

    public final C8890x5 c() {
        C8890x5 c8890x5 = this.q;
        if (c8890x5 != null) {
            return c8890x5;
        }
        C8890x5 c8890x6 = new C8890x5(this.f);
        this.q = c8890x6;
        return c8890x6;
    }

    public final float d(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.h + ((i != this.g + (-1) || (fontMetricsInt = this.m) == null) ? this.f.getLineBaseline(i) : g(i) - fontMetricsInt.ascent);
    }

    public final float e(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        int i2 = this.g;
        int i3 = i2 - 1;
        Layout layout = this.f;
        if (i != i3 || (fontMetricsInt = this.m) == null) {
            return this.h + layout.getLineBottom(i) + (i == i2 + (-1) ? this.i : 0);
        }
        return layout.getLineBottom(i - 1) + fontMetricsInt.bottom;
    }

    public final int f(int i) {
        Layout layout = this.f;
        return layout.getEllipsisStart(i) == 0 ? layout.getLineEnd(i) : layout.getText().length();
    }

    public final float g(int i) {
        return this.f.getLineTop(i) + (i == 0 ? 0 : this.h);
    }

    public final float h(int i, boolean z) {
        return b(this.f.getLineForOffset(i)) + c().u(i, true, z);
    }

    public final float i(int i, boolean z) {
        return b(this.f.getLineForOffset(i)) + c().u(i, false, z);
    }

    public final C5294jf0 j() {
        C5294jf0 c5294jf0 = this.e;
        if (c5294jf0 != null) {
            return c5294jf0;
        }
        Layout layout = this.f;
        C5294jf0 c5294jf1 = new C5294jf0(layout.getText(), layout.getText().length(), this.a.getTextLocale());
        this.e = c5294jf1;
        return c5294jf1;
    }
}
