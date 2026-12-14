package defpackage;

import android.graphics.Path;
import android.graphics.RectF;
import android.text.Layout;
import java.text.Bidi;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class Ea3 {
    public static final void a(InterfaceC0620Fy1 interfaceC0620Fy1, double d, double d2, double d3, double d4, double d5, double d6, double d7, boolean z, boolean z2) {
        double d8;
        double d9;
        double d10 = d5;
        double d11 = (d7 / ((double) 180)) * 3.141592653589793d;
        double dCos = Math.cos(d11);
        double dSin = Math.sin(d11);
        double d12 = ((d2 * dSin) + (d * dCos)) / d10;
        double d13 = ((d2 * dCos) + ((-d) * dSin)) / d6;
        double d14 = ((d4 * dSin) + (d3 * dCos)) / d10;
        double d15 = ((d4 * dCos) + ((-d3) * dSin)) / d6;
        double d16 = d12 - d14;
        double d17 = d13 - d15;
        double d18 = 2;
        double d19 = (d12 + d14) / d18;
        double d20 = (d13 + d15) / d18;
        double d21 = (d17 * d17) + (d16 * d16);
        if (d21 == 0.0d) {
            return;
        }
        double d22 = (1.0d / d21) - 0.25d;
        if (d22 < 0.0d) {
            double dSqrt = (float) (Math.sqrt(d21) / 1.99999d);
            a(interfaceC0620Fy1, d, d2, d3, d4, d10 * dSqrt, d6 * dSqrt, d7, z, z2);
            return;
        }
        double dSqrt2 = Math.sqrt(d22);
        double d23 = d16 * dSqrt2;
        double d24 = dSqrt2 * d17;
        if (z == z2) {
            d8 = d19 - d24;
            d9 = d20 + d23;
        } else {
            d8 = d19 + d24;
            d9 = d20 - d23;
        }
        double dAtan2 = Math.atan2(d13 - d9, d12 - d8);
        double dAtan3 = Math.atan2(d15 - d9, d14 - d8) - dAtan2;
        if (z2 != (dAtan3 >= 0.0d)) {
            dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
        }
        double d25 = d8 * d10;
        double d26 = d9 * d6;
        double d27 = (d25 * dCos) - (d26 * dSin);
        double d28 = (d26 * dCos) + (d25 * dSin);
        double d29 = 4;
        int iCeil = (int) Math.ceil(Math.abs((dAtan3 * d29) / 3.141592653589793d));
        double dCos2 = Math.cos(d11);
        double dSin2 = Math.sin(d11);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d30 = -d10;
        double d31 = d30 * dCos2;
        double d32 = d6 * dSin2;
        double d33 = (d31 * dSin3) - (d32 * dCos3);
        double d34 = d30 * dSin2;
        double d35 = d6 * dCos2;
        double d36 = (dCos3 * d35) + (dSin3 * d34);
        double d37 = dAtan3 / ((double) iCeil);
        double d38 = d;
        double d39 = dAtan2;
        double d40 = d33;
        int i = 0;
        double d41 = d36;
        double d42 = d2;
        while (i < iCeil) {
            double d43 = d39 + d37;
            double dSin4 = Math.sin(d43);
            double dCos4 = Math.cos(d43);
            double d44 = d37;
            double d45 = (((d10 * dCos2) * dCos4) + d27) - (d32 * dSin4);
            int i2 = iCeil;
            double d46 = (d35 * dSin4) + (d10 * dSin2 * dCos4) + d28;
            double d47 = (d31 * dSin4) - (d32 * dCos4);
            double d48 = (dCos4 * d35) + (dSin4 * d34);
            double d49 = d43 - d39;
            double dTan = Math.tan(d49 / d18);
            double dSqrt3 = ((Math.sqrt(((3.0d * dTan) * dTan) + d29) - ((double) 1)) * Math.sin(d49)) / ((double) 3);
            ((C1461Ob) interfaceC0620Fy1).f((float) ((d40 * dSqrt3) + d38), (float) ((d41 * dSqrt3) + d42), (float) (d45 - (dSqrt3 * d47)), (float) (d46 - (dSqrt3 * d48)), (float) d45, (float) d46);
            i++;
            dSin2 = dSin2;
            dCos2 = dCos2;
            d38 = d45;
            d42 = d46;
            iCeil = i2;
            d39 = d43;
            d41 = d48;
            d40 = d47;
            d37 = d44;
            d10 = d5;
        }
    }

    public static final float b(int i, int i2, float[] fArr) {
        return fArr[((i - i2) * 2) + 1];
    }

    /* JADX WARN: Code duplicated, block: B:143:0x0262 A[EDGE_INSN: B:143:0x0262->B:170:0x02bf BREAK  A[LOOP:5: B:153:0x027e->B:204:0x027e]] */
    public static final int c(EA2 ea2, Layout layout, C8890x5 c8890x5, int i, RectF rectF, C22 c22, K k, boolean z) {
        C8412vI0[] c8412vI0Arr;
        int i2;
        C8412vI0[] c8412vI0Arr2;
        int i3;
        int i4;
        int iF;
        int i5;
        int iD;
        Bidi bidiCreateLineBidi;
        boolean z2;
        float fA;
        float fA2;
        int lineTop = layout.getLineTop(i);
        int lineBottom = layout.getLineBottom(i);
        int lineStart = layout.getLineStart(i);
        int lineEnd = layout.getLineEnd(i);
        if (lineStart == lineEnd) {
            return -1;
        }
        int i6 = (lineEnd - lineStart) * 2;
        float[] fArr = new float[i6];
        Layout layout2 = ea2.f;
        int lineStart2 = layout2.getLineStart(i);
        int iF2 = ea2.f(i);
        if (i6 < (iF2 - lineStart2) * 2) {
            throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2".toString());
        }
        C4280fs0 c4280fs0 = new C4280fs0(ea2);
        boolean z3 = false;
        boolean z4 = layout2.getParagraphDirection(i) == 1;
        int i7 = 0;
        while (lineStart2 < iF2) {
            boolean zIsRtlCharAt = layout2.isRtlCharAt(lineStart2);
            if (z4 && !zIsRtlCharAt) {
                fA = c4280fs0.a(lineStart2, z3, z3, true);
                fA2 = c4280fs0.a(lineStart2 + 1, true, true, true);
                z2 = z4;
            } else if (z4 && zIsRtlCharAt) {
                z2 = z4;
                fA2 = c4280fs0.a(lineStart2, false, false, false);
                fA = c4280fs0.a(lineStart2 + 1, true, true, false);
            } else {
                z2 = z4;
                if (zIsRtlCharAt) {
                    float fA3 = c4280fs0.a(lineStart2, false, false, true);
                    fA = c4280fs0.a(lineStart2 + 1, true, true, true);
                    fA2 = fA3;
                } else {
                    fA = c4280fs0.a(lineStart2, false, false, false);
                    fA2 = c4280fs0.a(lineStart2 + 1, true, true, false);
                }
            }
            fArr[i7] = fA;
            fArr[i7 + 1] = fA2;
            i7 += 2;
            lineStart2++;
            z4 = z2;
            z3 = false;
        }
        Layout layout3 = (Layout) c8890x5.b;
        int lineStart3 = layout3.getLineStart(i);
        int lineEnd2 = layout3.getLineEnd(i);
        int iW = c8890x5.w(lineStart3, false);
        int iX = c8890x5.x(iW);
        int i8 = lineStart3 - iX;
        int i9 = lineEnd2 - iX;
        Bidi bidiK = c8890x5.k(iW);
        if (bidiK == null || (bidiCreateLineBidi = bidiK.createLineBidi(i8, i9)) == null) {
            c8412vI0Arr = new C8412vI0[]{new C8412vI0(lineStart3, lineEnd2, layout3.isRtlCharAt(lineStart3))};
        } else {
            int runCount = bidiCreateLineBidi.getRunCount();
            c8412vI0Arr = new C8412vI0[runCount];
            int i10 = 0;
            while (i10 < runCount) {
                int i11 = runCount;
                c8412vI0Arr[i10] = new C8412vI0(bidiCreateLineBidi.getRunStart(i10) + lineStart3, bidiCreateLineBidi.getRunLimit(i10) + lineStart3, bidiCreateLineBidi.getRunLevel(i10) % 2 == 1);
                i10++;
                runCount = i11;
            }
        }
        XB0 zb0 = z ? new ZB0(0, c8412vI0Arr.length - 1, 1) : new XB0(c8412vI0Arr.length - 1, 0, -1);
        int i12 = zb0.O;
        int i13 = zb0.P;
        int i14 = zb0.Q;
        if ((i14 <= 0 || i12 > i13) && (i14 >= 0 || i13 > i12)) {
            return -1;
        }
        while (true) {
            C8412vI0 c8412vI0 = c8412vI0Arr[i12];
            boolean z5 = c8412vI0.c;
            int iH = c8412vI0.a;
            int i15 = c8412vI0.b;
            float f = z5 ? fArr[((i15 - 1) - lineStart) * 2] : fArr[(iH - lineStart) * 2];
            float fB = z5 ? b(iH, lineStart, fArr) : b(i15 - 1, lineStart, fArr);
            boolean z6 = c8412vI0.c;
            if (z) {
                float f2 = rectF.left;
                if (fB >= f2) {
                    c8412vI0Arr2 = c8412vI0Arr;
                    float f3 = rectF.right;
                    if (f <= f3) {
                        if ((z6 || f2 > f) && (!z6 || f3 < fB)) {
                            int i16 = iH;
                            i5 = i15;
                            while (true) {
                                i2 = i14;
                                if (i5 - i16 <= 1) {
                                    break;
                                }
                                int i17 = (i5 + i16) / 2;
                                float f4 = fArr[(i17 - lineStart) * 2];
                                if ((z6 || f4 <= rectF.left) && (!z6 || f4 >= rectF.right)) {
                                    i16 = i17;
                                } else {
                                    i5 = i17;
                                }
                                i14 = i2;
                            }
                            if (!z6) {
                                i5 = i16;
                            }
                        } else {
                            i2 = i14;
                            i5 = iH;
                        }
                        int iF3 = c22.f(i5);
                        if (iF3 != -1 && (iD = c22.d(iF3)) < i15) {
                            if (iD >= iH) {
                                iH = iD;
                            }
                            if (iF3 > i15) {
                                iF3 = i15;
                            }
                            RectF rectF2 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                            int iF4 = iF3;
                            while (true) {
                                rectF2.left = z6 ? fArr[((iF4 - 1) - lineStart) * 2] : fArr[(iH - lineStart) * 2];
                                rectF2.right = z6 ? b(iH, lineStart, fArr) : b(iF4 - 1, lineStart, fArr);
                                if (((Boolean) k.j(rectF2, rectF)).booleanValue()) {
                                    break;
                                }
                                iH = c22.h(iH);
                                if (iH != -1 && iH < i15) {
                                    iF4 = c22.f(iH);
                                    if (iF4 > i15) {
                                        iF4 = i15;
                                    }
                                }
                            }
                        }
                    } else {
                        i2 = i14;
                    }
                } else {
                    i2 = i14;
                    c8412vI0Arr2 = c8412vI0Arr;
                }
                iH = -1;
                break;
            } else {
                i2 = i14;
                c8412vI0Arr2 = c8412vI0Arr;
                float f5 = rectF.left;
                if (fB < f5) {
                    i3 = -1;
                    break;
                }
                float f6 = rectF.right;
                if (f <= f6) {
                    if ((z6 || f6 < fB) && (!z6 || f5 > f)) {
                        int i18 = iH;
                        int i19 = i15;
                        while (i19 - i18 > 1) {
                            int i20 = (i19 + i18) / 2;
                            float f7 = fArr[(i20 - lineStart) * 2];
                            int i21 = i19;
                            if ((z6 || f7 <= rectF.right) && (!z6 || f7 >= rectF.left)) {
                                i19 = i21;
                                i18 = i20;
                            } else {
                                i19 = i20;
                            }
                        }
                        i4 = z6 ? i19 : i18;
                    } else {
                        i4 = i15 - 1;
                    }
                    int iD2 = c22.d(i4 + 1);
                    if (iD2 == -1 || (iF = c22.f(iD2)) <= iH) {
                        i3 = -1;
                        break;
                    }
                    if (iD2 < iH) {
                        iD2 = iH;
                    }
                    if (iF <= i15) {
                        i15 = iF;
                    }
                    RectF rectF3 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                    int iD3 = iD2;
                    while (true) {
                        rectF3.left = z6 ? fArr[((i15 - 1) - lineStart) * 2] : fArr[(iD3 - lineStart) * 2];
                        rectF3.right = z6 ? b(iD3, lineStart, fArr) : b(i15 - 1, lineStart, fArr);
                        if (((Boolean) k.j(rectF3, rectF)).booleanValue()) {
                            i3 = i15;
                            break;
                        }
                        i15 = c22.i(i15);
                        if (i15 == -1 || i15 <= iH) {
                            i3 = -1;
                            break;
                        }
                        iD3 = c22.d(i15);
                        if (iD3 < iH) {
                            iD3 = iH;
                        }
                    }
                } else {
                    i3 = -1;
                    break;
                }
                iH = i3;
            }
            if (iH >= 0) {
                return iH;
            }
            if (i12 == i13) {
                return -1;
            }
            i12 += i2;
            c8412vI0Arr = c8412vI0Arr2;
            i14 = i2;
        }
    }

    public static C8916xA0 d(T30 t30, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 1;
        }
        return new C8916xA0(t30, i, 0);
    }

    public static C9588zg2 e() {
        return new C9588zg2(0);
    }

    public static C0149Bk2 f(float f, float f2, Object obj, int i) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            f2 = 1500.0f;
        }
        if ((i & 4) != 0) {
            obj = null;
        }
        return new C0149Bk2(f, f2, obj);
    }

    public static final C1461Ob g(List list, InterfaceC0620Fy1 interfaceC0620Fy1) {
        AbstractC3506cz1 abstractC3506cz1;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        List list2 = list;
        C1461Ob c1461Ob = (C1461Ob) interfaceC0620Fy1;
        int i = c1461Ob.a.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
        Path path = c1461Ob.a;
        path.rewind();
        c1461Ob.l(i);
        AbstractC3506cz1 abstractC3506cz2 = list.isEmpty() ? C1140Ky1.c : (AbstractC3506cz1) list2.get(0);
        int size = list.size();
        float f13 = 0.0f;
        int i2 = 0;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        float f19 = 0.0f;
        while (i2 < size) {
            AbstractC3506cz1 abstractC3506cz3 = (AbstractC3506cz1) list2.get(i2);
            if (abstractC3506cz3 instanceof C1140Ky1) {
                c1461Ob.e();
                i2 = i2;
                abstractC3506cz3 = abstractC3506cz3;
                size = size;
                f = f13;
                c1461Ob = c1461Ob;
                path = path;
                f14 = f18;
                f16 = f14;
                f15 = f19;
            } else {
                if (abstractC3506cz3 instanceof C2387Wy1) {
                    C2387Wy1 c2387Wy1 = (C2387Wy1) abstractC3506cz3;
                    float f20 = c2387Wy1.c;
                    f14 += f20;
                    float f21 = c2387Wy1.d;
                    f15 += f21;
                    path.rMoveTo(f20, f21);
                    f18 = f14;
                    f19 = f15;
                } else if (abstractC3506cz3 instanceof C1555Oy1) {
                    C1555Oy1 c1555Oy1 = (C1555Oy1) abstractC3506cz3;
                    f14 = c1555Oy1.c;
                    float f22 = c1555Oy1.d;
                    c1461Ob.i(f14, f22);
                    f15 = f22;
                    f19 = f15;
                    f18 = f14;
                } else if (abstractC3506cz3 instanceof C2283Vy1) {
                    C2283Vy1 c2283Vy1 = (C2283Vy1) abstractC3506cz3;
                    float f23 = c2283Vy1.c;
                    float f24 = c2283Vy1.d;
                    path.rLineTo(f23, f24);
                    f14 += c2283Vy1.c;
                    f15 += f24;
                } else {
                    if (abstractC3506cz3 instanceof C1451Ny1) {
                        C1451Ny1 c1451Ny1 = (C1451Ny1) abstractC3506cz3;
                        float f25 = c1451Ny1.c;
                        f15 = c1451Ny1.d;
                        c1461Ob.h(f25, f15);
                        f12 = c1451Ny1.c;
                    } else if (abstractC3506cz3 instanceof C2179Uy1) {
                        C2179Uy1 c2179Uy1 = (C2179Uy1) abstractC3506cz3;
                        path.rLineTo(c2179Uy1.c, f13);
                        f14 += c2179Uy1.c;
                    } else {
                        if (abstractC3506cz3 instanceof C1347My1) {
                            C1347My1 c1347My1 = (C1347My1) abstractC3506cz3;
                            c1461Ob.h(c1347My1.c, f15);
                            f12 = c1347My1.c;
                        } else if (abstractC3506cz3 instanceof C2971az1) {
                            C2971az1 c2971az1 = (C2971az1) abstractC3506cz3;
                            path.rLineTo(f13, c2971az1.c);
                            f15 += c2971az1.c;
                        } else if (abstractC3506cz3 instanceof C3238bz1) {
                            C3238bz1 c3238bz1 = (C3238bz1) abstractC3506cz3;
                            c1461Ob.h(f14, c3238bz1.c);
                            f15 = c3238bz1.c;
                        } else {
                            if (abstractC3506cz3 instanceof C2075Ty1) {
                                C2075Ty1 c2075Ty1 = (C2075Ty1) abstractC3506cz3;
                                c1461Ob.a.rCubicTo(c2075Ty1.c, c2075Ty1.d, c2075Ty1.e, c2075Ty1.f, c2075Ty1.g, c2075Ty1.h);
                                f16 = c2075Ty1.e + f14;
                                f17 = c2075Ty1.f + f15;
                                f14 += c2075Ty1.g;
                                f11 = c2075Ty1.h;
                            } else {
                                if (abstractC3506cz3 instanceof C1243Ly1) {
                                    C1243Ly1 c1243Ly1 = (C1243Ly1) abstractC3506cz3;
                                    c1461Ob.f(c1243Ly1.c, c1243Ly1.d, c1243Ly1.e, c1243Ly1.f, c1243Ly1.g, c1243Ly1.h);
                                    f5 = c1243Ly1.e;
                                    f6 = c1243Ly1.f;
                                    f7 = c1243Ly1.g;
                                    f8 = c1243Ly1.h;
                                } else if (abstractC3506cz3 instanceof C2595Yy1) {
                                    if (abstractC3506cz2.a) {
                                        f9 = f14 - f16;
                                        f10 = f15 - f17;
                                    } else {
                                        f9 = 0.0f;
                                        f10 = 0.0f;
                                    }
                                    C2595Yy1 c2595Yy1 = (C2595Yy1) abstractC3506cz3;
                                    c1461Ob.a.rCubicTo(f9, f10, c2595Yy1.c, c2595Yy1.d, c2595Yy1.e, c2595Yy1.f);
                                    f16 = c2595Yy1.c + f14;
                                    f17 = c2595Yy1.d + f15;
                                    f14 += c2595Yy1.e;
                                    f11 = c2595Yy1.f;
                                } else if (abstractC3506cz3 instanceof C1763Qy1) {
                                    if (abstractC3506cz2.a) {
                                        float f26 = 2;
                                        f14 = (f14 * f26) - f16;
                                        f15 = (f26 * f15) - f17;
                                    }
                                    C1763Qy1 c1763Qy1 = (C1763Qy1) abstractC3506cz3;
                                    c1461Ob.f(f14, f15, c1763Qy1.c, c1763Qy1.d, c1763Qy1.e, c1763Qy1.f);
                                    f5 = c1763Qy1.c;
                                    f6 = c1763Qy1.d;
                                    f7 = c1763Qy1.e;
                                    f8 = c1763Qy1.f;
                                } else if (abstractC3506cz3 instanceof C2491Xy1) {
                                    C2491Xy1 c2491Xy1 = (C2491Xy1) abstractC3506cz3;
                                    float f27 = c2491Xy1.c;
                                    float f28 = c2491Xy1.d;
                                    float f29 = c2491Xy1.e;
                                    float f30 = c2491Xy1.f;
                                    path.rQuadTo(f27, f28, f29, f30);
                                    float f31 = c2491Xy1.c + f14;
                                    f17 = f28 + f15;
                                    f14 += f29;
                                    f15 += f30;
                                    f16 = f31;
                                    i2 = i2;
                                    abstractC3506cz3 = abstractC3506cz3;
                                    size = size;
                                    c1461Ob = c1461Ob;
                                    path = path;
                                    f = 0.0f;
                                } else {
                                    if (abstractC3506cz3 instanceof C1659Py1) {
                                        C1659Py1 c1659Py1 = (C1659Py1) abstractC3506cz3;
                                        float f32 = c1659Py1.c;
                                        f15 = c1659Py1.d;
                                        float f33 = c1659Py1.e;
                                        f2 = c1659Py1.f;
                                        path.quadTo(f32, f15, f33, f2);
                                        f14 = f33;
                                        f = 0.0f;
                                        f16 = c1659Py1.c;
                                    } else if (abstractC3506cz3 instanceof C2699Zy1) {
                                        if (abstractC3506cz2.b) {
                                            f3 = f14 - f16;
                                            f4 = f15 - f17;
                                        } else {
                                            f3 = 0.0f;
                                            f4 = 0.0f;
                                        }
                                        C2699Zy1 c2699Zy1 = (C2699Zy1) abstractC3506cz3;
                                        float f34 = c2699Zy1.c;
                                        float f35 = c2699Zy1.d;
                                        path.rQuadTo(f3, f4, f34, f35);
                                        f5 = f3 + f14;
                                        float f36 = f4 + f15;
                                        f14 += c2699Zy1.c;
                                        f15 += f35;
                                        f17 = f36;
                                        i2 = i2;
                                        abstractC3506cz3 = abstractC3506cz3;
                                        size = size;
                                        c1461Ob = c1461Ob;
                                        path = path;
                                        f = 0.0f;
                                        f16 = f5;
                                    } else if (abstractC3506cz3 instanceof C1867Ry1) {
                                        if (abstractC3506cz2.b) {
                                            float f37 = 2;
                                            f14 = (f14 * f37) - f16;
                                            f15 = (f37 * f15) - f17;
                                        }
                                        C1867Ry1 c1867Ry1 = (C1867Ry1) abstractC3506cz3;
                                        float f38 = c1867Ry1.c;
                                        f2 = c1867Ry1.d;
                                        path.quadTo(f14, f15, f38, f2);
                                        f16 = f14;
                                        f = 0.0f;
                                        f14 = c1867Ry1.c;
                                    } else {
                                        if (abstractC3506cz3 instanceof C1971Sy1) {
                                            C1971Sy1 c1971Sy1 = (C1971Sy1) abstractC3506cz3;
                                            float f39 = c1971Sy1.h + f14;
                                            float f40 = c1971Sy1.i + f15;
                                            i2 = i2;
                                            size = size;
                                            abstractC3506cz1 = abstractC3506cz3;
                                            f = 0.0f;
                                            c1461Ob = c1461Ob;
                                            path = path;
                                            a(c1461Ob, f14, f15, f39, f40, c1971Sy1.c, c1971Sy1.d, c1971Sy1.e, c1971Sy1.f, c1971Sy1.g);
                                            f15 = f40;
                                            f17 = f15;
                                            f14 = f39;
                                            f16 = f14;
                                        } else {
                                            i2 = i2;
                                            abstractC3506cz1 = abstractC3506cz3;
                                            size = size;
                                            c1461Ob = c1461Ob;
                                            path = path;
                                            f = 0.0f;
                                            if (abstractC3506cz1 instanceof C1036Jy1) {
                                                C1036Jy1 c1036Jy1 = (C1036Jy1) abstractC3506cz1;
                                                double d = c1036Jy1.h;
                                                float f41 = c1036Jy1.i;
                                                abstractC3506cz3 = abstractC3506cz1;
                                                a(c1461Ob, f14, f15, d, f41, c1036Jy1.c, c1036Jy1.d, c1036Jy1.e, c1036Jy1.f, c1036Jy1.g);
                                                f14 = c1036Jy1.h;
                                                f16 = f14;
                                                f15 = f41;
                                            }
                                        }
                                        abstractC3506cz3 = abstractC3506cz1;
                                    }
                                    float f42 = f2;
                                    f17 = f15;
                                    f15 = f42;
                                }
                                f17 = f6;
                                f14 = f7;
                                f15 = f8;
                                i2 = i2;
                                abstractC3506cz3 = abstractC3506cz3;
                                size = size;
                                c1461Ob = c1461Ob;
                                path = path;
                                f = 0.0f;
                                f16 = f5;
                            }
                            f15 += f11;
                            i2 = i2;
                            abstractC3506cz3 = abstractC3506cz3;
                            size = size;
                            c1461Ob = c1461Ob;
                            path = path;
                            f = 0.0f;
                        }
                        i2++;
                        list2 = list;
                        size = size;
                        abstractC3506cz2 = abstractC3506cz3;
                        f13 = f;
                        c1461Ob = c1461Ob;
                        path = path;
                    }
                    f14 = f12;
                }
                i2 = i2;
                abstractC3506cz3 = abstractC3506cz3;
                size = size;
                f = f13;
                c1461Ob = c1461Ob;
                path = path;
                i2++;
                list2 = list;
                size = size;
                abstractC3506cz2 = abstractC3506cz3;
                f13 = f;
                c1461Ob = c1461Ob;
                path = path;
            }
            f17 = f15;
            i2++;
            list2 = list;
            size = size;
            abstractC3506cz2 = abstractC3506cz3;
            f13 = f;
            c1461Ob = c1461Ob;
            path = path;
        }
        return c1461Ob;
    }

    public static RF2 h(int i, int i2, InterfaceC5939m40 interfaceC5939m40, int i3) {
        if ((i3 & 1) != 0) {
            i = 300;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            interfaceC5939m40 = AbstractC6207n40.a;
        }
        return new RF2(i, i2, interfaceC5939m40);
    }
}
