package defpackage;

/* JADX INFO: renamed from: se0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7700se0 implements InterfaceC7165qe0 {
    public final float a;
    public final C0045Ak2 b;

    public C7700se0(float f, float f2, float f3) {
        this.a = f3;
        C0045Ak2 c0045Ak2 = new C0045Ak2();
        c0045Ak2.a = 1.0f;
        double dSqrt = Math.sqrt(50.0d);
        c0045Ak2.b = dSqrt;
        c0045Ak2.g = 1.0f;
        if (f < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        c0045Ak2.g = f;
        c0045Ak2.c = false;
        if (((float) (dSqrt * dSqrt)) <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        c0045Ak2.b = Math.sqrt(f2);
        c0045Ak2.c = false;
        this.b = c0045Ak2;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0151  */
    @Override // defpackage.InterfaceC7165qe0
    public final long b(float f, float f2, float f3) {
        boolean z;
        boolean z2;
        double d;
        double dLog;
        long j;
        double d2;
        long j2;
        C0045Ak2 c0045Ak2 = this.b;
        double d3 = c0045Ak2.b;
        float f4 = (float) (d3 * d3);
        float f5 = c0045Ak2.g;
        float f6 = this.a;
        float f7 = (f - f2) / f6;
        float f8 = f3 / f6;
        if (f5 == 0.0f) {
            j2 = 9223372036854L;
        } else {
            double d4 = f4;
            double d5 = f5;
            double d6 = f8;
            double d7 = f7;
            double d8 = 1.0f;
            double dSqrt = d5 * 2.0d * Math.sqrt(d4);
            double d9 = (dSqrt * dSqrt) - (d4 * 4.0d);
            double d10 = -dSqrt;
            C6556oN c6556oN = d9 < 0.0d ? new C6556oN(0.0d, Math.sqrt(Math.abs(d9))) : new C6556oN(Math.sqrt(d9), 0.0d);
            c6556oN.a = (c6556oN.a + d10) * 0.5d;
            c6556oN.b *= 0.5d;
            C6556oN c6556oN2 = d9 < 0.0d ? new C6556oN(0.0d, Math.sqrt(Math.abs(d9))) : new C6556oN(Math.sqrt(d9), 0.0d);
            double d11 = -1;
            double d12 = c6556oN2.a * d11;
            double d13 = c6556oN2.b * d11;
            c6556oN2.a = (d12 + d10) * 0.5d;
            c6556oN2.b = d13 * 0.5d;
            if (d7 == 0.0d && d6 == 0.0d) {
                j = 0;
            } else {
                if (d7 < 0.0d) {
                    d6 = -d6;
                }
                double dAbs = Math.abs(d7);
                int i = 0;
                if (d5 > 1.0d) {
                    double d14 = c6556oN.a;
                    double d15 = c6556oN2.a;
                    double d16 = (d14 * dAbs) - d6;
                    double d17 = d14 - d15;
                    double d18 = d16 / d17;
                    double d19 = dAbs - d18;
                    dLog = Math.log(Math.abs(d8 / d19)) / d14;
                    double dLog2 = Math.log(Math.abs(d8 / d18)) / d15;
                    if (!((Double.isInfinite(dLog) || Double.isNaN(dLog)) ? false : true)) {
                        dLog = dLog2;
                    } else if (!(!((Double.isInfinite(dLog2) || Double.isNaN(dLog2)) ? false : true))) {
                        dLog = Math.max(dLog, dLog2);
                    }
                    double d20 = d19 * d14;
                    double dLog3 = Math.log(d20 / ((-d18) * d15)) / (d15 - d14);
                    if (Double.isNaN(dLog3) || dLog3 <= 0.0d) {
                        d2 = -d8;
                    } else if (dLog3 <= 0.0d) {
                        d2 = d8;
                        dLog = Math.log((-((d18 * d15) * d15)) / (d20 * d14)) / d17;
                    } else if ((-((Math.exp(dLog3 * d15) * d18) + (Math.exp(d14 * dLog3) * d19))) < d8) {
                        d2 = -d8;
                        dLog = (d18 <= 0.0d || d19 >= 0.0d) ? dLog : 0.0d;
                    } else {
                        d2 = d8;
                        dLog = Math.log((-((d18 * d15) * d15)) / (d20 * d14)) / d17;
                    }
                    double d21 = d18 * d15;
                    if (Math.abs((Math.exp(d15 * dLog) * d21) + (Math.exp(d14 * dLog) * d20)) >= 1.0E-4d) {
                        double dAbs2 = Double.MAX_VALUE;
                        for (double d22 = 0.001d; dAbs2 > d22 && i < 100; d22 = 0.001d) {
                            i++;
                            double d23 = d14 * dLog;
                            double d24 = d15 * dLog;
                            double dExp = dLog - ((((Math.exp(d24) * d18) + (Math.exp(d23) * d19)) + d2) / ((Math.exp(d24) * d21) + (Math.exp(d23) * d20)));
                            dAbs2 = Math.abs(dLog - dExp);
                            dLog = dExp;
                        }
                    }
                } else {
                    C6556oN c6556oN3 = c6556oN;
                    double d25 = d8;
                    if (d5 < 1.0d) {
                        double d26 = c6556oN3.a;
                        double d27 = (d6 - (d26 * dAbs)) / c6556oN3.b;
                        dLog = Math.log(d25 / Math.sqrt((d27 * d27) + (dAbs * dAbs))) / d26;
                    } else {
                        double d28 = c6556oN3.a;
                        double d29 = d28 * dAbs;
                        double d30 = d6 - d29;
                        double dLog4 = Math.log(Math.abs(d25 / dAbs)) / d28;
                        double dLog5 = Math.log(Math.abs(d25 / d30));
                        double dLog6 = dLog5;
                        for (int i2 = 0; i2 < 6; i2++) {
                            dLog6 = dLog5 - Math.log(Math.abs(dLog6 / d28));
                        }
                        double d31 = dLog6 / d28;
                        if (Double.isInfinite(dLog4) || Double.isNaN(dLog4)) {
                            z = false;
                            z2 = true;
                        } else {
                            z2 = true;
                            z = true;
                        }
                        if (!z) {
                            dLog4 = d31;
                        } else if (!(!((Double.isInfinite(d31) || Double.isNaN(d31)) ? false : z2))) {
                            dLog4 = Math.max(dLog4, d31);
                        }
                        double d32 = (-(d29 + d30)) / (d28 * d30);
                        double d33 = d28 * d32;
                        double d34 = dLog4;
                        double dExp2 = (Math.exp(d33) * d30 * d32) + (Math.exp(d33) * dAbs);
                        if (Double.isNaN(d32) || d32 <= 0.0d) {
                            d25 = -d25;
                            d = d34;
                        } else if (d32 <= 0.0d || (-dExp2) >= d25) {
                            d = (-(2.0d / d28)) - (dAbs / d30);
                        } else {
                            d = (d30 >= 0.0d || dAbs <= 0.0d) ? d34 : 0.0d;
                            d25 = -d25;
                        }
                        double dAbs3 = Double.MAX_VALUE;
                        for (double d35 = 0.001d; dAbs3 > d35 && i < 100; d35 = 0.001d) {
                            i++;
                            double d36 = d28 * d;
                            double dExp3 = d - (((Math.exp(d36) * ((d30 * d) + dAbs)) + d25) / (Math.exp(d36) * (((d36 + ((double) 1)) * d30) + d29)));
                            dAbs3 = Math.abs(d - dExp3);
                            d = dExp3;
                        }
                        dLog = d;
                    }
                }
                j = (long) (dLog * 1000.0d);
            }
            j2 = j;
        }
        return j2 * 1000000;
    }

    @Override // defpackage.InterfaceC7165qe0
    public final float c(float f, float f2, float f3, long j) {
        C0045Ak2 c0045Ak2 = this.b;
        c0045Ak2.a = f2;
        return Float.intBitsToFloat((int) (c0045Ak2.a(f, f3, j / 1000000) >> 32));
    }

    @Override // defpackage.InterfaceC7165qe0
    public final float d(float f, float f2, float f3, long j) {
        C0045Ak2 c0045Ak2 = this.b;
        c0045Ak2.a = f2;
        return Float.intBitsToFloat((int) (c0045Ak2.a(f, f3, j / 1000000) & 4294967295L));
    }

    @Override // defpackage.InterfaceC7165qe0
    public final float e(float f, float f2, float f3) {
        return 0.0f;
    }
}
