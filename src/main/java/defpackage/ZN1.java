package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ZN1 implements InterfaceC2336Wl2, InterfaceC9308ye0, InterfaceC1802Ri0 {
    public final /* synthetic */ InterfaceC2336Wl2 O;

    public ZN1(C2544Yl2 c2544Yl2) {
        this.O = c2544Yl2;
    }

    @Override // defpackage.InterfaceC1802Ri0
    public final InterfaceC9308ye0 a(PU pu, int i, int i2) {
        return (((i < 0 || i >= 2) && i != -2) || i2 != 2) ? A63.f(this, pu, i, i2) : this;
    }

    @Override // defpackage.InterfaceC9308ye0
    public final Object b(InterfaceC9576ze0 interfaceC9576ze0, InterfaceC4174fU interfaceC4174fU) {
        return this.O.b(interfaceC9576ze0, interfaceC4174fU);
    }

    @Override // defpackage.InterfaceC2336Wl2
    public final Object getValue() {
        return this.O.getValue();
    }
}
