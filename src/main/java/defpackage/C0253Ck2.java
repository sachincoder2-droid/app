package defpackage;

/* JADX INFO: renamed from: Ck2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0253Ck2 implements InterfaceC4174fU, YU {
    public final InterfaceC4174fU O;
    public final PU P;

    public C0253Ck2(InterfaceC4174fU interfaceC4174fU, PU pu) {
        this.O = interfaceC4174fU;
        this.P = pu;
    }

    @Override // defpackage.YU
    public final YU e() {
        InterfaceC4174fU interfaceC4174fU = this.O;
        if (interfaceC4174fU instanceof YU) {
            return (YU) interfaceC4174fU;
        }
        return null;
    }

    @Override // defpackage.InterfaceC4174fU
    public final PU h() {
        return this.P;
    }

    @Override // defpackage.InterfaceC4174fU
    public final void l(Object obj) {
        this.O.l(obj);
    }
}
