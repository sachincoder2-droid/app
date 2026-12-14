package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public class KZ1 extends M implements YU {
    public final InterfaceC4174fU R;

    public KZ1(InterfaceC4174fU interfaceC4174fU, PU pu) {
        super(pu, true);
        this.R = interfaceC4174fU;
    }

    @Override // defpackage.YU
    public final YU e() {
        InterfaceC4174fU interfaceC4174fU = this.R;
        if (interfaceC4174fU instanceof YU) {
            return (YU) interfaceC4174fU;
        }
        return null;
    }

    @Override // defpackage.C5181jE0
    public final boolean i0() {
        return true;
    }

    @Override // defpackage.C5181jE0
    public void x(Object obj) {
        AbstractC7797t03.h(AbstractC3162bg3.d(this.R), Yh3.a(obj), null);
    }

    @Override // defpackage.C5181jE0
    public void z(Object obj) {
        this.R.l(Yh3.a(obj));
    }
}
