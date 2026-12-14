package defpackage;

/* JADX INFO: renamed from: Ts2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2052Ts2 extends MU1 implements InterfaceC0555Fi0 {
    public int Q;
    public /* synthetic */ Object R;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2052Ts2) r((InterfaceC4174fU) obj2, (C3204bq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2052Ts2 c2052Ts2 = new C2052Ts2(interfaceC4174fU);
        c2052Ts2.R = obj;
        return c2052Ts2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.Q;
        if (i == 0) {
            Gg3.i(obj);
            C3204bq2 c3204bq2 = (C3204bq2) this.R;
            this.Q = 1;
            obj = AbstractC4286ft2.e(c3204bq2, EnumC7881tJ1.P, this);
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
