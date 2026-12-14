package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class HI2 implements KM1 {
    public final KM1 O;
    public final KM1 P;
    public final KM1 Q;
    public final KM1 R;
    public final KM1 S;
    public final KM1 T;
    public final KM1 U;
    public final KM1 V;
    public final KM1 W;

    public HI2(C2711a1 c2711a1, KM1 km1, KM1 km2, C6956pr2 c6956pr2, KM1 km3, KM1 km4, KM1 km5) {
        C7592sE0 c7592sE0 = AbstractC7296r73.a;
        C8128uE0 c8128uE0 = AbstractC7832t73.a;
        this.O = c2711a1;
        this.P = km1;
        this.Q = km2;
        this.R = c6956pr2;
        this.S = km3;
        this.T = km4;
        this.U = c7592sE0;
        this.V = c8128uE0;
        this.W = km5;
    }

    @Override // defpackage.KM1
    public final Object get() {
        return new GI2((Context) this.O.get(), (C2207Vf1) this.P.get(), (Q70) this.Q.get(), (YD0) this.R.get(), (Executor) this.S.get(), (InterfaceC2252Vq2) this.T.get(), (KI2) this.U.get(), (KI2) this.V.get(), (InterfaceC4662hI) this.W.get());
    }
}
