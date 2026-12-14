package defpackage;

/* JADX INFO: renamed from: pt1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6963pt1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C1396Nk2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6963pt1(C1396Nk2 c1396Nk2, int i) {
        super(1);
        this.P = i;
        this.Q = c1396Nk2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                this.Q.a.setValue((EnumC0773Hk2) obj);
                break;
            default:
                long jLongValue = ((Number) obj).longValue();
                C1396Nk2 c1396Nk2 = this.Q;
                if (c1396Nk2.f != c1396Nk2.b() || c1396Nk2.k != c1396Nk2.b) {
                    c1396Nk2.c();
                    c1396Nk2.n.i(jLongValue);
                }
                break;
        }
        return UG2.a;
    }
}
