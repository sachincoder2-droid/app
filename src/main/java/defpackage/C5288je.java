package defpackage;

import android.window.OnBackInvokedCallback;

/* JADX INFO: renamed from: je, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5288je implements OnBackInvokedCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C5288je(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onBackInvoked() {
        switch (this.a) {
            case 0:
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.b;
                if (interfaceC0035Ai0 != null) {
                    interfaceC0035Ai0.a();
                }
                break;
            case 1:
                ((InterfaceC0035Ai0) this.b).a();
                break;
            case 2:
                ((InterfaceC0035Ai0) this.b).a();
                break;
            default:
                ((Runnable) this.b).run();
                break;
        }
    }
}
