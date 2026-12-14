package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TJ2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ UJ2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TJ2(UJ2 uj2, int i) {
        super(1);
        this.P = i;
        this.Q = uj2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                UJ2 uj2 = this.Q;
                uj2.d = true;
                uj2.f.a();
                return UG2.a;
            default:
                InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
                UJ2 uj3 = this.Q;
                C2922an0 c2922an0 = uj3.b;
                float f = uj3.k;
                float f2 = uj3.l;
                C7398rW2 c7398rW2H = interfaceC2990b30.H();
                long jC = c7398rW2H.C();
                c7398rW2H.t().o();
                try {
                    ((LW1) c7398rW2H.P).J(f, f2, 0L);
                    c2922an0.a(interfaceC2990b30);
                    return UG2.a;
                } finally {
                    AbstractC3708dj.p(c7398rW2H, jC);
                }
        }
    }
}
