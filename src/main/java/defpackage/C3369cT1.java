package defpackage;

/* JADX INFO: renamed from: cT1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3369cT1 implements InterfaceC5485kN0 {
    public final /* synthetic */ EnumC3077bN0 O;
    public final /* synthetic */ C5766lQ1 P;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ EnumC3077bN0 R;
    public final /* synthetic */ InterfaceC2077Tz S;
    public final /* synthetic */ InterfaceC0460Ek1 T;
    public final /* synthetic */ InterfaceC0555Fi0 U;

    public C3369cT1(EnumC3077bN0 enumC3077bN0, C5766lQ1 c5766lQ1, WU wu, EnumC3077bN0 enumC3077bN1, C2181Uz c2181Uz, C0772Hk1 c0772Hk1, InterfaceC0555Fi0 interfaceC0555Fi0) {
        this.O = enumC3077bN0;
        this.P = c5766lQ1;
        this.Q = wu;
        this.R = enumC3077bN1;
        this.S = c2181Uz;
        this.T = c0772Hk1;
        this.U = interfaceC0555Fi0;
    }

    @Override // defpackage.InterfaceC5485kN0
    public final void w(InterfaceC6289nN0 interfaceC6289nN0, EnumC3077bN0 enumC3077bN0) {
        EnumC3077bN0 enumC3077bN1 = this.O;
        C5766lQ1 c5766lQ1 = this.P;
        if (enumC3077bN0 == enumC3077bN1) {
            c5766lQ1.O = AbstractC5030if3.f(this.Q, null, 0, new C3102bT1(this.T, this.U, null), 3);
            return;
        }
        if (enumC3077bN0 == this.R) {
            SD0 sd0 = (SD0) c5766lQ1.O;
            if (sd0 != null) {
                sd0.g(null);
            }
            c5766lQ1.O = null;
        }
        if (enumC3077bN0 == EnumC3077bN0.ON_DESTROY) {
            this.S.l(UG2.a);
        }
    }
}
