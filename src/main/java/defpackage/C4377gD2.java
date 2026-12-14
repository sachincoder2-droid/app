package defpackage;

/* JADX INFO: renamed from: gD2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4377gD2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C6787pD2 T;
    public final /* synthetic */ EnumC8662wD2 U;
    public final /* synthetic */ long V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4377gD2(C6787pD2 c6787pD2, EnumC8662wD2 enumC8662wD2, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c6787pD2;
        this.U = enumC8662wD2;
        this.V = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4377gD2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4377gD2(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C6787pD2 c6787pD2 = this.T;
                EnumC8662wD2 enumC8662wD2 = this.U;
                long j = this.V;
                this.S = 1;
                if (C6787pD2.a(c6787pD2, enumC8662wD2, j, this) == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        } catch (Exception unused) {
        } finally {
            this.T.g = false;
        }
        return UG2.a;
    }
}
