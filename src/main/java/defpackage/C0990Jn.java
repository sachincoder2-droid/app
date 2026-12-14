package defpackage;

/* JADX INFO: renamed from: Jn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0990Jn implements InterfaceC2631Zh1 {
    public boolean b;
    public C9277yX1 c;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(InterfaceC4174fU interfaceC4174fU) {
        C0886In c0886In;
        InterfaceC4174fU interfaceC4174fU2;
        if (interfaceC4174fU instanceof C0886In) {
            c0886In = (C0886In) interfaceC4174fU;
            int i = c0886In.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0886In.U = i - Integer.MIN_VALUE;
            } else {
                c0886In = new C0886In(this, interfaceC4174fU);
            }
        } else {
            c0886In = new C0886In(this, interfaceC4174fU);
        }
        Object obj = c0886In.S;
        XU xu = XU.O;
        int i2 = c0886In.U;
        UG2 ug2 = UG2.a;
        if (i2 == 0) {
            Gg3.i(obj);
            if (!this.b) {
                C9277yX1 c9277yX1 = this.c;
                c0886In.getClass();
                c0886In.R = c9277yX1;
                c0886In.U = 1;
                C9277yX1 c9277yX2 = new C9277yX1(AbstractC3162bg3.d(c0886In));
                this.c = c9277yX2;
                if (c9277yX2.a() == xu) {
                    return xu;
                }
                interfaceC4174fU2 = c9277yX1;
            }
            return ug2;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC4174fU2 = c0886In.R;
        Gg3.i(obj);
        if (interfaceC4174fU2 != null) {
            interfaceC4174fU2.l(ug2);
        }
        return ug2;
    }
}
