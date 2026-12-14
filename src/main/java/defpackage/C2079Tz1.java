package defpackage;

/* JADX INFO: renamed from: Tz1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2079Tz1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C5434kA1 T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2079Tz1(C5434kA1 c5434kA1, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5434kA1;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2079Tz1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2079Tz1(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        String str = this.U;
        C5434kA1 c5434kA1 = this.T;
        try {
            if (i == 0) {
                Gg3.i(obj);
                this.S = 1;
                if (C5434kA1.e(c5434kA1, str, this) == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            c5434kA1.k.remove(str);
            return UG2.a;
        } catch (Throwable th) {
            c5434kA1.k.remove(str);
            throw th;
        }
    }
}
