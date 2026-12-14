package defpackage;

/* JADX INFO: renamed from: Xr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2462Xr0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ EnumC4104fC1 Q;
    public final /* synthetic */ InterfaceC0139Bi0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2462Xr0(EnumC4104fC1 enumC4104fC1, InterfaceC0139Bi0 interfaceC0139Bi0, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = enumC4104fC1;
        this.R = interfaceC0139Bi0;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC2670Zr0.g(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            default:
                int iE = Gf3.e(this.S | 1);
                Ff3.d(this.Q, (C0317Da2) this.R, c7639sQ, iE);
                break;
        }
        return UG2.a;
    }
}
