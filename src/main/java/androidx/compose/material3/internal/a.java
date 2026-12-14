package androidx.compose.material3.internal;

import defpackage.AbstractC8746wY2;
import defpackage.C6499o9;
import defpackage.C7570s9;
import defpackage.C7838t9;
import defpackage.C8910x9;
import defpackage.C9274yW2;
import defpackage.EnumC8802wk1;
import defpackage.Gg3;
import defpackage.InterfaceC0035Ai0;
import defpackage.InterfaceC0555Fi0;
import defpackage.InterfaceC3170bi1;
import defpackage.InterfaceC4174fU;
import defpackage.UG2;
import defpackage.XU;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        C7838t9 c7838t9;
        if (interfaceC4174fU instanceof C7838t9) {
            c7838t9 = (C7838t9) interfaceC4174fU;
            int i = c7838t9.S;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7838t9.S = i - Integer.MIN_VALUE;
            } else {
                c7838t9 = new C7838t9(interfaceC4174fU);
            }
        } else {
            c7838t9 = new C7838t9(interfaceC4174fU);
        }
        Object obj = c7838t9.R;
        XU xu = XU.O;
        int i2 = c7838t9.S;
        try {
            if (i2 == 0) {
                Gg3.i(obj);
                C8910x9 c8910x9 = new C8910x9(interfaceC0035Ai0, interfaceC0555Fi0, null);
                c7838t9.S = 1;
                if (AbstractC8746wY2.h(c8910x9, c7838t9) == xu) {
                    return xu;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        } catch (C6499o9 unused) {
        }
        return UG2.a;
    }

    public static final Object b(C9274yW2 c9274yW2, Object obj, float f, InterfaceC4174fU interfaceC4174fU) {
        Object objB = c9274yW2.b(obj, EnumC8802wk1.O, new C7570s9(c9274yW2, f, null), interfaceC4174fU);
        return objB == XU.O ? objB : UG2.a;
    }

    public static final InterfaceC3170bi1 c(InterfaceC3170bi1 interfaceC3170bi1, C9274yW2 c9274yW2, InterfaceC0555Fi0 interfaceC0555Fi0) {
        return interfaceC3170bi1.k(new DraggableAnchorsElement(c9274yW2, interfaceC0555Fi0));
    }
}
