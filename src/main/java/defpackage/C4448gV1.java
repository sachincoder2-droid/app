package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: gV1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4448gV1 extends CM {
    public static final C5407k5 r = new C5407k5(22);
    public final C7926tU2 d;
    public final float e;
    public final float f;
    public final AE2 g;
    public final float[] h;
    public final float[] i;
    public final float[] j;
    public final InterfaceC9407z10 k;
    public final C4180fV1 l;
    public final C3377cV1 m;
    public final InterfaceC9407z10 n;
    public final C4180fV1 o;
    public final C3377cV1 p;
    public final boolean q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:40:0x022c  */
    /* JADX WARN: Code duplicated, block: B:65:0x027e  */
    /* JADX WARN: Code duplicated, block: B:77:0x02b0 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public C4448gV1(String str, float[] fArr, C7926tU2 c7926tU2, float[] fArr2, InterfaceC9407z10 interfaceC9407z10, InterfaceC9407z10 interfaceC9407z11, float f, float f2, AE2 ae2, int i) {
        int i2;
        boolean z;
        C4448gV1 c4448gV1;
        double d;
        super(AbstractC9231yM.a, i, str);
        int i3 = 0;
        int i4 = 1;
        this.d = c7926tU2;
        this.e = f;
        this.f = f2;
        this.g = ae2;
        this.k = interfaceC9407z10;
        this.l = new C4180fV1(this, i4);
        this.m = new C3377cV1(this, i3);
        this.n = interfaceC9407z11;
        this.o = new C4180fV1(this, i3);
        this.p = new C3377cV1(this, i4);
        if (fArr.length != 6 && fArr.length != 9) {
            throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f >= f2) {
            throw new IllegalArgumentException("Invalid range: min=" + f + ", max=" + f2 + "; min must be strictly < max");
        }
        float[] fArr3 = new float[6];
        if (fArr.length == 9) {
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = f3 + f4 + fArr[2];
            fArr3[0] = f3 / f5;
            fArr3[1] = f4 / f5;
            float f6 = fArr[3];
            float f7 = fArr[4];
            float f8 = f6 + f7 + fArr[5];
            fArr3[2] = f6 / f8;
            fArr3[3] = f7 / f8;
            float f9 = fArr[6];
            float f10 = fArr[7];
            float f11 = f9 + f10 + fArr[8];
            fArr3[4] = f9 / f11;
            fArr3[5] = f10 / f11;
        } else {
            System.arraycopy(fArr, 0, fArr3, 0, 6);
        }
        this.h = fArr3;
        if (fArr2 == null) {
            float f12 = fArr3[0];
            float f13 = fArr3[1];
            float f14 = fArr3[2];
            float f15 = fArr3[3];
            float f16 = fArr3[4];
            float f17 = fArr3[5];
            float f18 = 1;
            float f19 = (f18 - f12) / f13;
            float f20 = (f18 - f14) / f15;
            float f21 = (f18 - f16) / f17;
            float f22 = c7926tU2.a;
            float f23 = c7926tU2.b;
            float f24 = (f18 - f22) / f23;
            float f25 = f12 / f13;
            float f26 = (f14 / f15) - f25;
            float f27 = (f22 / f23) - f25;
            float f28 = f20 - f19;
            float f29 = (f16 / f17) - f25;
            float f30 = (((f24 - f19) * f26) - (f27 * f28)) / (((f21 - f19) * f26) - (f28 * f29));
            float f31 = (f27 - (f29 * f30)) / f26;
            float f32 = (1.0f - f31) - f30;
            float f33 = f32 / f13;
            float f34 = f31 / f15;
            float f35 = f30 / f17;
            this.i = new float[]{f33 * f12, f32, ((1.0f - f12) - f13) * f33, f34 * f14, f31, ((1.0f - f14) - f15) * f34, f35 * f16, f30, ((1.0f - f16) - f17) * f35};
        } else {
            if (fArr2.length != 9) {
                throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
            }
            this.i = fArr2;
        }
        this.j = Rh3.k(this.i);
        float fB = Ig3.b(fArr3);
        float[] fArr4 = GM.a;
        if (fB / Ig3.b(GM.b) > 0.9f) {
            float[] fArr5 = GM.a;
            float f36 = fArr3[0];
            float f37 = fArr5[0];
            float f38 = fArr3[1];
            float f39 = fArr5[1];
            float f40 = fArr3[2] - fArr5[2];
            float f41 = fArr3[3] - fArr5[3];
            float f42 = fArr3[4];
            float f43 = fArr5[4];
            float f44 = fArr3[5];
            float f45 = fArr5[5];
            float[] fArr6 = {f36 - f37, f38 - f39, f40, f41, f42 - f43, f44 - f45};
            if (Ig3.d(fArr6[0], fArr6[1], f37 - f43, f39 - f45) < 0.0f) {
                i2 = 0;
            } else if (Ig3.d(fArr5[0] - fArr5[2], fArr5[1] - fArr5[3], fArr6[0], fArr6[1]) >= 0.0f && Ig3.d(fArr6[2], fArr6[3], fArr5[2] - fArr5[0], fArr5[3] - fArr5[1]) >= 0.0f && Ig3.d(fArr5[2] - fArr5[4], fArr5[3] - fArr5[5], fArr6[2], fArr6[3]) >= 0.0f && Ig3.d(fArr6[4], fArr6[5], fArr5[4] - fArr5[2], fArr5[5] - fArr5[3]) >= 0.0f) {
                i2 = 0;
                if (Ig3.d(fArr5[4] - fArr5[0], fArr5[5] - fArr5[1], fArr6[4], fArr6[5]) < 0.0f) {
                }
            } else {
                i2 = 0;
            }
            int i5 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        } else {
            i2 = 0;
            int i6 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        }
        if (i != 0) {
            float[] fArr7 = GM.a;
            if (fArr3 != fArr7) {
                int i7 = i2;
                while (true) {
                    if (i7 < 6) {
                        if (Float.compare(fArr3[i7], fArr7[i7]) == 0 || Math.abs(fArr3[i7] - fArr7[i7]) <= 0.001f) {
                            i7++;
                        }
                    } else {
                        if (Rh3.d(c7926tU2, AbstractC4321g13.d)) {
                            break;
                        }
                        float[] fArr8 = GM.a;
                        c4448gV1 = GM.c;
                        d = 0.0d;
                        while (true) {
                            if (d <= 1.0d) {
                                z = 1;
                                break;
                            } else if (Math.abs(interfaceC9407z10.d(d) - c4448gV1.k.d(d)) <= 0.001d) {
                            }
                            d += 0.00392156862745098d;
                        }
                    }
                    z = i2;
                    break;
                }
            }
            if (Rh3.d(c7926tU2, AbstractC4321g13.d) || f != 0.0f || f2 != 1.0f) {
                z = i2;
                break;
            }
            float[] fArr9 = GM.a;
            c4448gV1 = GM.c;
            d = 0.0d;
            while (true) {
                if (d <= 1.0d) {
                    z = 1;
                    break;
                } else {
                    if (Math.abs(interfaceC9407z10.d(d) - c4448gV1.k.d(d)) <= 0.001d || Math.abs(interfaceC9407z11.d(d) - c4448gV1.n.d(d)) > 0.001d) {
                        z = i2;
                        break;
                    }
                    d += 0.00392156862745098d;
                }
            }
        } else {
            z = 1;
        }
        this.q = z;
    }

    @Override // defpackage.CM
    public final float a(int i) {
        return this.f;
    }

    @Override // defpackage.CM
    public final float b(int i) {
        return this.e;
    }

    @Override // defpackage.CM
    public final boolean c() {
        return this.q;
    }

    @Override // defpackage.CM
    public final long d(float f, float f2, float f3) {
        double d = f;
        C3377cV1 c3377cV1 = this.p;
        float fD = (float) c3377cV1.d(d);
        float fD2 = (float) c3377cV1.d(f2);
        float fD3 = (float) c3377cV1.d(f3);
        float[] fArr = this.i;
        float f4 = (fArr[6] * fD3) + (fArr[3] * fD2) + (fArr[0] * fD);
        return (((long) Float.floatToRawIntBits((fArr[7] * fD3) + (fArr[4] * fD2) + (fArr[1] * fD))) & 4294967295L) | (Float.floatToRawIntBits(f4) << 32);
    }

    @Override // defpackage.CM
    public final float e(float f, float f2, float f3) {
        double d = f;
        C3377cV1 c3377cV1 = this.p;
        float fD = (float) c3377cV1.d(d);
        float fD2 = (float) c3377cV1.d(f2);
        float fD3 = (float) c3377cV1.d(f3);
        float[] fArr = this.i;
        return (fArr[8] * fD3) + (fArr[5] * fD2) + (fArr[2] * fD);
    }

    @Override // defpackage.CM
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4448gV1.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        C4448gV1 c4448gV1 = (C4448gV1) obj;
        if (Float.compare(c4448gV1.e, this.e) != 0 || Float.compare(c4448gV1.f, this.f) != 0 || !AbstractC2894ag3.b(this.d, c4448gV1.d) || !Arrays.equals(this.h, c4448gV1.h)) {
            return false;
        }
        AE2 ae2 = c4448gV1.g;
        AE2 ae3 = this.g;
        if (ae3 != null) {
            return AbstractC2894ag3.b(ae3, ae2);
        }
        if (ae2 == null) {
            return true;
        }
        if (AbstractC2894ag3.b(this.k, c4448gV1.k)) {
            return AbstractC2894ag3.b(this.n, c4448gV1.n);
        }
        return false;
    }

    @Override // defpackage.CM
    public final long f(float f, float f2, float f3, float f4, CM cm) {
        float[] fArr = this.j;
        float f5 = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        float f7 = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        C3377cV1 c3377cV1 = this.m;
        return Qh3.a((float) c3377cV1.d(f5), (float) c3377cV1.d(f6), (float) c3377cV1.d(f7), f4, cm);
    }

    @Override // defpackage.CM
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.h) + ((this.d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f = this.e;
        int iFloatToIntBits = (iHashCode + (f == 0.0f ? 0 : Float.floatToIntBits(f))) * 31;
        float f2 = this.f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f2 == 0.0f ? 0 : Float.floatToIntBits(f2))) * 31;
        AE2 ae2 = this.g;
        int iHashCode2 = iFloatToIntBits2 + (ae2 != null ? ae2.hashCode() : 0);
        if (ae2 == null) {
            return this.n.hashCode() + ((this.k.hashCode() + (iHashCode2 * 31)) * 31);
        }
        return iHashCode2;
    }

    public C4448gV1(String str, float[] fArr, C7926tU2 c7926tU2, final AE2 ae2, int i) {
        InterfaceC9407z10 interfaceC9407z10;
        InterfaceC9407z10 interfaceC9407z11;
        double d = ae2.f;
        double d2 = ae2.g;
        if (d == 0.0d && d2 == 0.0d) {
            final int i2 = 0;
            interfaceC9407z10 = new InterfaceC9407z10() { // from class: eV1
                @Override // defpackage.InterfaceC9407z10
                public final double d(double d3) {
                    switch (i2) {
                        case 0:
                            AE2 ae3 = ae2;
                            double d4 = ae3.b;
                            double d5 = ae3.e;
                            double d6 = ae3.d;
                            return d3 >= d5 * d6 ? (Math.pow(d3, 1.0d / ae3.a) - ae3.c) / d4 : d3 / d6;
                        case 1:
                            AE2 ae4 = ae2;
                            double d7 = ae4.b;
                            double d8 = ae4.e;
                            double d9 = ae4.d;
                            return d3 >= d8 * d9 ? (Math.pow(d3 - ae4.f, 1.0d / ae4.a) - ae4.c) / d7 : (d3 - ae4.g) / d9;
                        case 2:
                            AE2 ae5 = ae2;
                            return d3 >= ae5.e ? Math.pow((ae5.b * d3) + ae5.c, ae5.a) : d3 * ae5.d;
                        default:
                            AE2 ae6 = ae2;
                            double d10 = ae6.b;
                            if (d3 >= ae6.e) {
                                return Math.pow((d10 * d3) + ae6.c, ae6.a) + ae6.f;
                            }
                            return ae6.g + (ae6.d * d3);
                    }
                }
            };
        } else {
            final int i3 = 1;
            interfaceC9407z10 = new InterfaceC9407z10() { // from class: eV1
                @Override // defpackage.InterfaceC9407z10
                public final double d(double d3) {
                    switch (i3) {
                        case 0:
                            AE2 ae3 = ae2;
                            double d4 = ae3.b;
                            double d5 = ae3.e;
                            double d6 = ae3.d;
                            return d3 >= d5 * d6 ? (Math.pow(d3, 1.0d / ae3.a) - ae3.c) / d4 : d3 / d6;
                        case 1:
                            AE2 ae4 = ae2;
                            double d7 = ae4.b;
                            double d8 = ae4.e;
                            double d9 = ae4.d;
                            return d3 >= d8 * d9 ? (Math.pow(d3 - ae4.f, 1.0d / ae4.a) - ae4.c) / d7 : (d3 - ae4.g) / d9;
                        case 2:
                            AE2 ae5 = ae2;
                            return d3 >= ae5.e ? Math.pow((ae5.b * d3) + ae5.c, ae5.a) : d3 * ae5.d;
                        default:
                            AE2 ae6 = ae2;
                            double d10 = ae6.b;
                            if (d3 >= ae6.e) {
                                return Math.pow((d10 * d3) + ae6.c, ae6.a) + ae6.f;
                            }
                            return ae6.g + (ae6.d * d3);
                    }
                }
            };
        }
        InterfaceC9407z10 interfaceC9407z12 = interfaceC9407z10;
        if (d == 0.0d && d2 == 0.0d) {
            final int i4 = 2;
            interfaceC9407z11 = new InterfaceC9407z10() { // from class: eV1
                @Override // defpackage.InterfaceC9407z10
                public final double d(double d3) {
                    switch (i4) {
                        case 0:
                            AE2 ae3 = ae2;
                            double d4 = ae3.b;
                            double d5 = ae3.e;
                            double d6 = ae3.d;
                            return d3 >= d5 * d6 ? (Math.pow(d3, 1.0d / ae3.a) - ae3.c) / d4 : d3 / d6;
                        case 1:
                            AE2 ae4 = ae2;
                            double d7 = ae4.b;
                            double d8 = ae4.e;
                            double d9 = ae4.d;
                            return d3 >= d8 * d9 ? (Math.pow(d3 - ae4.f, 1.0d / ae4.a) - ae4.c) / d7 : (d3 - ae4.g) / d9;
                        case 2:
                            AE2 ae5 = ae2;
                            return d3 >= ae5.e ? Math.pow((ae5.b * d3) + ae5.c, ae5.a) : d3 * ae5.d;
                        default:
                            AE2 ae6 = ae2;
                            double d10 = ae6.b;
                            if (d3 >= ae6.e) {
                                return Math.pow((d10 * d3) + ae6.c, ae6.a) + ae6.f;
                            }
                            return ae6.g + (ae6.d * d3);
                    }
                }
            };
        } else {
            final int i5 = 3;
            interfaceC9407z11 = new InterfaceC9407z10() { // from class: eV1
                @Override // defpackage.InterfaceC9407z10
                public final double d(double d3) {
                    switch (i5) {
                        case 0:
                            AE2 ae3 = ae2;
                            double d4 = ae3.b;
                            double d5 = ae3.e;
                            double d6 = ae3.d;
                            return d3 >= d5 * d6 ? (Math.pow(d3, 1.0d / ae3.a) - ae3.c) / d4 : d3 / d6;
                        case 1:
                            AE2 ae4 = ae2;
                            double d7 = ae4.b;
                            double d8 = ae4.e;
                            double d9 = ae4.d;
                            return d3 >= d8 * d9 ? (Math.pow(d3 - ae4.f, 1.0d / ae4.a) - ae4.c) / d7 : (d3 - ae4.g) / d9;
                        case 2:
                            AE2 ae5 = ae2;
                            return d3 >= ae5.e ? Math.pow((ae5.b * d3) + ae5.c, ae5.a) : d3 * ae5.d;
                        default:
                            AE2 ae6 = ae2;
                            double d10 = ae6.b;
                            if (d3 >= ae6.e) {
                                return Math.pow((d10 * d3) + ae6.c, ae6.a) + ae6.f;
                            }
                            return ae6.g + (ae6.d * d3);
                    }
                }
            };
        }
        this(str, fArr, c7926tU2, null, interfaceC9407z12, interfaceC9407z11, 0.0f, 1.0f, ae2, i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C4448gV1(String str, float[] fArr, C7926tU2 c7926tU2, final double d, float f, float f2, int i) {
        InterfaceC9407z10 interfaceC9407z10;
        InterfaceC9407z10 interfaceC9407z11 = r;
        if (d == 1.0d) {
            interfaceC9407z10 = interfaceC9407z11;
        } else {
            final int i2 = 0;
            interfaceC9407z10 = new InterfaceC9407z10() { // from class: dV1
                @Override // defpackage.InterfaceC9407z10
                public final double d(double d2) {
                    switch (i2) {
                        case 0:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
        }
        if (d != 1.0d) {
            final int i3 = 1;
            interfaceC9407z11 = new InterfaceC9407z10() { // from class: dV1
                @Override // defpackage.InterfaceC9407z10
                public final double d(double d2) {
                    switch (i3) {
                        case 0:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
        }
        this(str, fArr, c7926tU2, null, interfaceC9407z10, interfaceC9407z11, f, f2, new AE2(d, 1.0d, 0.0d, 0.0d, 0.0d), i);
    }
}
