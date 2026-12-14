package androidx.compose.foundation;

import defpackage.AbstractC3172bi3;
import defpackage.C0683Go0;
import defpackage.C1703Qj1;
import defpackage.C4064f4;
import defpackage.C7204qm2;
import defpackage.InterfaceC2598Yz0;
import defpackage.InterfaceC3170bi1;
import defpackage.InterfaceC3292cA0;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final C7204qm2 a = new C7204qm2(C0683Go0.h0);

    public static final InterfaceC3170bi1 a(InterfaceC3170bi1 interfaceC3170bi1, C1703Qj1 c1703Qj1, InterfaceC2598Yz0 interfaceC2598Yz0) {
        if (interfaceC2598Yz0 == null) {
            return interfaceC3170bi1;
        }
        return interfaceC2598Yz0 instanceof InterfaceC3292cA0 ? interfaceC3170bi1.k(new IndicationModifierElement(c1703Qj1, (InterfaceC3292cA0) interfaceC2598Yz0)) : AbstractC3172bi3.a(interfaceC3170bi1, new C4064f4(11, interfaceC2598Yz0, c1703Qj1));
    }
}
