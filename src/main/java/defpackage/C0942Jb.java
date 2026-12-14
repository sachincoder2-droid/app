package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Jb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0942Jb {
    public final C1357Nb a;
    public final int b;
    public final long c;
    public final EA2 d;
    public final CharSequence e;
    public final List f;

    /* JADX WARN: Code duplicated, block: B:104:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:52:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fb  */
    public C0942Jb(C1357Nb c1357Nb, int i, boolean z, long j) {
        int i2;
        int i3;
        A92[] a92Arr;
        List list;
        C6298nP1 c6298nP1;
        float fH;
        this.a = c1357Nb;
        this.b = i;
        this.c = j;
        if (C5772lS.j(j) != 0 || C5772lS.k(j) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.".toString());
        }
        if (i < 1) {
            throw new IllegalArgumentException("maxLines should be greater than 0".toString());
        }
        ZA2 za2 = c1357Nb.b;
        CharSequence charSequence = c1357Nb.h;
        CharSequence charSequence2 = charSequence;
        if (z) {
            charSequence2 = charSequence;
            if (!C3298cB2.a(za2.a.h, Xa3.m(0))) {
                charSequence2 = charSequence;
                if (!C3298cB2.a(za2.a.h, C3298cB2.c)) {
                    C7518ry1 c7518ry1 = za2.b;
                    charSequence2 = charSequence;
                    if (!C9131xz2.b(c7518ry1.a, Integer.MIN_VALUE)) {
                        int i4 = c7518ry1.a;
                        charSequence2 = charSequence;
                        if (!C9131xz2.b(i4, 5)) {
                            charSequence2 = charSequence;
                            if (!C9131xz2.b(i4, 4)) {
                                int length = charSequence.length();
                                charSequence2 = charSequence;
                                if (length != 0) {
                                    Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
                                    spannableString.setSpan(new C2078Tz0(), spannableString.length() - 1, spannableString.length() - 1, 33);
                                    charSequence2 = spannableString;
                                }
                            }
                        }
                    }
                }
            }
        }
        this.e = charSequence2;
        int i5 = za2.b.a;
        int i6 = C9131xz2.b(i5, 1) ? 3 : C9131xz2.b(i5, 2) ? 4 : C9131xz2.b(i5, 3) ? 2 : (!C9131xz2.b(i5, 5) && C9131xz2.b(i5, 6)) ? 1 : 0;
        C7518ry1 c7518ry2 = za2.b;
        boolean zB = C9131xz2.b(c7518ry2.a, 4);
        int i7 = C1958Sv0.a(c7518ry2.h, 2) ? Build.VERSION.SDK_INT <= 32 ? 2 : 4 : 0;
        int i8 = c7518ry2.g;
        int i9 = i8 & 255;
        if (Ch3.a(i9, 1)) {
            i2 = 0;
        } else if (Ch3.a(i9, 2)) {
            i2 = 1;
        } else if (Ch3.a(i9, 3)) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        int i10 = (i8 >> 8) & 255;
        if (Dh3.a(i10, 1)) {
            i3 = 0;
        } else if (Dh3.a(i10, 2)) {
            i3 = 1;
        } else if (Dh3.a(i10, 3)) {
            i3 = 2;
        } else if (Dh3.a(i10, 4)) {
            i3 = 3;
        } else {
            i3 = 0;
        }
        int i11 = (i8 >> 16) & 255;
        int i12 = (i11 != 1 && i11 == 2) ? 1 : 0;
        TextUtils.TruncateAt truncateAt = z ? TextUtils.TruncateAt.END : null;
        EA2 ea2A = a(i6, zB ? 1 : 0, truncateAt, i, i7, i2, i3, i12);
        if (!z || ea2A.a() <= C5772lS.h(j) || i <= 1) {
            this.d = ea2A;
        } else {
            int iH = C5772lS.h(j);
            int i13 = 0;
            while (true) {
                int i14 = ea2A.g;
                if (i13 >= i14) {
                    i13 = i14;
                    break;
                } else if (ea2A.e(i13) > iH) {
                    break;
                } else {
                    i13++;
                }
            }
            if (i13 >= 0 && i13 != this.b) {
                ea2A = a(i6, zB ? 1 : 0, truncateAt, i13 < 1 ? 1 : i13, i7, i2, i3, i12);
            }
            this.d = ea2A;
        }
        C8761wc c8761wc = this.a.g;
        C7192qj2 c7192qj2 = za2.a;
        c8761wc.c(c7192qj2.a.b(), AbstractC4986iW.a(d(), b()), c7192qj2.a.c());
        EA2 ea2 = this.d;
        if (ea2.f.getText() instanceof Spanned) {
            Layout layout = ea2.f;
            Spanned spanned = (Spanned) layout.getText();
            if (spanned.nextSpanTransition(-1, spanned.length(), A92.class) != spanned.length()) {
                a92Arr = (A92[]) ((Spanned) layout.getText()).getSpans(0, layout.getText().length(), A92.class);
            } else {
                a92Arr = null;
            }
        } else {
            a92Arr = null;
        }
        if (a92Arr != null) {
            int i15 = 0;
            while (i15 < a92Arr.length) {
                int i16 = i15 + 1;
                try {
                    a92Arr[i15].c.setValue(new C2088Ub2(AbstractC4986iW.a(d(), b())));
                    i15 = i16;
                } catch (ArrayIndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            }
        }
        CharSequence charSequence3 = this.e;
        if (charSequence3 instanceof Spanned) {
            Spanned spanned2 = (Spanned) charSequence3;
            Object[] spans = spanned2.getSpans(0, charSequence3.length(), C5182jE1.class);
            ArrayList arrayList = new ArrayList(spans.length);
            for (Object obj : spans) {
                C5182jE1 c5182jE1 = (C5182jE1) obj;
                int spanStart = spanned2.getSpanStart(c5182jE1);
                int spanEnd = spanned2.getSpanEnd(c5182jE1);
                int lineForOffset = this.d.f.getLineForOffset(spanStart);
                boolean z2 = lineForOffset >= this.b;
                boolean z3 = this.d.f.getEllipsisCount(lineForOffset) > 0 && spanEnd > this.d.f.getEllipsisStart(lineForOffset);
                boolean z4 = spanEnd > this.d.f(lineForOffset);
                if (z3 || z4 || z2) {
                    c6298nP1 = null;
                } else {
                    int iOrdinal = (this.d.f.isRtlCharAt(spanStart) ? EnumC6050mU1.P : EnumC6050mU1.O).ordinal();
                    if (iOrdinal == 0) {
                        fH = this.d.h(spanStart, false);
                    } else {
                        if (iOrdinal != 1) {
                            throw new C6288nN();
                        }
                        fH = this.d.h(spanStart, false) - c5182jE1.b();
                    }
                    float fB = c5182jE1.b() + fH;
                    float fD = this.d.d(lineForOffset) - c5182jE1.a();
                    c6298nP1 = new C6298nP1(fH, fD, fB, c5182jE1.a() + fD);
                }
                arrayList.add(c6298nP1);
            }
            list = arrayList;
        } else {
            list = Q50.O;
        }
        this.f = list;
    }

    public final EA2 a(int i, int i2, TextUtils.TruncateAt truncateAt, int i3, int i4, int i5, int i6, int i7) {
        C5454kF1 c5454kF1;
        float fD = d();
        C1357Nb c1357Nb = this.a;
        C8761wc c8761wc = c1357Nb.g;
        C1046Kb c1046Kb = AbstractC1150Lb.a;
        C8669wF1 c8669wF1 = c1357Nb.b.c;
        return new EA2(this.e, fD, c8761wc, i, truncateAt, c1357Nb.l, (c8669wF1 == null || (c5454kF1 = c8669wF1.b) == null) ? false : c5454kF1.a, i3, i5, i6, i7, i4, i2, c1357Nb.i);
    }

    public final float b() {
        return this.d.a();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007c  */
    public final long c(C6298nP1 c6298nP1, int i, C5407k5 c5407k5) {
        C22 c0779Hm0;
        int i2;
        char c;
        int[] iArrA;
        RectF rectFH = Lf3.h(c6298nP1);
        int i3 = (!(i == 0) && i == 1) ? 1 : 0;
        K k = new K(c5407k5, 5);
        int i4 = Build.VERSION.SDK_INT;
        EA2 ea2 = this.d;
        if (i4 >= 34) {
            ea2.getClass();
            iArrA = C8220ub.a.a(ea2, rectFH, i3, k);
            c = 1;
        } else {
            C8890x5 c8890x5C = ea2.c();
            Layout layout = ea2.f;
            if (i3 == 1) {
                c0779Hm0 = new RA0(layout.getText(), ea2.j(), false, 20);
            } else {
                CharSequence text = layout.getText();
                c0779Hm0 = i4 >= 29 ? new C0779Hm0(text, ea2.a) : new C0883Im0(text);
            }
            C22 c22 = c0779Hm0;
            int lineForVertical = layout.getLineForVertical((int) rectFH.top);
            if (rectFH.top <= ea2.e(lineForVertical) || (lineForVertical = lineForVertical + 1) < ea2.g) {
                int i5 = lineForVertical;
                int lineForVertical2 = layout.getLineForVertical((int) rectFH.bottom);
                if (lineForVertical2 != 0 || rectFH.bottom >= ea2.g(0)) {
                    int iC = Ea3.c(ea2, layout, c8890x5C, i5, rectFH, c22, k, true);
                    while (true) {
                        i2 = i5;
                        if (iC != -1 || i2 >= lineForVertical2) {
                            break;
                        }
                        i5 = i2 + 1;
                        iC = Ea3.c(ea2, layout, c8890x5C, i5, rectFH, c22, k, true);
                    }
                    if (iC == -1) {
                        c = 1;
                        iArrA = null;
                    } else {
                        int i6 = i2;
                        int i7 = iC;
                        int iC2 = Ea3.c(ea2, layout, c8890x5C, lineForVertical2, rectFH, c22, k, false);
                        int i8 = lineForVertical2;
                        while (iC2 == -1) {
                            int i9 = i6;
                            if (i9 >= i8) {
                                break;
                            }
                            int i10 = i8 - 1;
                            iC2 = Ea3.c(ea2, layout, c8890x5C, i10, rectFH, c22, k, false);
                            i6 = i9;
                            i8 = i10;
                        }
                        if (iC2 == -1) {
                            iArrA = null;
                            c = 1;
                        } else {
                            c = 1;
                            iArrA = new int[]{c22.d(i7 + 1), c22.f(iC2 - 1)};
                        }
                    }
                } else {
                    c = 1;
                    iArrA = null;
                }
            } else {
                c = 1;
                iArrA = null;
            }
        }
        return iArrA == null ? SA2.b : Pa3.b(iArrA[0], iArrA[c]);
    }

    public final float d() {
        return C5772lS.i(this.c);
    }

    public final void e(InterfaceC3024bA interfaceC3024bA) {
        Canvas canvas = R9.a;
        Canvas canvas2 = ((Q9) interfaceC3024bA).a;
        EA2 ea2 = this.d;
        if (ea2.d) {
            canvas2.save();
            canvas2.clipRect(0.0f, 0.0f, d(), b());
        }
        if (canvas2.getClipBounds(ea2.p)) {
            int i = ea2.h;
            if (i != 0) {
                canvas2.translate(0.0f, i);
            }
            C9667zz2 c9667zz2 = JA2.a;
            c9667zz2.a = canvas2;
            ea2.f.draw(c9667zz2);
            if (i != 0) {
                canvas2.translate(0.0f, (-1) * i);
            }
        }
        if (ea2.d) {
            canvas2.restore();
        }
    }

    public final void f(InterfaceC3024bA interfaceC3024bA, long j, B92 b92, C0521Ez2 c0521Ez2, AbstractC3525d30 abstractC3525d30, int i) {
        C1357Nb c1357Nb = this.a;
        C8761wc c8761wc = c1357Nb.g;
        int i2 = c8761wc.c;
        c8761wc.d(j);
        c8761wc.f(b92);
        c8761wc.g(c0521Ez2);
        c8761wc.e(abstractC3525d30);
        c8761wc.b(i);
        e(interfaceC3024bA);
        c1357Nb.g.b(i2);
    }

    public final void g(InterfaceC3024bA interfaceC3024bA, AbstractC8032tt abstractC8032tt, float f, B92 b92, C0521Ez2 c0521Ez2, AbstractC3525d30 abstractC3525d30, int i) {
        C1357Nb c1357Nb = this.a;
        C8761wc c8761wc = c1357Nb.g;
        int i2 = c8761wc.c;
        c8761wc.c(abstractC8032tt, AbstractC4986iW.a(d(), b()), f);
        c8761wc.f(b92);
        c8761wc.g(c0521Ez2);
        c8761wc.e(abstractC3525d30);
        c8761wc.b(i);
        e(interfaceC3024bA);
        c1357Nb.g.b(i2);
    }
}
