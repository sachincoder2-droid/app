package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: renamed from: sh1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7716sh1 implements OnBackAnimationCallback {
    public final /* synthetic */ WU a;
    public final /* synthetic */ C2505Yc b;
    public final /* synthetic */ InterfaceC0035Ai0 c;

    public C7716sh1(InterfaceC0035Ai0 interfaceC0035Ai0, C2505Yc c2505Yc, WU wu) {
        this.a = wu;
        this.b = c2505Yc;
        this.c = interfaceC0035Ai0;
    }

    public final void onBackCancelled() {
        AbstractC5030if3.f(this.a, null, 0, new C6913ph1(this.b, null), 3);
    }

    public final void onBackInvoked() {
        this.c.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        AbstractC5030if3.f(this.a, null, 0, new C7181qh1(this.b, backEvent, null), 3);
    }

    public final void onBackStarted(BackEvent backEvent) {
        AbstractC5030if3.f(this.a, null, 0, new C7448rh1(this.b, backEvent, null), 3);
    }
}
