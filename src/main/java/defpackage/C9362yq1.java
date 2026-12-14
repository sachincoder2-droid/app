package defpackage;

/* JADX INFO: renamed from: yq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9362yq1 implements InterfaceC5485kN0, InterfaceC1973Sz {
    public final C6825pN0 O;
    public final AbstractC7754sq1 P;
    public C9630zq1 Q;
    public final /* synthetic */ C0068Aq1 R;

    public C9362yq1(C0068Aq1 c0068Aq1, C6825pN0 c6825pN0, AbstractC7754sq1 abstractC7754sq1) {
        this.R = c0068Aq1;
        this.O = c6825pN0;
        this.P = abstractC7754sq1;
        c6825pN0.a(this);
    }

    @Override // defpackage.InterfaceC1973Sz
    public final void cancel() {
        this.O.f(this);
        this.P.b.remove(this);
        C9630zq1 c9630zq1 = this.Q;
        if (c9630zq1 != null) {
            c9630zq1.cancel();
        }
        this.Q = null;
    }

    @Override // defpackage.InterfaceC5485kN0
    public final void w(InterfaceC6289nN0 interfaceC6289nN0, EnumC3077bN0 enumC3077bN0) {
        if (enumC3077bN0 == EnumC3077bN0.ON_START) {
            this.Q = this.R.b(this.P);
            return;
        }
        if (enumC3077bN0 != EnumC3077bN0.ON_STOP) {
            if (enumC3077bN0 == EnumC3077bN0.ON_DESTROY) {
                cancel();
            }
        } else {
            C9630zq1 c9630zq1 = this.Q;
            if (c9630zq1 != null) {
                c9630zq1.cancel();
            }
        }
    }
}
