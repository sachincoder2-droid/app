package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ST extends MU1 implements InterfaceC0555Fi0 {
    public int Q;
    public /* synthetic */ Object R;
    public final /* synthetic */ InterfaceC0139Bi0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ST(I i, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((ST) r((InterfaceC4174fU) obj2, (C3204bq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        ST st = new ST((I) this.S, interfaceC4174fU);
        st.R = obj;
        return st;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0056  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C3204bq2 c3204bq2;
        C9489zJ1 c9489zJ1;
        XU xu = XU.O;
        int i = this.Q;
        if (i != 0) {
            if (i == 1) {
                c3204bq2 = (C3204bq2) this.R;
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            c9489zJ1 = (C9489zJ1) obj;
            if (c9489zJ1 != null) {
                c9489zJ1.a();
            }
            return UG2.a;
        }
        Gg3.i(obj);
        c3204bq2 = (C3204bq2) this.R;
        this.R = c3204bq2;
        this.Q = 1;
        obj = AbstractC4986iW.b(c3204bq2, this);
        if (obj == xu) {
            return xu;
        }
        C9489zJ1 c9489zJ2 = (C9489zJ1) obj;
        c9489zJ2.a();
        this.S.k(new C1935Sp1(c9489zJ2.c));
        this.R = null;
        this.Q = 2;
        obj = AbstractC4286ft2.e(c3204bq2, EnumC7881tJ1.P, this);
        if (obj == xu) {
            return xu;
        }
        c9489zJ1 = (C9489zJ1) obj;
        if (c9489zJ1 != null) {
            c9489zJ1.a();
        }
        return UG2.a;
    }
}
