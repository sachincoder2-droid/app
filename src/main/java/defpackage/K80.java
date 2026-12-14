package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class K80 extends MU1 implements InterfaceC0555Fi0 {
    public int Q;
    public /* synthetic */ Object R;
    public final /* synthetic */ String S = "PrimaryNotEditable";
    public final /* synthetic */ InterfaceC0035Ai0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K80(EU eu, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.T = eu;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((K80) r((InterfaceC4174fU) obj2, (C3204bq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        K80 k80 = new K80((EU) this.T, interfaceC4174fU);
        k80.R = obj;
        return k80;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C3204bq2 c3204bq2;
        XU xu = XU.O;
        int i = this.Q;
        EnumC7881tJ1 enumC7881tJ1 = EnumC7881tJ1.O;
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
            if (((C9489zJ1) obj) != null) {
                this.T.a();
            }
            return UG2.a;
        }
        Gg3.i(obj);
        c3204bq2 = (C3204bq2) this.R;
        this.R = c3204bq2;
        this.Q = 1;
        obj = AbstractC4286ft2.c(c3204bq2, enumC7881tJ1, this, 1);
        if (obj == xu) {
            return xu;
        }
        C9489zJ1 c9489zJ1 = (C9489zJ1) obj;
        if (AbstractC2894ag3.b(this.S, "SecondaryEditable")) {
            c9489zJ1.a();
        }
        this.R = null;
        this.Q = 2;
        obj = AbstractC4286ft2.e(c3204bq2, enumC7881tJ1, this);
        if (obj == xu) {
            return xu;
        }
        if (((C9489zJ1) obj) != null) {
            this.T.a();
        }
        return UG2.a;
    }
}
