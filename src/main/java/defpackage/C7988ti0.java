package defpackage;

/* JADX INFO: renamed from: ti0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7988ti0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C5730lH1 Q;
    public final /* synthetic */ ED0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7988ti0(C5730lH1 c5730lH1, ED0 ed0, int i) {
        super(0);
        this.P = i;
        this.Q = c5730lH1;
        this.R = ed0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                String str = this.R.a;
                C5730lH1 c5730lH1 = this.Q;
                c5730lH1.getClass();
                AbstractC5030if3.f(c5730lH1.v, null, 0, new C7869tG1(c5730lH1, str, null), 3);
                break;
            default:
                String str2 = this.R.a;
                C5730lH1 c5730lH2 = this.Q;
                c5730lH2.getClass();
                AbstractC5030if3.f(c5730lH2.v, null, 0, new C7869tG1(c5730lH2, str2, null), 3);
                break;
        }
        return UG2.a;
    }
}
