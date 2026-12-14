package defpackage;

/* JADX INFO: renamed from: pa1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6878pa1 extends AbstractC2352Wp2 implements InterfaceC0763Hi0 {
    public int S;
    public /* synthetic */ long T;
    public /* synthetic */ long U;
    public /* synthetic */ InterfaceC0035Ai0 V;

    @Override // defpackage.InterfaceC0763Hi0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        C6878pa1 c6878pa1 = new C6878pa1(4, (InterfaceC4174fU) obj4);
        c6878pa1.T = jLongValue;
        c6878pa1.U = jLongValue2;
        c6878pa1.V = (InterfaceC0035Ai0) obj3;
        return c6878pa1.u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            long j = this.T;
            long j2 = this.U;
            InterfaceC0035Ai0 interfaceC0035Ai0 = this.V;
            Ki3 ki3 = Ki3.Q;
            this.S = 1;
            obj = ki3.Y(j, j2, interfaceC0035Ai0, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
