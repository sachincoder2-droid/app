package defpackage;

/* JADX INFO: renamed from: yL1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9229yL1 implements InterfaceC6123mk1, WU {
    public final PU O;
    public final /* synthetic */ InterfaceC6123mk1 P;

    public C9229yL1(InterfaceC6123mk1 interfaceC6123mk1, PU pu) {
        this.O = pu;
        this.P = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC2232Vl2
    public final Object getValue() {
        return this.P.getValue();
    }

    @Override // defpackage.WU
    public final PU i() {
        return this.O;
    }

    @Override // defpackage.InterfaceC6123mk1
    public final void setValue(Object obj) {
        this.P.setValue(obj);
    }
}
