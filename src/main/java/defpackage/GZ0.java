package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class GZ0 implements InterfaceC9576ze0 {
    public final /* synthetic */ InterfaceC9576ze0 O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;

    public GZ0(InterfaceC9576ze0 interfaceC9576ze0, boolean z, boolean z2) {
        this.O = interfaceC9576ze0;
        this.P = z;
        this.Q = z2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.InterfaceC9576ze0
    public final Object p(Object obj, InterfaceC4174fU interfaceC4174fU) {
        FZ0 fz0;
        if (interfaceC4174fU instanceof FZ0) {
            fz0 = (FZ0) interfaceC4174fU;
            int i = fz0.S;
            if ((i & Integer.MIN_VALUE) != 0) {
                fz0.S = i - Integer.MIN_VALUE;
            } else {
                fz0 = new FZ0(this, interfaceC4174fU);
            }
        } else {
            fz0 = new FZ0(this, interfaceC4174fU);
        }
        Object obj2 = fz0.R;
        XU xu = XU.O;
        int i2 = fz0.S;
        if (i2 == 0) {
            Gg3.i(obj2);
            C4205fb1 c4205fb1 = (C4205fb1) obj;
            C7866tF2 c7866tF2 = new C7866tF2(c4205fb1.L, c4205fb1.M, Boolean.valueOf(c4205fb1.T || (this.P && !c4205fb1.X) || this.Q));
            fz0.S = 1;
            if (this.O.p(c7866tF2, fz0) == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj2);
        }
        return UG2.a;
    }
}
