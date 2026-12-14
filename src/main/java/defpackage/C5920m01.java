package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* JADX INFO: renamed from: m01, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5920m01 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ EnumC1798Rh0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5920m01(Context context, EnumC1798Rh0 enumC1798Rh0, int i) {
        super(0);
        this.P = i;
        this.Q = context;
        this.R = enumC1798Rh0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        Context context = this.Q;
        EnumC1798Rh0 enumC1798Rh0 = this.R;
        switch (this.P) {
            case 0:
                C3639dU c3639dU = AbstractC1698Qi0.a;
                AbstractC1698Qi0.b(context, "BLOCK buy kind=" + enumC1798Rh0);
                AbstractC1698Qi0.a(context);
                AbstractC3702dh3.b(context, WM0.y);
                return ug2;
            default:
                C3639dU c3639dU2 = AbstractC1698Qi0.a;
                AbstractC1698Qi0.b(context, "BLOCK enter_key kind=" + enumC1798Rh0);
                C2544Yl2 c2544Yl2 = MayaForegroundService.q7;
                C9401z0 c9401z0 = (C9401z0) c2544Yl2.getValue();
                char c = C0.a;
                switch (c9401z0.a.ordinal()) {
                    case 1:
                    case 2:
                        c2544Yl2.h(c9401z0, C9401z0.d);
                        C2544Yl2 c2544Yl3 = MayaForegroundService.t7;
                        Boolean bool = Boolean.TRUE;
                        c2544Yl3.getClass();
                        c2544Yl3.j(null, bool);
                        File file = AbstractC3806e6.a;
                        AbstractC3806e6.c("ACCESS block stepped aside for key entry kind=" + c9401z0.a);
                    case 0:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        return ug2;
                    default:
                        throw new C6288nN();
                }
                break;
        }
    }
}
