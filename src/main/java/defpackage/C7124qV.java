package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: qV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7124qV implements KM1 {
    public final /* synthetic */ int O;
    public final KM1 P;
    public final KM1 Q;
    public final KM1 R;

    public C7124qV(C2711a1 c2711a1, int i) {
        this.O = i;
        switch (i) {
            case 1:
                Ki3 ki3 = G03.a;
                C6536oI c6536oI = N03.c;
                this.P = c2711a1;
                this.Q = ki3;
                this.R = c6536oI;
                break;
            default:
                C7592sE0 c7592sE0 = AbstractC7296r73.a;
                C8128uE0 c8128uE0 = AbstractC7832t73.a;
                this.P = c2711a1;
                this.Q = c7592sE0;
                this.R = c8128uE0;
                break;
        }
    }

    @Override // defpackage.KM1
    public final Object get() {
        switch (this.O) {
            case 0:
                return new C6856pV((Context) this.P.get(), (KI2) this.Q.get(), (KI2) this.R.get());
            default:
                return new IZ1(((Integer) this.R.get()).intValue(), (Context) this.P.get(), (String) this.Q.get());
        }
    }
}
