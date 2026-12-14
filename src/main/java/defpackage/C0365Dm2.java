package defpackage;

/* JADX INFO: renamed from: Dm2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0365Dm2 extends AbstractC2352Wp2 implements InterfaceC0659Gi0 {
    public int S;
    public /* synthetic */ C4809hq1 T;

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        ((Boolean) obj2).getClass();
        C0365Dm2 c0365Dm2 = new C0365Dm2(3, (InterfaceC4174fU) obj3);
        c0365Dm2.T = (C4809hq1) obj;
        return c0365Dm2.u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C4809hq1 c4809hq1 = this.T;
            this.S = 1;
            c4809hq1.getClass();
            obj = C4809hq1.a(c4809hq1, this);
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
