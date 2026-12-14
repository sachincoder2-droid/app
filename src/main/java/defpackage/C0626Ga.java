package defpackage;

import android.view.PointerIcon;
import android.view.View;

/* JADX INFO: renamed from: Ga, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0626Ga {
    public static final C0626Ga a = new C0626Ga();

    public final void a(View view, InterfaceC8685wJ1 interfaceC8685wJ1) {
        PointerIcon systemIcon = interfaceC8685wJ1 instanceof C2293Wb ? PointerIcon.getSystemIcon(view.getContext(), ((C2293Wb) interfaceC8685wJ1).b) : PointerIcon.getSystemIcon(view.getContext(), 1000);
        if (AbstractC2894ag3.b(view.getPointerIcon(), systemIcon)) {
            return;
        }
        view.setPointerIcon(systemIcon);
    }
}
