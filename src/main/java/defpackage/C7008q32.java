package defpackage;

/* JADX INFO: renamed from: q32, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7008q32 extends MU1 implements InterfaceC0555Fi0 {
    public int Q;
    public /* synthetic */ Object R;
    public final /* synthetic */ InterfaceC0139Bi0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7008q32(D7 d7, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = d7;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7008q32) r((InterfaceC4174fU) obj2, (C3204bq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7008q32 c7008q32 = new C7008q32((D7) this.S, interfaceC4174fU);
        c7008q32.R = obj;
        return c7008q32;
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
        C9489zJ1 c9489zJ1 = (C9489zJ1) obj;
        if (c9489zJ1 != null) {
            this.S.k(new C1935Sp1(c9489zJ1.c));
        }
        return UG2.a;
    }
}
