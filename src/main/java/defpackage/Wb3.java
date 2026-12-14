package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.media.AudioRecord;
import android.util.Range;
import android.util.Rational;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public abstract class Wb3 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [ai1] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [ai1] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [uk1] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [uk1] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    public static final InterfaceC3047bF2 a(InterfaceC4458gY interfaceC4458gY, Object obj) {
        C8711wQ c8711wQ;
        AbstractC2902ai1 abstractC2902ai1 = ((AbstractC2902ai1) interfaceC4458gY).O;
        if (!abstractC2902ai1.a0) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.S;
        HI0 hi0H = S03.h(interfaceC4458gY);
        while (hi0H != null) {
            if ((((AbstractC2902ai1) hi0H.k0.f).R & 262144) != 0) {
                while (abstractC2902ai2 != null) {
                    if ((abstractC2902ai2.Q & 262144) != 0) {
                        ?? B = abstractC2902ai2;
                        ?? c8266uk1 = 0;
                        while (B != 0) {
                            if (B instanceof InterfaceC3047bF2) {
                                InterfaceC3047bF2 interfaceC3047bF2 = (InterfaceC3047bF2) B;
                                if (obj.equals(interfaceC3047bF2.s())) {
                                    return interfaceC3047bF2;
                                }
                            } else if ((B.Q & 262144) != 0 && (B instanceof AbstractC5260jY)) {
                                AbstractC2902ai1 abstractC2902ai3 = ((AbstractC5260jY) B).c0;
                                int i = 0;
                                B = B;
                                c8266uk1 = c8266uk1;
                                while (abstractC2902ai3 != null) {
                                    if ((abstractC2902ai3.Q & 262144) != 0) {
                                        i++;
                                        c8266uk1 = c8266uk1;
                                        if (i == 1) {
                                            B = abstractC2902ai3;
                                        } else {
                                            if (c8266uk1 == 0) {
                                                c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                            }
                                            if (B != 0) {
                                                c8266uk1.c(B);
                                                B = 0;
                                            }
                                            c8266uk1.c(abstractC2902ai3);
                                        }
                                    }
                                    abstractC2902ai3 = abstractC2902ai3.T;
                                    B = B;
                                    c8266uk1 = c8266uk1;
                                }
                                if (i == 1) {
                                }
                            }
                            B = S03.b(c8266uk1);
                        }
                    }
                    abstractC2902ai2 = abstractC2902ai2.S;
                }
            }
            hi0H = hi0H.s();
            abstractC2902ai2 = (hi0H == null || (c8711wQ = hi0H.k0) == null) ? null : (C2568Yr2) c8711wQ.e;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [bF2, gY, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [ai1] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [ai1] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [uk1] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [uk1] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public static final InterfaceC3047bF2 b(InterfaceC3047bF2 interfaceC3047bF2) {
        C8711wQ c8711wQ;
        AbstractC2902ai1 abstractC2902ai1 = ((AbstractC2902ai1) interfaceC3047bF2).O;
        if (!abstractC2902ai1.a0) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.S;
        HI0 hi0H = S03.h(interfaceC3047bF2);
        while (hi0H != null) {
            if ((((AbstractC2902ai1) hi0H.k0.f).R & 262144) != 0) {
                while (abstractC2902ai2 != null) {
                    if ((abstractC2902ai2.Q & 262144) != 0) {
                        ?? B = abstractC2902ai2;
                        ?? c8266uk1 = 0;
                        while (B != 0) {
                            if (B instanceof InterfaceC3047bF2) {
                                InterfaceC3047bF2 interfaceC3047bF3 = (InterfaceC3047bF2) B;
                                if (AbstractC2894ag3.b(interfaceC3047bF2.s(), interfaceC3047bF3.s()) && AbstractC8909x83.a(interfaceC3047bF2, interfaceC3047bF3)) {
                                    return interfaceC3047bF3;
                                }
                            } else if ((B.Q & 262144) != 0 && (B instanceof AbstractC5260jY)) {
                                AbstractC2902ai1 abstractC2902ai3 = ((AbstractC5260jY) B).c0;
                                int i = 0;
                                B = B;
                                c8266uk1 = c8266uk1;
                                while (abstractC2902ai3 != null) {
                                    if ((abstractC2902ai3.Q & 262144) != 0) {
                                        i++;
                                        c8266uk1 = c8266uk1;
                                        if (i == 1) {
                                            B = abstractC2902ai3;
                                        } else {
                                            if (c8266uk1 == 0) {
                                                c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                            }
                                            if (B != 0) {
                                                c8266uk1.c(B);
                                                B = 0;
                                            }
                                            c8266uk1.c(abstractC2902ai3);
                                        }
                                    }
                                    abstractC2902ai3 = abstractC2902ai3.T;
                                    B = B;
                                    c8266uk1 = c8266uk1;
                                }
                                if (i == 1) {
                                }
                            }
                            B = S03.b(c8266uk1);
                        }
                    }
                    abstractC2902ai2 = abstractC2902ai2.S;
                }
            }
            hi0H = hi0H.s();
            abstractC2902ai2 = (hi0H == null || (c8711wQ = hi0H.k0) == null) ? null : (C2568Yr2) c8711wQ.e;
        }
        return null;
    }

    public static int c(int i, int i2, int i3, int i4, int i5, Range range) {
        Rational rational = new Rational(i2, i3);
        Rational rational2 = new Rational(i4, i5);
        double dDoubleValue = rational.doubleValue();
        int iDoubleValue = (int) (rational2.doubleValue() * dDoubleValue * ((double) i));
        if (AbstractC5045ii3.a(3, "AudioConfigUtil")) {
            String.format("Base Bitrate(%dbps) * Channel Count Ratio(%d / %d) * Sample Rate Ratio(%d / %d) = %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(iDoubleValue));
        }
        if (!C7464rl.f.equals(range)) {
            Integer num = (Integer) range.clamp(Integer.valueOf(iDoubleValue));
            iDoubleValue = num.intValue();
            if (AbstractC5045ii3.a(3, "AudioConfigUtil")) {
                String.format("\nClamped to range %s -> %dbps", range, num);
            }
        }
        return iDoubleValue;
    }

    public static int d(Range range, int i, int i2, int i3) {
        ArrayList arrayList = null;
        int i4 = 0;
        int iIntValue = i3;
        while (true) {
            if (!range.contains(Integer.valueOf(iIntValue))) {
                range.toString();
            } else if (iIntValue > 0 && i > 0) {
                if (AudioRecord.getMinBufferSize(iIntValue, i == 1 ? 16 : 12, i2) > 0) {
                    return iIntValue;
                }
            }
            if (arrayList == null) {
                arrayList = new ArrayList(C7197ql.e);
                Collections.sort(arrayList, new C5849lj(i3, 0));
            }
            if (i4 >= arrayList.size()) {
                return 44100;
            }
            iIntValue = ((Integer) arrayList.get(i4)).intValue();
            i4++;
        }
    }

    public static final Typeface e(Typeface typeface, C1690Qg0 c1690Qg0, Context context) {
        ThreadLocal threadLocal = AbstractC3318cG2.a;
        if (typeface == null) {
            return null;
        }
        if (c1690Qg0.a.isEmpty()) {
            return typeface;
        }
        ThreadLocal threadLocal2 = AbstractC3318cG2.a;
        Paint paint = (Paint) threadLocal2.get();
        if (paint == null) {
            paint = new Paint();
            threadLocal2.set(paint);
        }
        paint.setTypeface(typeface);
        paint.setFontVariationSettings(Jh3.f(c1690Qg0.a, null, new C8840wu(X93.a(context)), 31));
        return paint.getTypeface();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [bF2, gY, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v0, types: [Bi0] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [ai1] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [ai1] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [uk1] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [uk1] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static final void f(InterfaceC3047bF2 interfaceC3047bF2, InterfaceC0139Bi0 interfaceC0139Bi0) {
        C8711wQ c8711wQ;
        AbstractC2902ai1 abstractC2902ai1 = ((AbstractC2902ai1) interfaceC3047bF2).O;
        if (!abstractC2902ai1.a0) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.S;
        HI0 hi0H = S03.h(interfaceC3047bF2);
        while (hi0H != null) {
            if ((((AbstractC2902ai1) hi0H.k0.f).R & 262144) != 0) {
                while (abstractC2902ai2 != null) {
                    if ((abstractC2902ai2.Q & 262144) != 0) {
                        ?? B = abstractC2902ai2;
                        ?? c8266uk1 = 0;
                        while (B != 0) {
                            boolean zBooleanValue = true;
                            if (B instanceof InterfaceC3047bF2) {
                                InterfaceC3047bF2 interfaceC3047bF3 = (InterfaceC3047bF2) B;
                                if (AbstractC2894ag3.b(interfaceC3047bF2.s(), interfaceC3047bF3.s()) && AbstractC8909x83.a(interfaceC3047bF2, interfaceC3047bF3)) {
                                    zBooleanValue = ((Boolean) interfaceC0139Bi0.k(interfaceC3047bF3)).booleanValue();
                                }
                                if (!zBooleanValue) {
                                    return;
                                }
                            } else {
                                if (((B.Q & 262144) != 0) && (B instanceof AbstractC5260jY)) {
                                    AbstractC2902ai1 abstractC2902ai3 = ((AbstractC5260jY) B).c0;
                                    int i = 0;
                                    B = B;
                                    c8266uk1 = c8266uk1;
                                    while (abstractC2902ai3 != null) {
                                        if ((abstractC2902ai3.Q & 262144) != 0) {
                                            i++;
                                            c8266uk1 = c8266uk1;
                                            if (i == 1) {
                                                B = abstractC2902ai3;
                                            } else {
                                                if (c8266uk1 == 0) {
                                                    c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                                }
                                                if (B != 0) {
                                                    c8266uk1.c(B);
                                                    B = 0;
                                                }
                                                c8266uk1.c(abstractC2902ai3);
                                            }
                                        }
                                        abstractC2902ai3 = abstractC2902ai3.T;
                                        B = B;
                                        c8266uk1 = c8266uk1;
                                    }
                                    if (i == 1) {
                                    }
                                }
                            }
                            B = S03.b(c8266uk1);
                        }
                    }
                    abstractC2902ai2 = abstractC2902ai2.S;
                }
            }
            hi0H = hi0H.s();
            abstractC2902ai2 = (hi0H == null || (c8711wQ = hi0H.k0) == null) ? null : (C2568Yr2) c8711wQ.e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [bF2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v0, types: [Bi0] */
    /* JADX WARN: Type inference failed for: r7v10, types: [ai1] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [ai1] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [uk1] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [uk1] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final void g(InterfaceC3047bF2 interfaceC3047bF2, InterfaceC0139Bi0 interfaceC0139Bi0) {
        AbstractC2902ai1 abstractC2902ai1 = ((AbstractC2902ai1) interfaceC3047bF2).O;
        if (!abstractC2902ai1.a0) {
            Cf3.d("visitSubtreeIf called on an unattached node");
            throw null;
        }
        C8266uk1 c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
        AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.T;
        if (abstractC2902ai2 == null) {
            S03.a(c8266uk1, abstractC2902ai1);
        } else {
            c8266uk1.c(abstractC2902ai2);
        }
        while (c8266uk1.m()) {
            AbstractC2902ai1 abstractC2902ai3 = (AbstractC2902ai1) c8266uk1.o(c8266uk1.Q - 1);
            if ((abstractC2902ai3.R & 262144) != 0) {
                AbstractC2902ai1 abstractC2902ai4 = abstractC2902ai3;
                while (true) {
                    if (abstractC2902ai4 != null) {
                        if ((abstractC2902ai4.Q & 262144) != 0) {
                            ?? c8266uk2 = 0;
                            ?? B = abstractC2902ai4;
                            while (B != 0) {
                                if (B instanceof InterfaceC3047bF2) {
                                    InterfaceC3047bF2 interfaceC3047bF3 = (InterfaceC3047bF2) B;
                                    EnumC2779aF2 enumC2779aF2 = (AbstractC2894ag3.b(interfaceC3047bF2.s(), interfaceC3047bF3.s()) && AbstractC8909x83.a(interfaceC3047bF2, interfaceC3047bF3)) ? (EnumC2779aF2) interfaceC0139Bi0.k(interfaceC3047bF3) : EnumC2779aF2.O;
                                    if (enumC2779aF2 != EnumC2779aF2.Q) {
                                        if (enumC2779aF2 == EnumC2779aF2.P) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((B.Q & 262144) != 0 && (B instanceof AbstractC5260jY)) {
                                    AbstractC2902ai1 abstractC2902ai5 = ((AbstractC5260jY) B).c0;
                                    int i = 0;
                                    B = B;
                                    c8266uk2 = c8266uk2;
                                    while (abstractC2902ai5 != null) {
                                        if ((abstractC2902ai5.Q & 262144) != 0) {
                                            i++;
                                            c8266uk2 = c8266uk2;
                                            if (i == 1) {
                                                B = abstractC2902ai5;
                                            } else {
                                                if (c8266uk2 == 0) {
                                                    c8266uk2 = new C8266uk1(new AbstractC2902ai1[16]);
                                                }
                                                if (B != 0) {
                                                    c8266uk2.c(B);
                                                    B = 0;
                                                }
                                                c8266uk2.c(abstractC2902ai5);
                                            }
                                        }
                                        abstractC2902ai5 = abstractC2902ai5.T;
                                        B = B;
                                        c8266uk2 = c8266uk2;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                B = S03.b(c8266uk2);
                            }
                        }
                        abstractC2902ai4 = abstractC2902ai4.T;
                    }
                }
            }
            S03.a(c8266uk1, abstractC2902ai3);
        }
    }
}
