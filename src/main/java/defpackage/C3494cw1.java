package defpackage;

import android.graphics.Outline;

/* JADX INFO: renamed from: cw1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3494cw1 {
    public static final C3494cw1 a = new C3494cw1();

    public final void a(Outline outline, InterfaceC0620Fy1 interfaceC0620Fy1) {
        if (!(interfaceC0620Fy1 instanceof C1461Ob)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        outline.setPath(((C1461Ob) interfaceC0620Fy1).a);
    }
}
