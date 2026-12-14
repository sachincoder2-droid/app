package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CD extends AbstractC9463zD {
    public final InterfaceC9308ye0 R;

    public CD(int i, int i2, PU pu, InterfaceC9308ye0 interfaceC9308ye0) {
        super(pu, i, i2);
        this.R = interfaceC9308ye0;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0073  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.AbstractC9463zD, defpackage.InterfaceC9308ye0
    public final Object b(InterfaceC9576ze0 interfaceC9576ze0, InterfaceC4174fU interfaceC4174fU) {
        Object objB;
        UG2 ug2 = UG2.a;
        XU xu = XU.O;
        if (this.P == -3) {
            PU puH = interfaceC4174fU.h();
            Boolean bool = Boolean.FALSE;
            MP mp = MP.l0;
            PU pu = this.O;
            PU puH2 = !((Boolean) pu.C(bool, mp)).booleanValue() ? puH.H(pu) : ZF2.h(puH, pu, false);
            if (AbstractC2894ag3.b(puH2, puH)) {
                objB = f(interfaceC9576ze0, interfaceC4174fU);
                if (objB != xu) {
                    return ug2;
                }
            } else {
                Ki3 ki3 = Ki3.S;
                if (AbstractC2894ag3.b(puH2.N(ki3), puH.N(ki3))) {
                    PU puH3 = interfaceC4174fU.h();
                    if (!(interfaceC9576ze0 instanceof S42 ? true : interfaceC9576ze0 instanceof C1615Pn1)) {
                        interfaceC9576ze0 = new C8642w9(interfaceC9576ze0, puH3);
                    }
                    objB = Ng3.r(puH2, interfaceC9576ze0, puH2.C(0, C3924eY1.r0), new BD(this, null), interfaceC4174fU);
                    if (objB != xu) {
                        return ug2;
                    }
                } else {
                    objB = super.b(interfaceC9576ze0, interfaceC4174fU);
                    if (objB != xu) {
                        return ug2;
                    }
                }
            }
        } else {
            objB = super.b(interfaceC9576ze0, interfaceC4174fU);
            if (objB != xu) {
                return ug2;
            }
        }
        return objB;
    }

    @Override // defpackage.AbstractC9463zD
    public final Object c(AL1 al1, InterfaceC4174fU interfaceC4174fU) {
        Object objF = f(new S42(al1), interfaceC4174fU);
        return objF == XU.O ? objF : UG2.a;
    }

    public abstract Object f(InterfaceC9576ze0 interfaceC9576ze0, InterfaceC4174fU interfaceC4174fU);

    @Override // defpackage.AbstractC9463zD
    public final String toString() {
        return this.R + " -> " + super.toString();
    }
}
