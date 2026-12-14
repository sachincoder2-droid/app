package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: Yb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2501Yb implements InterfaceC7258r00 {
    public final /* synthetic */ int a;

    public /* synthetic */ C2501Yb(int i) {
        this.a = i;
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }

    private final void e() {
    }

    private final void f() {
    }

    @Override // defpackage.InterfaceC7258r00
    public final void a() {
        C5109iz c5109iz;
        C6334nY1 c6334nY1;
        switch (this.a) {
            case 0:
                return;
            case 1:
                AbstractC3167bh3.a = null;
                return;
            case 2:
            case 3:
            case 4:
                return;
            case 5:
                GD0 gd0 = MayaForegroundService.T5;
                MayaForegroundService.G6 = false;
                C2544Yl2 c2544Yl2 = MayaForegroundService.B6;
                Boolean bool = Boolean.FALSE;
                c2544Yl2.getClass();
                c2544Yl2.j(null, bool);
                MayaForegroundService mayaForegroundService = MayaForegroundService.z6;
                if (mayaForegroundService != null && (c6334nY1 = mayaForegroundService.j5) != null) {
                    synchronized (c6334nY1) {
                        c6334nY1.a = Long.MIN_VALUE;
                        c6334nY1.e = null;
                        c6334nY1.i = null;
                    }
                }
                MayaForegroundService mayaForegroundService2 = MayaForegroundService.z6;
                if (mayaForegroundService2 != null && (c5109iz = mayaForegroundService2.T) != null) {
                    c5109iz.o = null;
                    HK1 hk1 = c5109iz.i;
                    if (hk1 != null) {
                        hk1.E(null);
                    }
                }
                MayaForegroundService mayaForegroundService3 = MayaForegroundService.z6;
                if (mayaForegroundService3 != null) {
                    mayaForegroundService3.q3();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
