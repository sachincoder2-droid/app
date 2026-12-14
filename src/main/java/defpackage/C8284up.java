package defpackage;

/* JADX INFO: renamed from: up, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8284up extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ LA2 Q;
    public final /* synthetic */ InterfaceC0139Bi0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8284up(LA2 la2, InterfaceC0139Bi0 interfaceC0139Bi0, int i) {
        super(1);
        this.P = i;
        this.Q = la2;
        this.R = interfaceC0139Bi0;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                GA2 ga2 = (GA2) obj;
                LA2 la2 = this.Q;
                if (la2 != null) {
                    la2.b.setValue(ga2);
                }
                InterfaceC0139Bi0 interfaceC0139Bi0 = this.R;
                if (interfaceC0139Bi0 != null) {
                    interfaceC0139Bi0.k(ga2);
                }
                return UG2.a;
            default:
                LA2 la3 = this.Q;
                C2628Zg2 c2628Zg2 = la3.d;
                InterfaceC0139Bi0 interfaceC0139Bi1 = this.R;
                c2628Zg2.add(interfaceC0139Bi1);
                return new C0938Ja(8, la3, interfaceC0139Bi1);
        }
    }
}
