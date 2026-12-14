package defpackage;

/* JADX INFO: renamed from: ax, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2961ax extends AD {
    public final InterfaceC0555Fi0 S;

    public C2961ax(InterfaceC0555Fi0 interfaceC0555Fi0, PU pu, int i, int i2) {
        super(interfaceC0555Fi0, pu, i, i2);
        this.S = interfaceC0555Fi0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.AD, defpackage.AbstractC9463zD
    public final Object c(AL1 al1, InterfaceC4174fU interfaceC4174fU) {
        C2689Zw c2689Zw;
        if (interfaceC4174fU instanceof C2689Zw) {
            c2689Zw = (C2689Zw) interfaceC4174fU;
            int i = c2689Zw.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2689Zw.U = i - Integer.MIN_VALUE;
            } else {
                c2689Zw = new C2689Zw(this, interfaceC4174fU);
            }
        } else {
            c2689Zw = new C2689Zw(this, interfaceC4174fU);
        }
        Object obj = c2689Zw.S;
        Object obj2 = XU.O;
        int i2 = c2689Zw.U;
        if (i2 == 0) {
            Gg3.i(obj);
            c2689Zw.R = al1;
            c2689Zw.U = 1;
            if (super.c(al1, c2689Zw) == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            al1 = c2689Zw.R;
            Gg3.i(obj);
        }
        if (((C9497zL1) al1).R.u()) {
            return UG2.a;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    @Override // defpackage.AD, defpackage.AbstractC9463zD
    public final AbstractC9463zD d(PU pu, int i, int i2) {
        return new C2961ax(this.S, pu, i, i2);
    }
}
