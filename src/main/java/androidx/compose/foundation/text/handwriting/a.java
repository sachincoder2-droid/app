package androidx.compose.foundation.text.handwriting;

import defpackage.AbstractC0161Bn2;
import defpackage.C2527Yh1;
import defpackage.InterfaceC0035Ai0;
import defpackage.InterfaceC3170bi1;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final float a = 40;
    public static final float b = 10;

    public static final InterfaceC3170bi1 a(boolean z, InterfaceC0035Ai0 interfaceC0035Ai0) {
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        return (z && AbstractC0161Bn2.a) ? androidx.compose.foundation.layout.a.n(new StylusHandwritingElementWithNegativePadding(interfaceC0035Ai0), b, a) : c2527Yh1;
    }
}
