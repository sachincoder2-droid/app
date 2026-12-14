package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class CV implements InterfaceC5939m40 {
    public final float O;
    public final float P;
    public final float Q;
    public final float R;
    public final float S;
    public final float T;

    public CV(float f, float f2, float f3, float f4) {
        int iH;
        this.O = f;
        this.P = f2;
        this.Q = f3;
        this.R = f4;
        if (Float.isNaN(f) || Float.isNaN(f2) || Float.isNaN(f3) || Float.isNaN(f4)) {
            throw new IllegalArgumentException("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f + ", " + f2 + ", " + f3 + ", " + f4 + '.');
        }
        float[] fArr = new float[5];
        float f5 = (f2 - 0.0f) * 3.0f;
        float f6 = (f4 - f2) * 3.0f;
        float f7 = (1.0f - f4) * 3.0f;
        double d = f5;
        double d2 = f6;
        double d3 = f7;
        double d4 = d2 * 2.0d;
        double d5 = (d - d4) + d3;
        if (d5 == 0.0d) {
            iH = d2 == d3 ? 0 : Ve3.h((float) ((d4 - d3) / (d4 - (d3 * 2.0d))), fArr, 0);
        } else {
            double d6 = -Math.sqrt((d2 * d2) - (d3 * d));
            double d7 = (-d) + d2;
            int iH2 = Ve3.h((float) ((-(d6 + d7)) / d5), fArr, 0);
            iH = Ve3.h((float) ((d6 - d7) / d5), fArr, iH2) + iH2;
            if (iH > 1) {
                float f8 = fArr[0];
                float f9 = fArr[1];
                if (f8 > f9) {
                    fArr[0] = f9;
                    fArr[1] = f8;
                } else if (f8 == f9) {
                    iH--;
                }
            }
        }
        float f10 = (f6 - f5) * 2.0f;
        int iH3 = Ve3.h((-f10) / (((f7 - f6) * 2.0f) - f10), fArr, iH) + iH;
        float fMin = Math.min(0.0f, 1.0f);
        float fMax = Math.max(0.0f, 1.0f);
        for (int i = 0; i < iH3; i++) {
            float f11 = fArr[i];
            float f12 = (((((((((f2 - f4) * 3.0f) + 1.0f) - 0.0f) * f11) + (((f4 - (f2 * 2.0f)) + 0.0f) * 3.0f)) * f11) + f5) * f11) + 0.0f;
            fMin = Math.min(fMin, f12);
            fMax = Math.max(fMax, f12);
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMin)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L);
        this.S = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
        this.T = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:124:0x0215 A[PHI: r3
  0x0215: PHI (r3v5 float) = (r3v4 float), (r3v3 float) binds: [B:128:0x0220, B:123:0x0213] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0073  */
    /* JADX WARN: Code duplicated, block: B:18:0x0075  */
    /* JADX WARN: Code duplicated, block: B:23:0x0082  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x013f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0171  */
    @Override // defpackage.InterfaceC5939m40
    public final float b(float f) {
        float fG;
        float fCos;
        if (f <= 0.0f || f >= 1.0f) {
            return f;
        }
        float f2 = 0.0f - f;
        float f3 = this.O;
        float f4 = f3 - f;
        float f5 = this.Q;
        float f6 = f5 - f;
        double d = f2;
        double d2 = ((d - (((double) f4) * 2.0d)) + ((double) f6)) * 3.0d;
        double d3 = ((double) (f4 - f2)) * 3.0d;
        double d4 = (((double) (f4 - f6)) * 3.0d) + ((double) (-f2)) + ((double) (1.0f - f));
        float f7 = Float.NaN;
        if (Math.abs(d4 - 0.0d) >= 1.0E-7d) {
            double d5 = d2 / d4;
            double d6 = d3 / d4;
            double d7 = ((d6 * 3.0d) - (d5 * d5)) / 9.0d;
            double d8 = (((d / d4) * 27.0d) + ((((2.0d * d5) * d5) * d5) - ((9.0d * d5) * d6))) / 54.0d;
            double d9 = d7 * d7 * d7;
            double d10 = (d8 * d8) + d9;
            double d11 = d5 / 3.0d;
            if (d10 < 0.0d) {
                double dSqrt = Math.sqrt(-d9);
                double d12 = (-d8) / dSqrt;
                if (d12 < -1.0d) {
                    d12 = -1.0d;
                }
                if (d12 > 1.0d) {
                    d12 = 1.0d;
                }
                double dAcos = Math.acos(d12);
                double dG = ZF2.g((float) dSqrt) * 2.0f;
                fCos = (float) ((Math.cos(dAcos / 3.0d) * dG) - d11);
                if (fCos < 0.0f) {
                    if (fCos >= -8.34465E-7f) {
                        fCos = 0.0f;
                    } else {
                        fCos = Float.NaN;
                    }
                } else if (fCos > 1.0f) {
                    if (fCos <= 1.0000008f) {
                        fCos = 1.0f;
                    } else {
                        fCos = Float.NaN;
                    }
                }
                if (Float.isNaN(fCos)) {
                    fCos = (float) ((Math.cos((6.283185307179586d + dAcos) / 3.0d) * dG) - d11);
                    if (fCos < 0.0f) {
                        if (fCos >= -8.34465E-7f) {
                            fCos = 0.0f;
                        } else {
                            fCos = Float.NaN;
                        }
                    } else if (fCos > 1.0f) {
                        if (fCos <= 1.0000008f) {
                            fCos = 1.0f;
                        } else {
                            fCos = Float.NaN;
                        }
                    }
                    if (Float.isNaN(fCos)) {
                        fG = (float) ((Math.cos((dAcos + 12.566370614359172d) / 3.0d) * dG) - d11);
                        if (fG < 0.0f) {
                            if (fG >= -8.34465E-7f) {
                                fG = 0.0f;
                            }
                            f7 = fG;
                        } else {
                            if (fG > 1.0f) {
                                if (fG <= 1.0000008f) {
                                    fG = 1.0f;
                                }
                            }
                            f7 = fG;
                        }
                        fG = Float.NaN;
                        f7 = fG;
                    }
                }
                f7 = fCos;
            } else if (d10 == 0.0d) {
                float f8 = -ZF2.g((float) d8);
                float f9 = (float) d11;
                float f10 = (f8 * 2.0f) - f9;
                if (f10 < 0.0f) {
                    if (f10 >= -8.34465E-7f) {
                        f10 = 0.0f;
                    } else {
                        f10 = Float.NaN;
                    }
                } else if (f10 > 1.0f) {
                    if (f10 <= 1.0000008f) {
                        f10 = 1.0f;
                    } else {
                        f10 = Float.NaN;
                    }
                }
                if (Float.isNaN(f10)) {
                    fG = (-f8) - f9;
                    if (fG < 0.0f) {
                        if (fG >= -8.34465E-7f) {
                            fG = 0.0f;
                        }
                        f7 = fG;
                    } else {
                        if (fG > 1.0f) {
                            if (fG <= 1.0000008f) {
                                fG = 1.0f;
                            }
                        }
                        f7 = fG;
                    }
                    fG = Float.NaN;
                    f7 = fG;
                } else {
                    f7 = f10;
                }
            } else {
                double dSqrt2 = Math.sqrt(d10);
                fG = (float) (((double) (ZF2.g((float) ((-d8) + dSqrt2)) - ZF2.g((float) (d8 + dSqrt2)))) - d11);
                float f11 = 0.0f;
                if (fG >= 0.0f) {
                    f11 = 1.0f;
                    if (fG > 1.0f) {
                        if (fG <= 1.0000008f) {
                            fG = f11;
                        } else {
                            fG = Float.NaN;
                        }
                    }
                } else if (fG >= -8.34465E-7f) {
                    fG = f11;
                } else {
                    fG = Float.NaN;
                }
                f7 = fG;
            }
        } else if (Math.abs(d2 - 0.0d) >= 1.0E-7d) {
            double dSqrt3 = Math.sqrt((d3 * d3) - ((4.0d * d2) * d));
            double d13 = d2 * 2.0d;
            fCos = (float) ((dSqrt3 - d3) / d13);
            if (fCos < 0.0f) {
                if (fCos >= -8.34465E-7f) {
                    fCos = 0.0f;
                } else {
                    fCos = Float.NaN;
                }
            } else if (fCos > 1.0f) {
                if (fCos <= 1.0000008f) {
                    fCos = 1.0f;
                } else {
                    fCos = Float.NaN;
                }
            }
            if (Float.isNaN(fCos)) {
                fG = (float) (((-d3) - dSqrt3) / d13);
                if (fG < 0.0f) {
                    if (fG >= -8.34465E-7f) {
                        fG = 0.0f;
                    }
                    f7 = fG;
                } else {
                    if (fG > 1.0f) {
                        if (fG <= 1.0000008f) {
                            fG = 1.0f;
                        }
                    }
                    f7 = fG;
                }
                fG = Float.NaN;
                f7 = fG;
            } else {
                f7 = fCos;
            }
        } else if (Math.abs(d3 - 0.0d) >= 1.0E-7d) {
            fG = (float) ((-d) / d3);
            if (fG < 0.0f) {
                if (fG >= -8.34465E-7f) {
                    fG = 0.0f;
                }
                f7 = fG;
            } else {
                if (fG > 1.0f) {
                    if (fG <= 1.0000008f) {
                        fG = 1.0f;
                    }
                }
                f7 = fG;
            }
            fG = Float.NaN;
            f7 = fG;
        }
        boolean zIsNaN = Float.isNaN(f7);
        float f12 = this.R;
        float f13 = this.P;
        if (!zIsNaN) {
            float f14 = ((((((f13 - f12) + 0.33333334f) * f7) + (f12 - (2.0f * f13))) * f7) + f13) * 3.0f * f7;
            float f15 = this.S;
            if (f14 < f15) {
                f14 = f15;
            }
            float f16 = this.T;
            return f14 > f16 ? f16 : f14;
        }
        throw new IllegalArgumentException("The cubic curve with parameters (" + f3 + ", " + f13 + ", " + f5 + ", " + f12 + ") has no solution at " + f);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CV) {
            CV cv = (CV) obj;
            if (this.O == cv.O && this.P == cv.P && this.Q == cv.Q && this.R == cv.R) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.R) + AbstractC1258Mc0.g(this.Q, AbstractC1258Mc0.g(this.P, Float.hashCode(this.O) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CubicBezierEasing(a=");
        sb.append(this.O);
        sb.append(", b=");
        sb.append(this.P);
        sb.append(", c=");
        sb.append(this.Q);
        sb.append(", d=");
        return AbstractC6494o8.m(sb, this.R, ')');
    }
}
