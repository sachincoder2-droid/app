package defpackage;

import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.Executor;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: renamed from: jK2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5207jK2 implements InterfaceC4405gK2 {
    public final /* synthetic */ int O;
    public int P;
    public final Object Q;
    public final Object R;
    public final Object S;
    public Object T;
    public Object U;
    public Object V;
    public Object W;
    public Object X;
    public Object Y;
    public Object Z;
    public Object a0;
    public Object b0;

    public C5207jK2(C7642sQ2 c7642sQ2) {
        this.O = 2;
        this.Q = c7642sQ2;
        this.U = new float[1760];
        this.R = new C8791wi();
        this.S = new C4874i50(0);
        this.T = new float[][]{new float[1760]};
        float[][] fArr = new float[8][];
        for (int i = 0; i < 8; i++) {
            fArr[i] = new float[32];
        }
        this.V = new float[][][][]{new float[][][]{fArr}};
        float[][][] fArr2 = new float[76][][];
        for (int i2 = 0; i2 < 76; i2++) {
            float[][] fArr3 = new float[32][];
            for (int i3 = 0; i3 < 32; i3++) {
                fArr3[i3] = new float[1];
            }
            fArr2[i2] = fArr3;
        }
        this.W = new float[][][][]{fArr2};
        this.X = new float[][][][]{new float[][][]{new float[][]{new float[96]}}};
        float[][] fArr4 = new float[25][];
        for (int i4 = 0; i4 < 25; i4++) {
            fArr4[i4] = new float[96];
        }
        this.Y = new float[][][]{fArr4};
        this.Z = new float[][]{new float[1]};
        this.a0 = new float[][]{new float[1]};
        this.b0 = new float[][]{new float[1]};
    }

    public void c() {
        int iC = AbstractC0094Ax.C(this.P);
        if (iC == 0 || iC == 1) {
            i();
            return;
        }
        if (iC == 2 || iC == 3) {
            this.P = 3;
        } else {
            if (iC == 4) {
                return;
            }
            throw new IllegalStateException("State " + AbstractC7055qD2.A(this.P) + " is not handled");
        }
    }

    public int d(int i) {
        int i2;
        C1391Nj1 c1391Nj1 = (C1391Nj1) this.Q;
        int i3 = c1391Nj1.b;
        if (i3 < 0) {
            throw new IllegalArgumentException("fromIndex(0) > toIndex(" + i3 + ')');
        }
        int i4 = i3 - 1;
        int i5 = 0;
        while (true) {
            if (i5 <= i4) {
                i2 = (i5 + i4) >>> 1;
                int iC = c1391Nj1.c(i2);
                if (iC >= i) {
                    if (iC <= i) {
                        break;
                    }
                    i4 = i2 - 1;
                } else {
                    i5 = i2 + 1;
                }
            } else {
                i2 = -(i5 + 1);
                break;
            }
        }
        return i2 < -1 ? -(i2 + 2) : i2;
    }

    public float e(int i, int i2, boolean z) {
        InterfaceC5939m40 interfaceC5939m40;
        float f;
        C1391Nj1 c1391Nj1 = (C1391Nj1) this.Q;
        if (i >= c1391Nj1.b - 1) {
            f = i2;
        } else {
            int iC = c1391Nj1.c(i);
            int iC2 = c1391Nj1.c(i + 1);
            if (i2 == iC) {
                f = iC;
            } else {
                int i3 = iC2 - iC;
                C4941iK2 c4941iK2 = (C4941iK2) ((C1495Oj1) this.R).f(iC);
                if (c4941iK2 == null || (interfaceC5939m40 = c4941iK2.b) == null) {
                    interfaceC5939m40 = (InterfaceC5939m40) this.S;
                }
                float f2 = i3;
                float fB = interfaceC5939m40.b((i2 - iC) / f2);
                if (z) {
                    return fB;
                }
                f = (f2 * fB) + iC;
            }
        }
        return f / 1000;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0153 A[PHI: r14
  0x0153: PHI (r14v1 int) = (r14v0 int), (r14v6 int), (r14v7 int) binds: [B:73:0x0144, B:78:0x014d, B:80:0x0150] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x015c  */
    public void f(AbstractC0430Ed abstractC0430Ed, AbstractC0430Ed abstractC0430Ed2, AbstractC0430Ed abstractC0430Ed3) {
        float[] fArr;
        float[] fArr2;
        boolean z = ((LS1) this.b0) != null;
        AbstractC0430Ed abstractC0430Ed4 = (AbstractC0430Ed) this.X;
        C1495Oj1 c1495Oj1 = (C1495Oj1) this.R;
        C1391Nj1 c1391Nj1 = (C1391Nj1) this.Q;
        if (abstractC0430Ed4 == null) {
            this.X = abstractC0430Ed.c();
            this.Y = abstractC0430Ed3.c();
            int i = c1391Nj1.b;
            float[] fArr3 = new float[i];
            for (int i2 = 0; i2 < i; i2++) {
                fArr3[i2] = c1391Nj1.c(i2) / 1000;
            }
            this.U = fArr3;
            int i3 = c1391Nj1.b;
            int[] iArr = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                C4941iK2 c4941iK2 = (C4941iK2) c1495Oj1.f(c1391Nj1.c(i4));
                int i5 = c4941iK2 != null ? c4941iK2.c : 0;
                if (i5 != 0) {
                    z = true;
                }
                iArr[i4] = i5;
            }
            this.T = iArr;
        }
        if (z) {
            if (((LS1) this.b0) != null) {
                AbstractC0430Ed abstractC0430Ed5 = (AbstractC0430Ed) this.Z;
                if (abstractC0430Ed5 == null) {
                    abstractC0430Ed5 = null;
                }
                if (AbstractC2894ag3.b(abstractC0430Ed5, abstractC0430Ed)) {
                    AbstractC0430Ed abstractC0430Ed6 = (AbstractC0430Ed) this.a0;
                    if (abstractC0430Ed6 == null) {
                        abstractC0430Ed6 = null;
                    }
                    if (AbstractC2894ag3.b(abstractC0430Ed6, abstractC0430Ed2)) {
                        return;
                    }
                }
            }
            this.Z = abstractC0430Ed;
            this.a0 = abstractC0430Ed2;
            int iB = abstractC0430Ed.b() + (abstractC0430Ed.b() % 2);
            this.V = new float[iB];
            this.W = new float[iB];
            int i6 = c1391Nj1.b;
            float[][] fArr4 = new float[i6][];
            for (int i7 = 0; i7 < i6; i7++) {
                int iC = c1391Nj1.c(i7);
                if (iC != 0) {
                    if (iC != this.P) {
                        fArr = new float[iB];
                        C4941iK2 c4941iK3 = (C4941iK2) c1495Oj1.f(iC);
                        for (int i8 = 0; i8 < iB; i8++) {
                            fArr[i8] = c4941iK3.a.a(i8);
                        }
                    } else if (c1495Oj1.b(iC)) {
                        fArr = new float[iB];
                        C4941iK2 c4941iK4 = (C4941iK2) c1495Oj1.f(iC);
                        for (int i9 = 0; i9 < iB; i9++) {
                            fArr[i9] = c4941iK4.a.a(i9);
                        }
                    } else {
                        fArr2 = new float[iB];
                        for (int i10 = 0; i10 < iB; i10++) {
                            fArr2[i10] = abstractC0430Ed2.a(i10);
                        }
                    }
                    fArr2 = fArr;
                } else if (c1495Oj1.b(iC)) {
                    fArr = new float[iB];
                    C4941iK2 c4941iK5 = (C4941iK2) c1495Oj1.f(iC);
                    for (int i11 = 0; i11 < iB; i11++) {
                        fArr[i11] = c4941iK5.a.a(i11);
                    }
                    fArr2 = fArr;
                } else {
                    fArr2 = new float[iB];
                    for (int i12 = 0; i12 < iB; i12++) {
                        fArr2[i12] = abstractC0430Ed.a(i12);
                    }
                }
                fArr4[i7] = fArr2;
            }
            int[] iArr2 = (int[]) this.T;
            if (iArr2 == null) {
                iArr2 = null;
            }
            float[] fArr5 = (float[]) this.U;
            float[] fArr6 = fArr5 != null ? fArr5 : null;
            LS1 ls1 = new LS1();
            int length = fArr6.length - 1;
            C5844li[][] c5844liArr = new C5844li[length][];
            int i13 = 1;
            int i14 = 1;
            for (int i15 = 0; i15 < length; i15++) {
                int i16 = iArr2[i15];
                int i17 = 3;
                if (i16 == 0) {
                    i14 = i17;
                } else if (i16 == 1) {
                    i13 = 1;
                    i14 = i13;
                } else {
                    if (i16 != 2) {
                        if (i16 != 3) {
                            i17 = 4;
                            if (i16 != 4) {
                                i17 = 5;
                                if (i16 == 5) {
                                    i14 = i17;
                                }
                            } else {
                                i14 = i17;
                            }
                        } else {
                            if (i13 != 1) {
                                i13 = 1;
                            }
                            i14 = i13;
                        }
                    }
                    i13 = 2;
                    i14 = i13;
                }
                float[] fArr7 = fArr4[i15];
                int length2 = (fArr7.length % 2) + (fArr7.length / 2);
                C5844li[] c5844liArr2 = new C5844li[length2];
                int i18 = 0;
                while (i18 < length2) {
                    int i19 = i18 * 2;
                    float f = fArr6[i15];
                    int i20 = i15 + 1;
                    float f2 = fArr6[i20];
                    float[] fArr8 = fArr4[i15];
                    float f3 = fArr8[i19];
                    int i21 = i19 + 1;
                    float f4 = fArr8[i21];
                    float[] fArr9 = fArr4[i20];
                    int i22 = i18;
                    c5844liArr2[i22] = new C5844li(i14, f, f2, f3, f4, fArr9[i19], fArr9[i21]);
                    i18 = i22 + 1;
                }
                c5844liArr[i15] = c5844liArr2;
            }
            ls1.O = c5844liArr;
            this.b0 = ls1;
        }
    }

    public C8714wQ2 g(short[] sArr) {
        UG2 ug2 = null;
        if (sArr.length != 1280 || ((C7642sQ2) this.Q).i) {
            return null;
        }
        float[] fArr = (float[]) this.U;
        System.arraycopy(fArr, 1280, fArr, 0, 480);
        for (int i = 0; i < 1280; i++) {
            ((float[]) this.U)[i + 480] = sArr[i];
        }
        int i2 = this.P;
        if (i2 < 1760) {
            int i3 = i2 + 1280;
            this.P = i3;
            if (i3 < 1760) {
                return null;
            }
        }
        System.arraycopy((float[]) this.U, 0, ((float[][]) this.T)[0], 0, 1760);
        synchronized (((C7642sQ2) this.Q).h) {
            if (((C7642sQ2) this.Q).i) {
                return null;
            }
            ((C7642sQ2) this.Q).a.run((float[][]) this.T, (float[][][][]) this.V);
            for (int i4 = 0; i4 < 8; i4++) {
                float[] fArr2 = new float[32];
                for (int i5 = 0; i5 < 32; i5++) {
                    fArr2[i5] = (((float[][][][]) this.V)[0][0][i4][i5] / 10.0f) + 2.0f;
                }
                ((C8791wi) this.R).h(fArr2);
            }
            while (((C8791wi) this.R).d() > 100) {
                ((C8791wi) this.R).o();
            }
            if (((C8791wi) this.R).d() < 76) {
                return null;
            }
            int iD = ((C8791wi) this.R).d() - 76;
            for (int i6 = 0; i6 < 76; i6++) {
                float[] fArr3 = (float[]) ((C8791wi) this.R).get(iD + i6);
                for (int i7 = 0; i7 < 32; i7++) {
                    ((float[][][][]) this.W)[0][i6][i7][0] = fArr3[i7];
                }
            }
            synchronized (((C7642sQ2) this.Q).h) {
                if (((C7642sQ2) this.Q).i) {
                    return null;
                }
                ((C7642sQ2) this.Q).b.run((float[][][][]) this.W, (float[][][][]) this.X);
                C4874i50 c4874i50 = (C4874i50) this.S;
                float[] fArr4 = ((float[][][][]) this.X)[0][0][0];
                float[] fArrCopyOf = Arrays.copyOf(fArr4, fArr4.length);
                C8791wi c8791wi = c4874i50.a;
                c8791wi.h(fArrCopyOf);
                while (c8791wi.d() > 40) {
                    c8791wi.o();
                }
                if (((C4874i50) this.S).a.d() < 25) {
                    return null;
                }
                int iD2 = ((C4874i50) this.S).a.d() - 25;
                for (int i8 = 0; i8 < 25; i8++) {
                    System.arraycopy((float[]) ((C4874i50) this.S).a.get(iD2 + i8), 0, ((float[][][]) this.Y)[0][i8], 0, 96);
                }
                synchronized (((C7642sQ2) this.Q).h) {
                    try {
                        if (((C7642sQ2) this.Q).i) {
                            return null;
                        }
                        ((C7642sQ2) this.Q).c.run((float[][][]) this.Y, (float[][]) this.Z);
                        ((C7642sQ2) this.Q).d.run((float[][][]) this.Y, (float[][]) this.a0);
                        Interpreter interpreter = ((C7642sQ2) this.Q).e;
                        if (interpreter != null) {
                            interpreter.run((float[][][]) this.Y, (float[][]) this.b0);
                            ug2 = UG2.a;
                        }
                        if (ug2 == null) {
                            ((float[][]) this.b0)[0][0] = 0.0f;
                        }
                        return new C8714wQ2(((float[][]) this.Z)[0][0], ((float[][]) this.a0)[0][0], ((float[][]) this.b0)[0][0]);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public void h() {
        this.P = 0;
        Arrays.fill((float[]) this.U, 0.0f);
        ((C8791wi) this.R).clear();
        ((C4874i50) this.S).a.clear();
    }

    public void i() {
        int iC = AbstractC0094Ax.C(this.P);
        if (iC == 0) {
            this.P = 5;
            return;
        }
        if (iC != 1 && iC != 2 && iC != 3) {
            if (iC == 4) {
                return;
            }
            throw new IllegalStateException("State " + AbstractC7055qD2.A(this.P) + " is not handled");
        }
        this.P = 5;
        ((C3229bx) this.b0).b((C8360v60) this.T);
        this.V = null;
        C8360v60 c8360v60 = (C8360v60) this.T;
        if (c8360v60 == null) {
            ((C3229bx) this.Z).b(null);
            return;
        }
        Objects.toString(c8360v60);
        C8360v60 c8360v61 = (C8360v60) this.T;
        c8360v61.getClass();
        c8360v61.h.execute(new RunnableC5145j60(c8360v61, 4));
        ((C8360v60) this.T).i.a(new RunnableC1963Sw1(this, 21), (Executor) this.R);
        this.T = null;
    }

    @Override // defpackage.InterfaceC4405gK2
    public int j() {
        return 0;
    }

    @Override // defpackage.InterfaceC4137fK2
    public AbstractC0430Ed r(long j, AbstractC0430Ed abstractC0430Ed, AbstractC0430Ed abstractC0430Ed2, AbstractC0430Ed abstractC0430Ed3) {
        int i = 0;
        long j2 = AbstractC9316yf3.j((j / 1000000) - ((long) 0), 0L, s());
        if (j2 < 0) {
            return abstractC0430Ed3;
        }
        f(abstractC0430Ed, abstractC0430Ed2, abstractC0430Ed3);
        if (((LS1) this.b0) == null) {
            AbstractC0430Ed abstractC0430EdT = t((j2 - 1) * 1000000, abstractC0430Ed, abstractC0430Ed2, abstractC0430Ed3);
            AbstractC0430Ed abstractC0430EdT2 = t(j2 * 1000000, abstractC0430Ed, abstractC0430Ed2, abstractC0430Ed3);
            int iB = abstractC0430EdT.b();
            while (i < iB) {
                AbstractC0430Ed abstractC0430Ed4 = (AbstractC0430Ed) this.Y;
                if (abstractC0430Ed4 == null) {
                    abstractC0430Ed4 = null;
                }
                abstractC0430Ed4.e((abstractC0430EdT.a(i) - abstractC0430EdT2.a(i)) * 1000.0f, i);
                i++;
            }
            AbstractC0430Ed abstractC0430Ed5 = (AbstractC0430Ed) this.Y;
            if (abstractC0430Ed5 == null) {
                return null;
            }
            return abstractC0430Ed5;
        }
        int i2 = (int) j2;
        float fE = e(d(i2), i2, false);
        LS1 ls1 = (LS1) this.b0;
        if (ls1 == null) {
            ls1 = null;
        }
        float[] fArr = (float[]) this.W;
        if (fArr == null) {
            fArr = null;
        }
        C5844li[][] c5844liArr = (C5844li[][]) ls1.O;
        float f = c5844liArr[0][0].a;
        if (fE < f) {
            fE = f;
        } else if (fE > c5844liArr[c5844liArr.length - 1][0].b) {
            fE = c5844liArr[c5844liArr.length - 1][0].b;
        }
        int length = c5844liArr.length;
        boolean z = false;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = 0;
            int i5 = 0;
            while (i4 < fArr.length) {
                C5844li c5844li = c5844liArr[i3][i5];
                if (fE <= c5844li.b) {
                    if (c5844li.r) {
                        fArr[i4] = c5844li.n;
                        fArr[i4 + 1] = c5844li.o;
                    } else {
                        c5844li.c(fE);
                        fArr[i4] = c5844liArr[i3][i5].a();
                        fArr[i4 + 1] = c5844liArr[i3][i5].b();
                    }
                    z = true;
                }
                i4 += 2;
                i5++;
            }
            if (z) {
                break;
            }
        }
        float[] fArr2 = (float[]) this.W;
        if (fArr2 == null) {
            fArr2 = null;
        }
        int length2 = fArr2.length;
        while (i < length2) {
            AbstractC0430Ed abstractC0430Ed6 = (AbstractC0430Ed) this.Y;
            if (abstractC0430Ed6 == null) {
                abstractC0430Ed6 = null;
            }
            float[] fArr3 = (float[]) this.W;
            if (fArr3 == null) {
                fArr3 = null;
            }
            abstractC0430Ed6.e(fArr3[i], i);
            i++;
        }
        AbstractC0430Ed abstractC0430Ed7 = (AbstractC0430Ed) this.Y;
        if (abstractC0430Ed7 == null) {
            return null;
        }
        return abstractC0430Ed7;
    }

    @Override // defpackage.InterfaceC4405gK2
    public int s() {
        return this.P;
    }

    @Override // defpackage.InterfaceC4137fK2
    public AbstractC0430Ed t(long j, AbstractC0430Ed abstractC0430Ed, AbstractC0430Ed abstractC0430Ed2, AbstractC0430Ed abstractC0430Ed3) {
        int length;
        AbstractC0430Ed abstractC0430Ed4 = abstractC0430Ed;
        AbstractC0430Ed abstractC0430Ed5 = abstractC0430Ed2;
        int i = 0;
        int iJ = (int) AbstractC9316yf3.j((j / 1000000) - ((long) 0), 0L, s());
        C1495Oj1 c1495Oj1 = (C1495Oj1) this.R;
        if (c1495Oj1.b(iJ)) {
            return ((C4941iK2) c1495Oj1.f(iJ)).a;
        }
        if (iJ >= this.P) {
            return abstractC0430Ed5;
        }
        if (iJ <= 0) {
            return abstractC0430Ed4;
        }
        f(abstractC0430Ed4, abstractC0430Ed5, abstractC0430Ed3);
        if (((LS1) this.b0) == null) {
            int iD = d(iJ);
            float fE = e(iD, iJ, true);
            C1391Nj1 c1391Nj1 = (C1391Nj1) this.Q;
            int iC = c1391Nj1.c(iD);
            if (c1495Oj1.b(iC)) {
                abstractC0430Ed4 = ((C4941iK2) c1495Oj1.f(iC)).a;
            }
            int iC2 = c1391Nj1.c(iD + 1);
            if (c1495Oj1.b(iC2)) {
                abstractC0430Ed5 = ((C4941iK2) c1495Oj1.f(iC2)).a;
            }
            AbstractC0430Ed abstractC0430Ed6 = (AbstractC0430Ed) this.X;
            if (abstractC0430Ed6 == null) {
                abstractC0430Ed6 = null;
            }
            int iB = abstractC0430Ed6.b();
            while (i < iB) {
                AbstractC0430Ed abstractC0430Ed7 = (AbstractC0430Ed) this.X;
                if (abstractC0430Ed7 == null) {
                    abstractC0430Ed7 = null;
                }
                float fA = abstractC0430Ed4.a(i);
                float fA2 = abstractC0430Ed5.a(i);
                UF2 uf2 = VJ2.a;
                abstractC0430Ed7.e((fA2 * fE) + ((1 - fE) * fA), i);
                i++;
            }
            AbstractC0430Ed abstractC0430Ed8 = (AbstractC0430Ed) this.X;
            if (abstractC0430Ed8 == null) {
                return null;
            }
            return abstractC0430Ed8;
        }
        float fE2 = e(d(iJ), iJ, false);
        LS1 ls1 = (LS1) this.b0;
        if (ls1 == null) {
            ls1 = null;
        }
        float[] fArr = (float[]) this.V;
        if (fArr == null) {
            fArr = null;
        }
        C5844li[][] c5844liArr = (C5844li[][]) ls1.O;
        float f = c5844liArr[0][0].a;
        if (fE2 < f || fE2 > c5844liArr[c5844liArr.length - 1][0].b) {
            if (fE2 > c5844liArr[c5844liArr.length - 1][0].b) {
                length = c5844liArr.length - 1;
                f = c5844liArr[c5844liArr.length - 1][0].b;
            } else {
                length = 0;
            }
            float f2 = fE2 - f;
            int i2 = 0;
            int i3 = 0;
            while (i2 < fArr.length) {
                C5844li c5844li = c5844liArr[length][i3];
                if (c5844li.r) {
                    float f3 = c5844li.a;
                    float f4 = c5844li.k;
                    float f5 = c5844li.e;
                    float f6 = c5844li.c;
                    fArr[i2] = (c5844li.n * f2) + AbstractC6494o8.c(f5, f6, (f - f3) * f4, f6);
                    float f7 = (f - f3) * f4;
                    float f8 = c5844li.f;
                    float f9 = c5844li.d;
                    fArr[i2 + 1] = (c5844li.o * f2) + AbstractC6494o8.c(f8, f9, f7, f9);
                } else {
                    c5844li.c(f);
                    C5844li c5844li2 = c5844liArr[length][i3];
                    fArr[i2] = (c5844li2.a() * f2) + (c5844li2.l * c5844li2.h) + c5844li2.n;
                    C5844li c5844li3 = c5844liArr[length][i3];
                    fArr[i2 + 1] = (c5844li3.b() * f2) + (c5844li3.m * c5844li3.i) + c5844li3.o;
                }
                i2 += 2;
                i3++;
            }
        } else {
            int length2 = c5844liArr.length;
            boolean z = false;
            for (int i4 = 0; i4 < length2; i4++) {
                int i5 = 0;
                int i6 = 0;
                while (i5 < fArr.length) {
                    C5844li c5844li4 = c5844liArr[i4][i6];
                    if (fE2 <= c5844li4.b) {
                        if (c5844li4.r) {
                            float f10 = c5844li4.a;
                            float f11 = c5844li4.k;
                            float f12 = c5844li4.e;
                            float f13 = c5844li4.c;
                            fArr[i5] = AbstractC6494o8.c(f12, f13, (fE2 - f10) * f11, f13);
                            float f14 = c5844li4.f;
                            float f15 = c5844li4.d;
                            fArr[i5 + 1] = AbstractC6494o8.c(f14, f15, (fE2 - f10) * f11, f15);
                        } else {
                            c5844li4.c(fE2);
                            C5844li c5844li5 = c5844liArr[i4][i6];
                            fArr[i5] = (c5844li5.l * c5844li5.h) + c5844li5.n;
                            fArr[i5 + 1] = (c5844li5.m * c5844li5.i) + c5844li5.o;
                        }
                        z = true;
                    }
                    i5 += 2;
                    i6++;
                }
                if (z) {
                    break;
                }
            }
        }
        float[] fArr2 = (float[]) this.V;
        if (fArr2 == null) {
            fArr2 = null;
        }
        int length3 = fArr2.length;
        while (i < length3) {
            AbstractC0430Ed abstractC0430Ed9 = (AbstractC0430Ed) this.X;
            if (abstractC0430Ed9 == null) {
                abstractC0430Ed9 = null;
            }
            float[] fArr3 = (float[]) this.V;
            if (fArr3 == null) {
                fArr3 = null;
            }
            abstractC0430Ed9.e(fArr3[i], i);
            i++;
        }
        AbstractC0430Ed abstractC0430Ed10 = (AbstractC0430Ed) this.X;
        if (abstractC0430Ed10 == null) {
            return null;
        }
        return abstractC0430Ed10;
    }

    public String toString() {
        switch (this.O) {
            case 1:
                return "VideoEncoderSession@" + hashCode() + " for " + Objects.toString((C1105Kp2) this.V, "SURFACE_REQUEST_NOT_CONFIGURED");
            default:
                return super.toString();
        }
    }

    public C5207jK2(C2485Xx c2485Xx, Executor executor, Executor executor2) {
        this.O = 1;
        this.T = null;
        this.U = null;
        this.V = null;
        this.W = null;
        this.X = null;
        this.P = 1;
        this.Y = new C0831Hz0(new IllegalStateException("Cannot close the encoder before configuring."), 1);
        this.Z = null;
        this.a0 = new C0831Hz0(new IllegalStateException("Cannot close the encoder before configuring."), 1);
        this.b0 = null;
        this.Q = executor2;
        this.R = executor;
        this.S = c2485Xx;
    }

    public C5207jK2(C1391Nj1 c1391Nj1, C1495Oj1 c1495Oj1, int i, C5407k5 c5407k5) {
        this.O = 0;
        this.Q = c1391Nj1;
        this.R = c1495Oj1;
        this.P = i;
        this.S = c5407k5;
    }
}
