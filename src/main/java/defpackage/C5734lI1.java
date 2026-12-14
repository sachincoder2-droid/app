package defpackage;

/* JADX INFO: renamed from: lI1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5734lI1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C5730lH1 Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5734lI1(C5730lH1 c5730lH1, TZ0 tz0, int i) {
        super(0);
        this.P = i;
        this.Q = c5730lH1;
        this.R = tz0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                TZ0 tz0 = (TZ0) this.R;
                C5730lH1 c5730lH1 = this.Q;
                c5730lH1.W.i(null);
                AbstractC5030if3.f(c5730lH1.v, null, 0, new DG1(c5730lH1, null), 3);
                tz0.a();
                break;
            default:
                TZ0 tz1 = (TZ0) this.R;
                C5730lH1 c5730lH2 = this.Q;
                c5730lH2.W.i(null);
                AbstractC5030if3.f(c5730lH2.v, null, 0, new DG1(c5730lH2, null), 3);
                tz1.a();
                break;
        }
        return UG2.a;
    }
}
