package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class KF0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0035Ai0 Q;
    public final /* synthetic */ Context R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ KF0(C1833Rq c1833Rq, Context context, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = c1833Rq;
        this.R = context;
        this.S = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                C3639dU c3639dU = AbstractC7065qG0.a;
                AbstractC7065qG0.e = null;
                C3639dU c3639dU2 = AbstractC1698Qi0.a;
                AbstractC1698Qi0.b(this.R, "KEYGUIDE retry-saved from=" + ((String) this.S.getValue()));
                this.Q.a();
                break;
            case 1:
                AbstractC6827pN2.g(this.Q, this.R, this.S);
                break;
            default:
                AbstractC6827pN2.g(this.Q, this.R, this.S);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KF0(Context context, C2397Xb c2397Xb, InterfaceC6123mk1 interfaceC6123mk1) {
        super(0);
        this.P = 0;
        this.R = context;
        this.Q = c2397Xb;
        this.S = interfaceC6123mk1;
    }
}
