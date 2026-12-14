package defpackage;

/* JADX INFO: renamed from: pG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6796pG extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int S;
    public int T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6796pG(int i, int i2, InterfaceC4174fU interfaceC4174fU) {
        super(1, interfaceC4174fU);
        this.S = i2;
        this.U = i;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC4174fU interfaceC4174fU = (InterfaceC4174fU) obj;
        switch (this.S) {
            case 0:
                return new C6796pG(this.U, 0, interfaceC4174fU).u(UG2.a);
            case 1:
                return new C6796pG(this.U, 1, interfaceC4174fU).u(UG2.a);
            default:
                return new C6796pG(this.U, 2, interfaceC4174fU).u(UG2.a);
        }
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        switch (this.S) {
            case 0:
                XU xu = XU.O;
                int i = this.T;
                if (i == 0) {
                    Gg3.i(obj);
                    C9203yF c9203yF = C9203yF.a;
                    this.T = 1;
                    if (c9203yF.k(this.U, this) == xu) {
                        return xu;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return UG2.a;
            case 1:
                XU xu2 = XU.O;
                int i2 = this.T;
                if (i2 == 0) {
                    Gg3.i(obj);
                    C9203yF c9203yF2 = C9203yF.a;
                    this.T = 1;
                    if (c9203yF2.o(this.U, this) == xu2) {
                        return xu2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return UG2.a;
            default:
                XU xu3 = XU.O;
                int i3 = this.T;
                if (i3 == 0) {
                    Gg3.i(obj);
                    C9203yF c9203yF3 = C9203yF.a;
                    QE qe = QE.O;
                    this.T = 1;
                    if (c9203yF3.G(this.U, qe, this) == xu3) {
                        return xu3;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return UG2.a;
        }
    }
}
