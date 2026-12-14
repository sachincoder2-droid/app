package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: renamed from: wq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8826wq1 implements OnBackAnimationCallback {
    public final /* synthetic */ InterfaceC0139Bi0 a;
    public final /* synthetic */ InterfaceC0139Bi0 b;
    public final /* synthetic */ InterfaceC0035Ai0 c;
    public final /* synthetic */ InterfaceC0035Ai0 d;

    public C8826wq1(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1) {
        this.a = interfaceC0139Bi0;
        this.b = interfaceC0139Bi1;
        this.c = interfaceC0035Ai0;
        this.d = interfaceC0035Ai1;
    }

    public final void onBackCancelled() {
        this.d.a();
    }

    public final void onBackInvoked() {
        this.c.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        this.b.k(new C4799ho(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        this.a.k(new C4799ho(backEvent));
    }
}
