package defpackage;

import android.app.Activity;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: ot1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6695ot1 implements InterfaceC7258r00 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ C6695ot1(Object obj, InterfaceC5485kN0 interfaceC5485kN0, Object obj2, Object obj3, int i) {
        this.a = i;
        this.c = obj;
        this.b = interfaceC5485kN0;
        this.d = obj2;
        this.e = obj3;
    }

    @Override // defpackage.InterfaceC7258r00
    public final void a() {
        switch (this.a) {
            case 0:
                ((InterfaceC6289nN0) this.c).f().f((InterfaceC5485kN0) this.b);
                if (!((boolean[]) this.d)[0]) {
                    Activity activity = (Activity) this.e;
                    if (activity == null || !activity.isChangingConfigurations()) {
                        C2544Yl2 c2544Yl2 = C9106xt1.a;
                        C9106xt1.o++;
                        C9106xt1.k.removeCallbacksAndMessages(null);
                        C9106xt1.l.clear();
                        C9106xt1.n = null;
                        C9106xt1.i();
                        C9106xt1.e();
                    }
                }
                break;
            case 1:
                ((C6825pN0) this.c).f((InterfaceC5485kN0) this.b);
                ((JB2) this.d).b();
                C1647Pv1 c1647Pv1 = (C1647Pv1) this.e;
                c1647Pv1.a = 0.0f;
                c1647Pv1.b = 0.0f;
                break;
            default:
                C6170mw0 c6170mw0 = (C6170mw0) this.c;
                c6170mw0.C();
                try {
                    C6014mL1 c6014mL1 = (C6014mL1) ((C5766lQ1) this.d).O;
                    if (c6014mL1 != null) {
                        c6014mL1.d((HK1) this.e, c6170mw0);
                    }
                    break;
                } catch (Throwable unused) {
                }
                ((ExecutorService) this.b).shutdown();
                break;
        }
    }

    public C6695ot1(C6170mw0 c6170mw0, C7526s00 c7526s00, ExecutorService executorService, C5766lQ1 c5766lQ1, HK1 hk1) {
        this.a = 2;
        this.c = c6170mw0;
        this.b = executorService;
        this.d = c5766lQ1;
        this.e = hk1;
    }
}
