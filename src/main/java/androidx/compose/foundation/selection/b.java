package androidx.compose.foundation.selection;

import androidx.compose.foundation.d;
import defpackage.AbstractC3172bi3;
import defpackage.C1703Qj1;
import defpackage.C2527Yh1;
import defpackage.C6058mW1;
import defpackage.EnumC2767aC2;
import defpackage.InterfaceC0035Ai0;
import defpackage.InterfaceC0139Bi0;
import defpackage.InterfaceC2598Yz0;
import defpackage.InterfaceC3170bi1;
import defpackage.InterfaceC3292cA0;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final InterfaceC3170bi1 a(InterfaceC3170bi1 interfaceC3170bi1, boolean z, C1703Qj1 c1703Qj1, InterfaceC2598Yz0 interfaceC2598Yz0, boolean z2, C6058mW1 c6058mW1, InterfaceC0035Ai0 interfaceC0035Ai0) {
        InterfaceC3170bi1 interfaceC3170bi1K;
        if (interfaceC2598Yz0 instanceof InterfaceC3292cA0) {
            interfaceC3170bi1K = new SelectableElement(z, c1703Qj1, (InterfaceC3292cA0) interfaceC2598Yz0, z2, c6058mW1, interfaceC0035Ai0);
        } else if (interfaceC2598Yz0 == null) {
            interfaceC3170bi1K = new SelectableElement(z, c1703Qj1, null, z2, c6058mW1, interfaceC0035Ai0);
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            interfaceC3170bi1K = c1703Qj1 != null ? d.a(c2527Yh1, c1703Qj1, interfaceC2598Yz0).k(new SelectableElement(z, c1703Qj1, null, z2, c6058mW1, interfaceC0035Ai0)) : AbstractC3172bi3.a(c2527Yh1, new a(interfaceC2598Yz0, z, z2, c6058mW1, interfaceC0035Ai0));
        }
        return interfaceC3170bi1.k(interfaceC3170bi1K);
    }

    public static final InterfaceC3170bi1 b(InterfaceC3170bi1 interfaceC3170bi1, boolean z, C1703Qj1 c1703Qj1, boolean z2, C6058mW1 c6058mW1, InterfaceC0139Bi0 interfaceC0139Bi0) {
        return interfaceC3170bi1.k(new ToggleableElement(z, c1703Qj1, z2, c6058mW1, interfaceC0139Bi0));
    }

    public static final InterfaceC3170bi1 c(EnumC2767aC2 enumC2767aC2, C1703Qj1 c1703Qj1, InterfaceC2598Yz0 interfaceC2598Yz0, boolean z, C6058mW1 c6058mW1, InterfaceC0035Ai0 interfaceC0035Ai0) {
        if (interfaceC2598Yz0 instanceof InterfaceC3292cA0) {
            return new TriStateToggleableElement(enumC2767aC2, c1703Qj1, (InterfaceC3292cA0) interfaceC2598Yz0, z, c6058mW1, interfaceC0035Ai0);
        }
        if (interfaceC2598Yz0 == null) {
            return new TriStateToggleableElement(enumC2767aC2, c1703Qj1, null, z, c6058mW1, interfaceC0035Ai0);
        }
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        return c1703Qj1 != null ? d.a(c2527Yh1, c1703Qj1, interfaceC2598Yz0).k(new TriStateToggleableElement(enumC2767aC2, c1703Qj1, null, z, c6058mW1, interfaceC0035Ai0)) : AbstractC3172bi3.a(c2527Yh1, new c(interfaceC2598Yz0, enumC2767aC2, z, c6058mW1, interfaceC0035Ai0));
    }
}
