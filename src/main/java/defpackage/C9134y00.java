package defpackage;

/* JADX INFO: renamed from: y00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C9134y00 implements InterfaceC9308ye0 {
    public final InterfaceC9308ye0 O;
    public final InterfaceC0139Bi0 P;
    public final InterfaceC0555Fi0 Q;

    public C9134y00(InterfaceC9308ye0 interfaceC9308ye0) {
        Z80 z80 = Z80.k0;
        MP mp = MP.q0;
        this.O = interfaceC9308ye0;
        this.P = z80;
        this.Q = mp;
    }

    @Override // defpackage.InterfaceC9308ye0
    public final Object b(InterfaceC9576ze0 interfaceC9576ze0, InterfaceC4174fU interfaceC4174fU) {
        C5766lQ1 c5766lQ1 = new C5766lQ1();
        c5766lQ1.O = B53.a;
        Object objB = this.O.b(new C8642w9(this, c5766lQ1, interfaceC9576ze0), interfaceC4174fU);
        return objB == XU.O ? objB : UG2.a;
    }
}
