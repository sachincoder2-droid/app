package defpackage;

/* JADX INFO: renamed from: fz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4310fz2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ C5766lQ1 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ C5648kz2 R;
    public final /* synthetic */ HO0 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ C1003Jq0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4310fz2(C5766lQ1 c5766lQ1, boolean z, C5648kz2 c5648kz2, HO0 ho0, int i, C1003Jq0 c1003Jq0) {
        super(1);
        this.P = c5766lQ1;
        this.Q = z;
        this.R = c5648kz2;
        this.S = ho0;
        this.T = i;
        this.U = c1003Jq0;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        C7787sy2 c7787sy2 = (C7787sy2) obj;
        this.P.O = c7787sy2;
        if (this.Q) {
            C2276Vw2 c2276Vw2 = C2276Vw2.a;
            C2276Vw2.d(this.R.a, c7787sy2, this.S, this.T, true, this.U, 32);
        }
        return UG2.a;
    }
}
