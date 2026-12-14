package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ID extends CD {
    public final InterfaceC0659Gi0 S;

    public ID(InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC9308ye0 interfaceC9308ye0, PU pu, int i, int i2) {
        super(i, i2, pu, interfaceC9308ye0);
        this.S = interfaceC0659Gi0;
    }

    @Override // defpackage.AbstractC9463zD
    public final AbstractC9463zD d(PU pu, int i, int i2) {
        return new ID(this.S, this.R, pu, i, i2);
    }

    @Override // defpackage.CD
    public final Object f(InterfaceC9576ze0 interfaceC9576ze0, InterfaceC4174fU interfaceC4174fU) {
        Object objH = AbstractC8746wY2.h(new HD(this, interfaceC9576ze0, null), interfaceC4174fU);
        return objH == XU.O ? objH : UG2.a;
    }
}
