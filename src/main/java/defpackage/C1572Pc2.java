package defpackage;

/* JADX INFO: renamed from: Pc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1572Pc2 implements T20 {
    public final int O;
    public InterfaceC0035Ai0 P;
    public final C7875tI Q;
    public final C8054ty1 R;
    public InterfaceC0139Bi0 S;
    public final float[] T;
    public final C8322uy1 U;
    public boolean V;
    public final C8054ty1 W;
    public final C8054ty1 X;
    public final C9126xy1 Y;
    public final C4956iO1 Z;
    public final C8054ty1 a0;
    public final C8054ty1 b0;
    public final F9 c0;
    public final C0148Bk1 d0;

    public C1572Pc2(float f, int i, InterfaceC0035Ai0 interfaceC0035Ai0, C7875tI c7875tI) {
        float[] fArr;
        this.O = i;
        this.P = interfaceC0035Ai0;
        this.Q = c7875tI;
        this.R = Xe3.c(f);
        if (i == 0) {
            fArr = new float[0];
        } else {
            int i2 = i + 2;
            float[] fArr2 = new float[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                fArr2[i3] = i3 / (i + 1);
            }
            fArr = fArr2;
        }
        this.T = fArr;
        this.U = R03.d(0);
        this.W = Xe3.c(0.0f);
        this.X = Xe3.c(0.0f);
        this.Y = T03.h(Boolean.FALSE, H53.Y);
        this.Z = new C4956iO1(this, 13);
        C7875tI c7875tI2 = this.Q;
        float f2 = c7875tI2.a;
        float f3 = c7875tI2.b - f2;
        this.a0 = Xe3.c(ZF2.j(0.0f, 0.0f, AbstractC9316yf3.h(f3 == 0.0f ? 0.0f : (f - f2) / f3, 0.0f, 1.0f)));
        this.b0 = Xe3.c(0.0f);
        this.c0 = new F9(this, 1);
        this.d0 = new C0148Bk1();
    }

    @Override // defpackage.T20
    public final Object a(P20 p20, InterfaceC4174fU interfaceC4174fU) {
        Object objH = AbstractC8746wY2.h(new C1468Oc2(this, p20, null), interfaceC4174fU);
        return objH == XU.O ? objH : UG2.a;
    }

    public final void b(float f) {
        float fH = this.U.h();
        C8054ty1 c8054ty1 = this.X;
        float f2 = 2;
        float fMax = Math.max(fH - (c8054ty1.h() / f2), 0.0f);
        float fMin = Math.min(c8054ty1.h() / f2, fMax);
        C8054ty1 c8054ty2 = this.a0;
        float fH2 = c8054ty2.h() + f;
        C8054ty1 c8054ty3 = this.b0;
        c8054ty2.i(c8054ty3.h() + fH2);
        c8054ty3.i(0.0f);
        float fE = AbstractC1364Nc2.e(c8054ty2.h(), fMin, fMax, this.T);
        C7875tI c7875tI = this.Q;
        float f3 = fMax - fMin;
        float fJ = ZF2.j(c7875tI.a, c7875tI.b, AbstractC9316yf3.h(f3 == 0.0f ? 0.0f : (fE - fMin) / f3, 0.0f, 1.0f));
        if (fJ == this.R.h()) {
            return;
        }
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.S;
        if (interfaceC0139Bi0 != null) {
            interfaceC0139Bi0.k(Float.valueOf(fJ));
        } else {
            d(fJ);
        }
    }

    public final float c() {
        C7875tI c7875tI = this.Q;
        float f = c7875tI.a;
        float fH = this.R.h();
        float f2 = c7875tI.a;
        float f3 = c7875tI.b;
        float fH2 = AbstractC9316yf3.h(fH, f2, f3);
        float f4 = f3 - f;
        return AbstractC9316yf3.h(f4 == 0.0f ? 0.0f : (fH2 - f) / f4, 0.0f, 1.0f);
    }

    public final void d(float f) {
        C7875tI c7875tI = this.Q;
        float f2 = c7875tI.a;
        float f3 = c7875tI.b;
        this.R.i(AbstractC1364Nc2.e(AbstractC9316yf3.h(f, f2, f3), c7875tI.a, f3, this.T));
    }
}
