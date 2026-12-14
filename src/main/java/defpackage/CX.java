package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class CX implements KM1 {
    public final /* synthetic */ int O = 2;
    public final KM1 P;
    public final KM1 Q;
    public final KM1 R;
    public final KM1 S;
    public final KM1 T;

    public CX(C7124qV c7124qV, KM1 km1) {
        C7592sE0 c7592sE0 = AbstractC7296r73.a;
        C8128uE0 c8128uE0 = AbstractC7832t73.a;
        C0675Gm0 c0675Gm0 = R03.a;
        this.P = c7592sE0;
        this.Q = c8128uE0;
        this.R = c0675Gm0;
        this.S = c7124qV;
        this.T = km1;
    }

    @Override // defpackage.KM1
    public final Object get() {
        switch (this.O) {
            case 0:
                return new BX((Executor) this.P.get(), (C2207Vf1) this.Q.get(), (YD0) this.R.get(), (Q70) this.S.get(), (InterfaceC2252Vq2) this.T.get());
            case 1:
                return new C6866pX1((KI2) this.P.get(), (KI2) this.Q.get(), (C1190Ll) this.R.get(), (IZ1) this.S.get(), this.T);
            default:
                return new ZE2((KI2) this.P.get(), (KI2) this.Q.get(), (AZ1) this.R.get(), (GI2) this.S.get(), (C3650dW2) this.T.get());
        }
    }

    public CX(CX cx, HI2 hi2, C5410k52 c5410k52) {
        C7592sE0 c7592sE0 = AbstractC7296r73.a;
        C8128uE0 c8128uE0 = AbstractC7832t73.a;
        this.P = c7592sE0;
        this.Q = c8128uE0;
        this.R = cx;
        this.S = hi2;
        this.T = c5410k52;
    }

    public CX(KM1 km1, KM1 km2, C6956pr2 c6956pr2, KM1 km3, KM1 km4) {
        this.P = km1;
        this.Q = km2;
        this.R = c6956pr2;
        this.S = km3;
        this.T = km4;
    }
}
