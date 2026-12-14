package androidx.compose.ui.draw;

import defpackage.AbstractC5375jy1;
import defpackage.C0482Eq;
import defpackage.C8289uq0;
import defpackage.InterfaceC0139Bi0;
import defpackage.InterfaceC3170bi1;
import defpackage.InterfaceC6312nT;
import defpackage.X8;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final InterfaceC3170bi1 a(InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0139Bi0 interfaceC0139Bi0) {
        return interfaceC3170bi1.k(new DrawBehindElement(interfaceC0139Bi0));
    }

    public static final InterfaceC3170bi1 b(InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0139Bi0 interfaceC0139Bi0) {
        return interfaceC3170bi1.k(new DrawWithCacheElement(interfaceC0139Bi0));
    }

    public static final InterfaceC3170bi1 c(InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0139Bi0 interfaceC0139Bi0) {
        return interfaceC3170bi1.k(new DrawWithContentElement(interfaceC0139Bi0));
    }

    public static InterfaceC3170bi1 d(InterfaceC3170bi1 interfaceC3170bi1, AbstractC5375jy1 abstractC5375jy1, X8 x8, InterfaceC6312nT interfaceC6312nT, float f, C0482Eq c0482Eq, int i) {
        if ((i & 4) != 0) {
            x8 = C8289uq0.S;
        }
        X8 x9 = x8;
        if ((i & 16) != 0) {
            f = 1.0f;
        }
        return interfaceC3170bi1.k(new PainterElement(abstractC5375jy1, true, x9, interfaceC6312nT, f, c0482Eq));
    }
}
