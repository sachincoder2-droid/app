package defpackage;

/* JADX INFO: renamed from: nG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6260nG extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ NE T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6260nG(NE ne, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = ne;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6260nG) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6260nG(this.T, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003a A[RETURN] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C9203yF c9203yF;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            if (this.T.g) {
                this.S = 1;
                if (R03.b(1300L, this) == xu) {
                    return xu;
                }
                c9203yF = C9203yF.a;
                this.S = 2;
                if (c9203yF.l(this) == xu) {
                    return xu;
                }
            }
        } else if (i == 1) {
            Gg3.i(obj);
            c9203yF = C9203yF.a;
            this.S = 2;
            if (c9203yF.l(this) == xu) {
                return xu;
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
