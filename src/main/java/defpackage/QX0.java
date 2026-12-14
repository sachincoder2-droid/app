package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class QX0 implements InterfaceC7258r00 {
    public final /* synthetic */ int a;
    public final /* synthetic */ C5730lH1 b;

    public /* synthetic */ QX0(C5730lH1 c5730lH1, int i) {
        this.a = i;
        this.b = c5730lH1;
    }

    @Override // defpackage.InterfaceC7258r00
    public final void a() {
        switch (this.a) {
            case 0:
                C5730lH1 c5730lH1 = this.b;
                if (!((AbstractC6065mY0) c5730lH1.o.O.getValue()).a()) {
                    AbstractC5030if3.f(c5730lH1.v, null, 0, new C8137uG1(c5730lH1, null), 3);
                } else {
                    c5730lH1.k();
                }
                break;
            default:
                C5730lH1 c5730lH2 = this.b;
                AbstractC5030if3.f(c5730lH2.v, null, 0, new MG1(c5730lH2, null), 3);
                break;
        }
    }
}
