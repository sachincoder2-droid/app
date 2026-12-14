package defpackage;

/* JADX INFO: renamed from: dt1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3749dt1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ C0490Es U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3749dt1(boolean z, C0490Es c0490Es, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = z;
        this.U = c0490Es;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3749dt1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3749dt1(this.T, this.U, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0039 A[RETURN] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            if (this.T) {
                this.S = 1;
                if (R03.b(120L, this) == xu) {
                    return xu;
                }
                this.S = 2;
                if (this.U.a(null, this) == xu) {
                    return xu;
                }
            }
        } else if (i == 1) {
            Gg3.i(obj);
            this.S = 2;
            if (this.U.a(null, this) == xu) {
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
