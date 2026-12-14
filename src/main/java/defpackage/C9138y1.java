package defpackage;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: renamed from: y1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9138y1 implements InterfaceC5485kN0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;

    public /* synthetic */ C9138y1(Object obj, int i) {
        this.O = i;
        this.P = obj;
    }

    @Override // defpackage.InterfaceC5485kN0
    public final void w(InterfaceC6289nN0 interfaceC6289nN0, EnumC3077bN0 enumC3077bN0) {
        Object obj = this.P;
        switch (this.O) {
            case 0:
                ((InterfaceC0139Bi0) obj).k(enumC3077bN0);
                break;
            case 1:
                C3454cm1 c3454cm1 = (C3454cm1) obj;
                c3454cm1.r = enumC3077bN0.a();
                if (c3454cm1.c != null) {
                    for (C1192Ll1 c1192Ll1 : c3454cm1.g) {
                        c1192Ll1.getClass();
                        c1192Ll1.R = enumC3077bN0.a();
                        c1192Ll1.i();
                    }
                }
                break;
            case 2:
                if (enumC3077bN0 == EnumC3077bN0.ON_STOP) {
                    Activity activity = (Activity) obj;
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
            case 3:
                int i = AbstractC1751Qv1.a[enumC3077bN0.ordinal()];
                JB2 jb2 = (JB2) obj;
                if (i == 1) {
                    jb2.a();
                    break;
                } else if (i == 2) {
                    jb2.b();
                    break;
                }
                break;
            case 4:
                U70 u70 = (U70) obj;
                if (enumC3077bN0 == EnumC3077bN0.ON_START) {
                    u70.c = true;
                } else if (enumC3077bN0 == EnumC3077bN0.ON_STOP) {
                    u70.c = false;
                }
                break;
            case 5:
                if (enumC3077bN0 == EnumC3077bN0.ON_RESUME) {
                    ((InterfaceC0035Ai0) ((InterfaceC2232Vl2) obj).getValue()).a();
                }
                break;
            default:
                if (enumC3077bN0 == EnumC3077bN0.ON_RESUME) {
                    C3770dy2 c3770dy2 = C3770dy2.a;
                    AbstractC5030if3.f(C3770dy2.b, null, 0, new C2592Yx2(((Context) obj).getApplicationContext(), null), 3);
                }
                break;
        }
    }
}
