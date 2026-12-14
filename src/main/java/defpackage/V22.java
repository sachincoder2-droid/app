package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class V22 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C7811t32 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ V22(C7811t32 c7811t32, int i) {
        super(0);
        this.P = i;
        this.Q = c7811t32;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                C1935Sp1 c1935Sp1 = (C1935Sp1) this.Q.n.getValue();
                return new C1935Sp1(c1935Sp1 != null ? c1935Sp1.a : 9205357640488583168L);
            case 1:
                C1935Sp1 c1935Sp2 = (C1935Sp1) this.Q.o.getValue();
                return new C1935Sp1(c1935Sp2 != null ? c1935Sp2.a : 9205357640488583168L);
            case 2:
                C7811t32 c7811t32 = this.Q;
                c7811t32.s = true;
                c7811t32.p();
                c7811t32.p.setValue(null);
                c7811t32.q.setValue(null);
                return UG2.a;
            default:
                this.Q.i();
                return UG2.a;
        }
    }
}
