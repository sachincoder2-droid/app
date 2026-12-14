package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class R03 {
    public static final C0675Gm0 a = new C0675Gm0(27);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void a(InterfaceC4174fU interfaceC4174fU) {
        C3120bY c3120bY;
        if (interfaceC4174fU instanceof C3120bY) {
            c3120bY = (C3120bY) interfaceC4174fU;
            int i = c3120bY.S;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3120bY.S = i - Integer.MIN_VALUE;
            } else {
                c3120bY = new C3120bY(interfaceC4174fU);
            }
        } else {
            c3120bY = new C3120bY(interfaceC4174fU);
        }
        Object obj = c3120bY.R;
        XU xu = XU.O;
        int i2 = c3120bY.S;
        if (i2 == 0) {
            Gg3.i(obj);
            c3120bY.S = 1;
            C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(c3120bY));
            c2181Uz.w();
            if (c2181Uz.u() == xu) {
                return;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        throw new C6288nN();
    }

    public static final Object b(long j, InterfaceC4174fU interfaceC4174fU) {
        UG2 ug2 = UG2.a;
        if (j <= 0) {
            return ug2;
        }
        C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(interfaceC4174fU));
        c2181Uz.w();
        if (j < Long.MAX_VALUE) {
            c(c2181Uz.S).w(j, c2181Uz);
        }
        Object objU = c2181Uz.u();
        return objU == XU.O ? objU : ug2;
    }

    public static final InterfaceC2852aY c(PU pu) {
        NU nuN = pu.N(Ki3.S);
        InterfaceC2852aY interfaceC2852aY = nuN instanceof InterfaceC2852aY ? (InterfaceC2852aY) nuN : null;
        return interfaceC2852aY == null ? AbstractC5524kX.a : interfaceC2852aY;
    }

    public static final C8322uy1 d(int i) {
        int i2 = T2.b;
        return new C8322uy1(i);
    }
}
