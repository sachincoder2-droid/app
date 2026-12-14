package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class HZ0 implements InterfaceC9308ye0 {
    public final /* synthetic */ InterfaceC9308ye0 O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;

    public HZ0(C0636Gc1 c0636Gc1, boolean z, boolean z2) {
        this.O = c0636Gc1;
        this.P = z;
        this.Q = z2;
    }

    @Override // defpackage.InterfaceC9308ye0
    public final Object b(InterfaceC9576ze0 interfaceC9576ze0, InterfaceC4174fU interfaceC4174fU) {
        Object objB = this.O.b(new GZ0(interfaceC9576ze0, this.P, this.Q), interfaceC4174fU);
        return objB == XU.O ? objB : UG2.a;
    }
}
