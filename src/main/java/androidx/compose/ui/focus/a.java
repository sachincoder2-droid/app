package androidx.compose.ui.focus;

import defpackage.C0335Df0;
import defpackage.InterfaceC0139Bi0;
import defpackage.InterfaceC3170bi1;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final InterfaceC3170bi1 a(InterfaceC3170bi1 interfaceC3170bi1, C0335Df0 c0335Df0) {
        return interfaceC3170bi1.k(new FocusRequesterElement(c0335Df0));
    }

    public static final InterfaceC3170bi1 b(InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0139Bi0 interfaceC0139Bi0) {
        return interfaceC3170bi1.k(new FocusChangedElement(interfaceC0139Bi0));
    }
}
