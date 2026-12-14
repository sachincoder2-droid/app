package androidx.compose.ui.layout;

import defpackage.C8680wI0;
import defpackage.InterfaceC0139Bi0;
import defpackage.InterfaceC0659Gi0;
import defpackage.InterfaceC2299Wc1;
import defpackage.InterfaceC3170bi1;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final Object a(InterfaceC2299Wc1 interfaceC2299Wc1) {
        Object objI = interfaceC2299Wc1.i();
        C8680wI0 c8680wI0 = objI instanceof C8680wI0 ? (C8680wI0) objI : null;
        if (c8680wI0 != null) {
            return c8680wI0.b0;
        }
        return null;
    }

    public static final InterfaceC3170bi1 b(InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0659Gi0 interfaceC0659Gi0) {
        return interfaceC3170bi1.k(new LayoutElement(interfaceC0659Gi0));
    }

    public static final InterfaceC3170bi1 c(InterfaceC3170bi1 interfaceC3170bi1, Object obj) {
        return interfaceC3170bi1.k(new LayoutIdElement(obj));
    }

    public static final InterfaceC3170bi1 d(InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0139Bi0 interfaceC0139Bi0) {
        return interfaceC3170bi1.k(new OnGloballyPositionedElement(interfaceC0139Bi0));
    }

    public static final InterfaceC3170bi1 e(InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0139Bi0 interfaceC0139Bi0) {
        return interfaceC3170bi1.k(new OnSizeChangedModifier(interfaceC0139Bi0));
    }
}
