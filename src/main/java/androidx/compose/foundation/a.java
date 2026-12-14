package androidx.compose.foundation;

import defpackage.AbstractC3172bi3;
import defpackage.AbstractC5416k63;
import defpackage.AbstractC9449z92;
import defpackage.C1703Qj1;
import defpackage.C2527Yh1;
import defpackage.C6058mW1;
import defpackage.C6484o6;
import defpackage.E92;
import defpackage.InterfaceC0035Ai0;
import defpackage.InterfaceC2598Yz0;
import defpackage.InterfaceC3170bi1;
import defpackage.InterfaceC3292cA0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static InterfaceC3170bi1 a(InterfaceC3170bi1 interfaceC3170bi1, AbstractC9449z92 abstractC9449z92, E92 e92, int i) {
        if ((i & 2) != 0) {
            e92 = AbstractC5416k63.a;
        }
        return interfaceC3170bi1.k(new BackgroundElement(0L, abstractC9449z92, 1.0f, e92, 1));
    }

    public static final InterfaceC3170bi1 b(InterfaceC3170bi1 interfaceC3170bi1, long j, E92 e92) {
        return interfaceC3170bi1.k(new BackgroundElement(j, null, 1.0f, e92, 2));
    }

    public static final InterfaceC3170bi1 c(InterfaceC3170bi1 interfaceC3170bi1, C1703Qj1 c1703Qj1, InterfaceC2598Yz0 interfaceC2598Yz0, boolean z, String str, C6058mW1 c6058mW1, InterfaceC0035Ai0 interfaceC0035Ai0) {
        InterfaceC3170bi1 interfaceC3170bi1K;
        if (interfaceC2598Yz0 instanceof InterfaceC3292cA0) {
            interfaceC3170bi1K = new ClickableElement(c1703Qj1, (InterfaceC3292cA0) interfaceC2598Yz0, z, str, c6058mW1, interfaceC0035Ai0);
        } else if (interfaceC2598Yz0 == null) {
            interfaceC3170bi1K = new ClickableElement(c1703Qj1, null, z, str, c6058mW1, interfaceC0035Ai0);
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            interfaceC3170bi1K = c1703Qj1 != null ? d.a(c2527Yh1, c1703Qj1, interfaceC2598Yz0).k(new ClickableElement(c1703Qj1, null, z, str, c6058mW1, interfaceC0035Ai0)) : AbstractC3172bi3.a(c2527Yh1, new b(interfaceC2598Yz0, z, str, c6058mW1, interfaceC0035Ai0));
        }
        return interfaceC3170bi1.k(interfaceC3170bi1K);
    }

    public static /* synthetic */ InterfaceC3170bi1 d(InterfaceC3170bi1 interfaceC3170bi1, C1703Qj1 c1703Qj1, InterfaceC2598Yz0 interfaceC2598Yz0, boolean z, String str, C6058mW1 c6058mW1, InterfaceC0035Ai0 interfaceC0035Ai0, int i) {
        if ((i & 4) != 0) {
            z = true;
        }
        return c(interfaceC3170bi1, c1703Qj1, interfaceC2598Yz0, z, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : c6058mW1, interfaceC0035Ai0);
    }

    public static InterfaceC3170bi1 e(InterfaceC3170bi1 interfaceC3170bi1, boolean z, String str, C6058mW1 c6058mW1, InterfaceC0035Ai0 interfaceC0035Ai0, int i) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            c6058mW1 = null;
        }
        return AbstractC3172bi3.a(interfaceC3170bi1, new C6484o6(z, str, c6058mW1, interfaceC0035Ai0));
    }

    public static InterfaceC3170bi1 f(InterfaceC3170bi1 interfaceC3170bi1, C1703Qj1 c1703Qj1, InterfaceC0035Ai0 interfaceC0035Ai0) {
        return interfaceC3170bi1.k(new CombinedClickableElement(c1703Qj1, true, null, null, interfaceC0035Ai0, null, null, null));
    }

    public static InterfaceC3170bi1 g(InterfaceC3170bi1 interfaceC3170bi1, C1703Qj1 c1703Qj1) {
        return interfaceC3170bi1.k(new HoverableElement(c1703Qj1));
    }
}
