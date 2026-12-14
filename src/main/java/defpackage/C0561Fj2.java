package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: renamed from: Fj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0561Fj2 {
    public static final C0457Ej2 g = new C0457Ej2();
    public static final C1185Lj2 h;
    public static final C1185Lj2 i;
    public static final List j;
    public static final ArrayList k;
    public static final C3208br2 l;
    public static final C3208br2 m;
    public static final HashMap n;
    public static final HashSet o;
    public final Interpreter a;
    public final C0665Gj2 b;
    public final int c;
    public final String d;
    public final Object e = new Object();
    public boolean f;

    static {
        C1185Lj2 c1185Lj2 = new C1185Lj2("guardian/ecapa6s.tflite", "guardian/cohort.bin", 4.1612f, 3.6431f);
        h = c1185Lj2;
        C1185Lj2 c1185Lj3 = new C1185Lj2("guardian/rdn2b6s.tflite", "guardian/cohort_rdn2b6s.bin", 3.6055f, 2.785f);
        i = c1185Lj3;
        C1185Lj2 c1185Lj4 = new C1185Lj2("guardian/mvid1.tflite", "guardian/cohort_mvid1.bin", 1.26081f, 0.9495209f, 2, 298);
        List listI = AbstractC6820pM.i(c1185Lj3, c1185Lj2);
        j = listI;
        k = AbstractC6552oM.d0(c1185Lj4, listI);
        l = new C3208br2(K52.k0);
        m = new C3208br2(K52.l0);
        n = new HashMap();
        o = new HashSet();
    }

    public C0561Fj2(Interpreter interpreter, C0665Gj2 c0665Gj2, int i2, String str) {
        this.a = interpreter;
        this.b = c0665Gj2;
        this.c = i2;
        this.d = str;
    }

    public final float[] a(float[] fArr) {
        float[] fArrD;
        if (fArr.length < 8000) {
            return null;
        }
        try {
            synchronized (this.e) {
                try {
                    if (this.f) {
                        fArrD = null;
                    } else {
                        int iC = AbstractC0094Ax.C(this.b.a);
                        if (iC == 0) {
                            fArrD = d(fArr);
                        } else if (iC == 1) {
                            fArrD = b(fArr);
                        } else {
                            if (iC != 2) {
                                throw new C6288nN();
                            }
                            fArrD = c(fArr);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return fArrD;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final float[] b(float[] fArr) {
        int i2;
        float[][] fArr2;
        int length = fArr.length;
        float[] fArr3 = new float[512 + length];
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i2 = 1;
            if (i4 >= 256) {
                break;
            }
            fArr3[i4] = fArr[AbstractC9316yf3.i(256 - i4, 0, fArr.length - 1)];
            i4++;
        }
        System.arraycopy(fArr, 0, fArr3, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, fArr.length);
        for (int i5 = 0; i5 < 256; i5++) {
            fArr3[fArr.length + MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE + i5] = fArr[AbstractC9316yf3.i((fArr.length - 2) - i5, 0, fArr.length - 1)];
        }
        int i6 = (length / 160) + 1;
        int i7 = 80;
        if (i6 <= 0) {
            fArr2 = new float[][]{new float[80]};
        } else {
            float[][] fArr4 = new float[i6][];
            for (int i8 = 0; i8 < i6; i8++) {
                fArr4[i8] = new float[80];
            }
            double[] dArr = new double[512];
            double[] dArr2 = new double[512];
            double[] dArr3 = new double[257];
            int i9 = 0;
            while (i9 < i6) {
                int i10 = i9 * 160;
                int i11 = i3;
                while (i11 < 512) {
                    dArr[i11] = i11 < 400 ? ((double) fArr3[i10 + i11]) * ((double[]) l.getValue())[i11] : 0.0d;
                    dArr2[i11] = 0.0d;
                    i11++;
                    i6 = i6;
                }
                int i12 = i6;
                int i13 = 0;
                for (int i14 = i2; i14 < 512; i14++) {
                    int i15 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                    while ((i13 & i15) != 0) {
                        i13 ^= i15;
                        i15 >>= 1;
                    }
                    i13 |= i15;
                    if (i14 < i13) {
                        double d = dArr[i14];
                        dArr[i14] = dArr[i13];
                        dArr[i13] = d;
                        double d2 = dArr2[i14];
                        dArr2[i14] = dArr2[i13];
                        dArr2[i13] = d2;
                    }
                }
                for (int i16 = 2; i16 <= 512; i16 <<= 1) {
                    double d3 = (-6.283185307179586d) / ((double) i16);
                    double dCos = Math.cos(d3);
                    double dSin = Math.sin(d3);
                    for (int i17 = 0; i17 < 512; i17 += i16) {
                        int i18 = i16 / 2;
                        double d4 = 1.0d;
                        double d5 = 0.0d;
                        int i19 = 0;
                        while (i19 < i18) {
                            int i20 = i17 + i19;
                            double d6 = dArr[i20];
                            double d7 = dArr2[i20];
                            int i21 = i20 + i18;
                            double d8 = dArr[i21];
                            double d9 = dArr2[i21];
                            double d10 = (d8 * d4) - (d9 * d5);
                            double d11 = (d9 * d4) + (d8 * d5);
                            dArr[i20] = d6 + d10;
                            dArr2[i20] = d7 + d11;
                            dArr[i21] = d6 - d10;
                            dArr2[i21] = d7 - d11;
                            double d12 = (d4 * dCos) - (d5 * dSin);
                            d5 = (d5 * dCos) + (d4 * dSin);
                            i19++;
                            d4 = d12;
                        }
                    }
                }
                for (int i22 = 0; i22 < 257; i22++) {
                    double d13 = dArr[i22];
                    double d14 = dArr2[i22];
                    dArr3[i22] = (d14 * d14) + (d13 * d13);
                }
                int i23 = 0;
                for (int i24 = 80; i23 < i24; i24 = 80) {
                    double[] dArr4 = ((double[][]) m.getValue())[i23];
                    int length2 = dArr4.length;
                    double d15 = 0.0d;
                    for (int i25 = 0; i25 < length2; i25++) {
                        d15 = (dArr4[i25] * dArr3[i25]) + d15;
                    }
                    float[] fArr5 = fArr4[i9];
                    if (d15 < 1.0E-10d) {
                        d15 = 1.0E-10d;
                    }
                    fArr5[i23] = (float) Math.log(d15);
                    i23++;
                }
                i9++;
                i6 = i12;
                i7 = 80;
                i3 = 0;
                i2 = 1;
            }
            int i26 = i6;
            int i27 = 0;
            while (i27 < i7) {
                double d16 = 0.0d;
                int i28 = i26;
                for (int i29 = 0; i29 < i28; i29++) {
                    d16 += (double) fArr4[i29][i27];
                }
                float f = (float) (d16 / ((double) i28));
                for (int i30 = 0; i30 < i28; i30++) {
                    float[] fArr6 = fArr4[i30];
                    fArr6[i27] = fArr6[i27] - f;
                }
                i27++;
                i26 = i28;
                i7 = 80;
            }
            fArr2 = fArr4;
        }
        int[] iArr = {1, fArr2.length, 80};
        Interpreter interpreter = this.a;
        interpreter.resizeInput(0, iArr);
        interpreter.allocateTensors();
        float[][][] fArr7 = {fArr2};
        float[][] fArr8 = {new float[this.c]};
        interpreter.run(fArr7, fArr8);
        float[] fArr9 = fArr8[0];
        C0457Ej2.a(fArr9);
        return fArr9;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final float[] c(float[] fArr) {
        float[][] fArr2;
        int i2;
        C0665Gj2 c0665Gj2;
        char c;
        float[] fArr3 = fArr;
        int i3 = 80;
        int i4 = 1;
        C0665Gj2 c0665Gj3 = this.b;
        int i5 = c0665Gj3.b;
        int i6 = 0;
        if (i5 > 0 && fArr3.length != i5) {
            float[] fArr4 = new float[i5];
            if (fArr3.length > i5) {
                System.arraycopy(fArr3, (fArr3.length - i5) / 2, fArr4, 0, i5);
            } else if (!(fArr3.length == 0)) {
                int i7 = 0;
                while (i7 < i5) {
                    int iMin = Math.min(fArr3.length, i5 - i7);
                    System.arraycopy(fArr3, 0, fArr4, i7, iMin);
                    i7 += iMin;
                }
            }
            fArr3 = fArr4;
        }
        C3208br2 c3208br2 = C3312cF0.a;
        int length = fArr3.length;
        int i8 = 400;
        int i9 = length < 400 ? 0 : ((length - 400) / 160) + 1;
        if (i9 == 0) {
            fArr2 = new float[0][];
            i2 = 1;
            c0665Gj2 = c0665Gj3;
        } else {
            double[] dArr = new double[i9 * 80];
            double[] dArr2 = new double[512];
            double[] dArr3 = new double[512];
            double[] dArr4 = new double[257];
            double[] dArr5 = (double[]) C3312cF0.a.getValue();
            C3045bF0[] c3045bF0Arr = (C3045bF0[]) C3312cF0.b.getValue();
            while (i6 < i9) {
                int i10 = i6 * 160;
                double d = 0.0d;
                int i11 = 0;
                while (i11 < i8) {
                    d += (double) fArr3[i10 + i11];
                    i11 += i4;
                    dArr2 = dArr2;
                }
                double[] dArr6 = dArr2;
                double d2 = d / ((double) i8);
                double d3 = ((double) fArr3[i10]) - d2;
                int i12 = 0;
                while (i12 < i8) {
                    double d4 = ((double) fArr3[i10 + i12]) - d2;
                    dArr6[i12] = (d4 - (d3 * 0.97d)) * dArr5[i12];
                    dArr3[i12] = 0.0d;
                    i12 += i4;
                    d3 = d4;
                    dArr = dArr;
                    i8 = 400;
                }
                double[] dArr7 = dArr;
                for (int i13 = 400; i13 < 512; i13 += i4) {
                    dArr6[i13] = 0.0d;
                    dArr3[i13] = 0.0d;
                }
                int[] iArr = (int[]) C3312cF0.c.getValue();
                int i14 = 0;
                for (int i15 = 512; i14 < i15; i15 = 512) {
                    int i16 = iArr[i14];
                    if (i14 < i16) {
                        double d5 = dArr6[i14];
                        dArr6[i14] = dArr6[i16];
                        dArr6[i16] = d5;
                        double d6 = dArr3[i14];
                        dArr3[i14] = dArr3[i16];
                        dArr3[i16] = d6;
                    }
                    i14 += i4;
                }
                double[] dArr8 = (double[]) C3312cF0.d.getValue();
                double[] dArr9 = (double[]) C3312cF0.e.getValue();
                int i17 = 512;
                int i18 = 2;
                while (i18 <= i17) {
                    int i19 = i18 / 2;
                    int i20 = i17 / i18;
                    int i21 = 0;
                    while (i21 < i17) {
                        for (int i22 = 0; i22 < i19; i22 += i4) {
                            int i23 = i22 * i20;
                            double d7 = dArr8[i23];
                            double d8 = dArr9[i23];
                            int i24 = i21 + i22;
                            int i25 = i24 + i19;
                            double d9 = dArr6[i25];
                            double d10 = dArr3[i25];
                            double d11 = (d9 * d7) - (d10 * d8);
                            double d12 = (d10 * d7) + (d9 * d8);
                            dArr6[i25] = dArr6[i24] - d11;
                            dArr3[i25] = dArr3[i24] - d12;
                            dArr6[i24] = dArr6[i24] + d11;
                            dArr3[i24] = dArr3[i24] + d12;
                        }
                        i21 += i18;
                        i17 = 512;
                    }
                    i18 <<= i4;
                    i17 = 512;
                }
                for (int i26 = 0; i26 < 257; i26 += i4) {
                    double d13 = dArr6[i26];
                    double d14 = dArr3[i26];
                    dArr4[i26] = (d14 * d14) + (d13 * d13);
                }
                int i27 = i6 * 80;
                int i28 = 0;
                for (int i29 = 80; i28 < i29; i29 = 80) {
                    C3045bF0 c3045bF0 = c3045bF0Arr[i28];
                    int i30 = c3045bF0.a;
                    C0665Gj2 c0665Gj4 = c0665Gj3;
                    double d15 = 0.0d;
                    for (double d16 : c3045bF0.b) {
                        d15 = (d16 * dArr4[i30]) + d15;
                        i30++;
                    }
                    dArr7[i27 + i28] = Math.log(Math.max(d15, 1.1920928955078125E-7d));
                    i28++;
                    i4 = 1;
                    c0665Gj3 = c0665Gj4;
                }
                i6++;
                dArr2 = dArr6;
                dArr = dArr7;
                i3 = 80;
                i8 = 400;
            }
            C0665Gj2 c0665Gj5 = c0665Gj3;
            double[] dArr10 = dArr;
            int i31 = 0;
            for (int i32 = i3; i31 < i32; i32 = 80) {
                double d17 = 0.0d;
                for (int i33 = 0; i33 < i9; i33++) {
                    d17 += dArr10[(i33 * 80) + i31];
                }
                double d18 = d17 / ((double) i9);
                for (int i34 = 0; i34 < i9; i34++) {
                    int i35 = (i34 * 80) + i31;
                    dArr10[i35] = dArr10[i35] - d18;
                }
                i31++;
            }
            fArr2 = new float[i9][];
            for (int i36 = 0; i36 < i9; i36++) {
                float[] fArr5 = new float[80];
                int i37 = 0;
                for (int i38 = 80; i37 < i38; i38 = 80) {
                    fArr5[i37] = (float) dArr10[(i36 * 80) + i37];
                    i37++;
                }
                fArr2[i36] = fArr5;
            }
            i2 = 1;
            c0665Gj2 = c0665Gj5;
        }
        int i39 = c0665Gj2.b;
        Interpreter interpreter = this.a;
        if (i39 <= 0) {
            int[] iArr2 = {i2, fArr2.length, 80};
            c = 0;
            interpreter.resizeInput(0, iArr2);
            interpreter.allocateTensors();
        } else {
            c = 0;
        }
        float[][] fArr6 = {new float[this.c]};
        interpreter.run(new float[][][]{fArr2}, fArr6);
        float[] fArr7 = fArr6[c];
        C0457Ej2.a(fArr7);
        return fArr7;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final float[] d(float[] fArr) {
        int i2 = this.b.b;
        Interpreter interpreter = this.a;
        if (i2 <= 0) {
            interpreter.resizeInput(0, new int[]{1, fArr.length});
            interpreter.allocateTensors();
        } else if (fArr.length != i2) {
            float[] fArr2 = new float[i2];
            if (fArr.length > i2) {
                System.arraycopy(fArr, (fArr.length - i2) / 2, fArr2, 0, i2);
            } else {
                if (true ^ (fArr.length == 0)) {
                    int i3 = 0;
                    while (i3 < i2) {
                        int iMin = Math.min(fArr.length, i2 - i3);
                        System.arraycopy(fArr, 0, fArr2, i3, iMin);
                        i3 += iMin;
                    }
                }
            }
            fArr = fArr2;
        }
        float[][] fArr3 = {new float[this.c]};
        interpreter.run(new float[][]{fArr}, fArr3);
        float[] fArr4 = fArr3[0];
        C0457Ej2.a(fArr4);
        return fArr4;
    }

    public final float[] e(float[] fArr) {
        float fSqrt;
        float[] fArrA;
        int i2 = this.b.b;
        if (i2 <= 0) {
            i2 = 48000;
        }
        int i3 = i2 / 2;
        if (fArr.length <= i2 + i3) {
            return a(fArr);
        }
        int i4 = this.c;
        double[] dArr = new double[i4];
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int i7 = i5 + i2;
            if (i7 > fArr.length) {
                break;
            }
            AbstractC5813lb3.d(i7, fArr.length);
            float[] fArrCopyOfRange = Arrays.copyOfRange(fArr, i5, i7);
            if (fArrCopyOfRange.length == 0) {
                fSqrt = 0.0f;
            } else {
                double d = 0.0d;
                for (float f : fArrCopyOfRange) {
                    d += (double) (f * f);
                }
                fSqrt = (float) Math.sqrt(d / ((double) fArrCopyOfRange.length));
            }
            if (fSqrt >= 0.006f && (fArrA = a(fArrCopyOfRange)) != null) {
                for (int i8 = 0; i8 < i4; i8++) {
                    dArr[i8] = dArr[i8] + ((double) fArrA[i8]);
                }
                i6++;
            }
            i5 += i3;
        }
        if (i6 == 0) {
            return a(fArr);
        }
        float[] fArr2 = new float[i4];
        for (int i9 = 0; i9 < i4; i9++) {
            fArr2[i9] = (float) dArr[i9];
        }
        C0457Ej2.a(fArr2);
        return fArr2;
    }
}
