package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class NX0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ InterfaceC0139Bi0 S;
    public final /* synthetic */ InterfaceC0035Ai0 T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NX0(String str, KZ0 kz0, VZ0 vz0, TZ0 tz0, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = str;
        this.R = kz0;
        this.S = vz0;
        this.T = tz0;
        this.U = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.U | 1);
                KZ0 kz0 = (KZ0) this.R;
                VZ0 vz0 = (VZ0) this.S;
                TZ0 tz0 = (TZ0) this.T;
                AbstractC4191fY0.b(this.Q, kz0, vz0, tz0, (C7639sQ) obj, iE);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.U | 1);
                KZ0 kz1 = (KZ0) this.R;
                VZ0 vz1 = (VZ0) this.S;
                TZ0 tz1 = (TZ0) this.T;
                AbstractC4191fY0.b(this.Q, kz1, vz1, tz1, (C7639sQ) obj, iE2);
                break;
        }
        return UG2.a;
    }
}
