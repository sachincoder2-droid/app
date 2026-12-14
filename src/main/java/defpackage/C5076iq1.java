package defpackage;

/* JADX INFO: renamed from: iq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5076iq1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C5343jq1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5076iq1(C5343jq1 c5343jq1, int i) {
        super(0);
        this.P = i;
        this.Q = c5343jq1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                C5343jq1 c5343jq1 = this.Q;
                C0516Ey1 c0516Ey1 = (C0516Ey1) c5343jq1.c.a();
                c0516Ey1.getClass();
                if (AbstractC3240c.a(c0516Ey1) != -1) {
                    return C7057qE0.m(c0516Ey1.O.p(), true);
                }
                throw new IllegalStateException(("OkioStorage requires absolute paths, but did not get an absolute path from producePath = " + c5343jq1.c + ", instead got " + c0516Ey1).toString());
            default:
                UF0 uf0 = C5343jq1.f;
                C5343jq1 c5343jq2 = this.Q;
                synchronized (uf0) {
                    C5343jq1.e.remove(((C0516Ey1) c5343jq2.d.getValue()).O.p());
                }
                return UG2.a;
        }
    }
}
