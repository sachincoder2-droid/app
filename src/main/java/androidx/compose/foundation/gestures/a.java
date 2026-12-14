package androidx.compose.foundation.gestures;

import defpackage.C1703Qj1;
import defpackage.C1935Sp1;
import defpackage.C2714a12;
import defpackage.C2982b12;
import defpackage.C3249c12;
import defpackage.C3777e00;
import defpackage.C4964iQ1;
import defpackage.C6060mX;
import defpackage.C9141y12;
import defpackage.EnumC1855Rv1;
import defpackage.EnumC8802wk1;
import defpackage.Gg3;
import defpackage.InterfaceC0820Hw1;
import defpackage.InterfaceC1425Ns;
import defpackage.InterfaceC3170bi1;
import defpackage.InterfaceC4174fU;
import defpackage.InterfaceC6462o12;
import defpackage.XU;
import defpackage.Z02;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final Z02 a = new Z02();
    public static final C3777e00 b = new C3777e00(1);
    public static final C2714a12 c = new C2714a12();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(C9141y12 c9141y12, long j, InterfaceC4174fU interfaceC4174fU) {
        C2982b12 c2982b12;
        C4964iQ1 c4964iQ1;
        if (interfaceC4174fU instanceof C2982b12) {
            c2982b12 = (C2982b12) interfaceC4174fU;
            int i = c2982b12.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2982b12.U = i - Integer.MIN_VALUE;
            } else {
                c2982b12 = new C2982b12(interfaceC4174fU);
            }
        } else {
            c2982b12 = new C2982b12(interfaceC4174fU);
        }
        Object obj = c2982b12.T;
        XU xu = XU.O;
        int i2 = c2982b12.U;
        if (i2 == 0) {
            Gg3.i(obj);
            c4964iQ1 = new C4964iQ1();
            EnumC8802wk1 enumC8802wk1 = EnumC8802wk1.O;
            C3249c12 c3249c12 = new C3249c12(c9141y12, j, c4964iQ1, null);
            c2982b12.R = c9141y12;
            c2982b12.S = c4964iQ1;
            c2982b12.U = 1;
            if (c9141y12.e(enumC8802wk1, c3249c12, c2982b12) == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C4964iQ1 c4964iQ2 = c2982b12.S;
            C9141y12 c9141y13 = c2982b12.R;
            Gg3.i(obj);
            c4964iQ1 = c4964iQ2;
            c9141y12 = c9141y13;
        }
        return new C1935Sp1(c9141y12.g(c4964iQ1.O));
    }

    public static final InterfaceC3170bi1 b(InterfaceC3170bi1 interfaceC3170bi1, InterfaceC6462o12 interfaceC6462o12, EnumC1855Rv1 enumC1855Rv1, InterfaceC0820Hw1 interfaceC0820Hw1, boolean z, boolean z2, C6060mX c6060mX, C1703Qj1 c1703Qj1, InterfaceC1425Ns interfaceC1425Ns) {
        return interfaceC3170bi1.k(new ScrollableElement(interfaceC1425Ns, c6060mX, c1703Qj1, enumC1855Rv1, interfaceC0820Hw1, interfaceC6462o12, z, z2));
    }
}
