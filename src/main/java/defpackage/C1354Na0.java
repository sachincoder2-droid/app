package defpackage;

/* JADX INFO: renamed from: Na0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1354Na0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0139Bi0 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C1354Na0(HH0 hh0, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(2);
        this.P = i;
        this.Q = (InterfaceC0139Bi0) hh0;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    c7639sQ.b0(770342548);
                    InterfaceC0139Bi0 interfaceC0139Bi0 = this.Q;
                    boolean zG = c7639sQ.g(interfaceC0139Bi0);
                    Object objQ = c7639sQ.Q();
                    InterfaceC6123mk1 interfaceC6123mk1 = this.R;
                    if (zG || objQ == C6300nQ.a) {
                        objQ = new C1250Ma0((C2602Za0) interfaceC0139Bi0, interfaceC6123mk1, 0);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ, null, false, null, null, null, null, null, null, ZF2.m(423794622, c7639sQ, new C3698dh(interfaceC6123mk1, 7)), c7639sQ, 805306368, 510);
                }
                break;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    InterfaceC6123mk1 interfaceC6123mk2 = this.R;
                    boolean z = !AbstractC8011tn2.o((String) interfaceC6123mk2.getValue());
                    c7639sQ2.b0(-1489359389);
                    InterfaceC0139Bi0 interfaceC0139Bi1 = this.Q;
                    boolean zG2 = c7639sQ2.g(interfaceC0139Bi1);
                    Object objQ2 = c7639sQ2.Q();
                    if (zG2 || objQ2 == C6300nQ.a) {
                        objQ2 = new C1250Ma0((Q2) interfaceC0139Bi1, interfaceC6123mk2, 3);
                        c7639sQ2.l0(objQ2);
                    }
                    c7639sQ2.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ2, null, z, null, null, null, null, null, null, OO.g, c7639sQ2, 805306368, 506);
                }
                break;
            default:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    c7639sQ3.b0(2089414073);
                    InterfaceC0139Bi0 interfaceC0139Bi2 = this.Q;
                    boolean zG3 = c7639sQ3.g(interfaceC0139Bi2);
                    Object objQ3 = c7639sQ3.Q();
                    if (zG3 || objQ3 == C6300nQ.a) {
                        objQ3 = new C1250Ma0((C5670l4) interfaceC0139Bi2, this.R, 4);
                        c7639sQ3.l0(objQ3);
                    }
                    c7639sQ3.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ3, null, false, null, null, null, null, null, null, RO.p, c7639sQ3, 805306368, 510);
                }
                break;
        }
        return UG2.a;
    }
}
