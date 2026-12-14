package defpackage;

/* JADX INFO: renamed from: Gc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0636Gc1 implements InterfaceC9308ye0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC9308ye0 P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ C0636Gc1(InterfaceC9308ye0 interfaceC9308ye0, Object obj, int i) {
        this.O = i;
        this.P = interfaceC9308ye0;
        this.Q = obj;
    }

    @Override // defpackage.InterfaceC9308ye0
    public final Object b(InterfaceC9576ze0 interfaceC9576ze0, InterfaceC4174fU interfaceC4174fU) {
        switch (this.O) {
            case 0:
                Object objB = this.P.b(new C1578Pe0(interfaceC9576ze0, (C2195Vc1) this.Q, 3), interfaceC4174fU);
                return objB == XU.O ? objB : UG2.a;
            case 1:
                Object objB2 = this.P.b(new C1578Pe0(interfaceC9576ze0, (C5730lH1) this.Q, 5), interfaceC4174fU);
                return objB2 == XU.O ? objB2 : UG2.a;
            default:
                Object objB3 = this.P.b(new C1578Pe0(interfaceC9576ze0, (S72) this.Q, 9), interfaceC4174fU);
                return objB3 == XU.O ? objB3 : UG2.a;
        }
    }
}
