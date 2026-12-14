package defpackage;

import android.app.NotificationManager;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: aG1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2782aG1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C5730lH1 Q;
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2782aG1(C5730lH1 c5730lH1, String str, int i) {
        super(0);
        this.P = i;
        this.Q = c5730lH1;
        this.R = str;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        NotificationManager notificationManager;
        String str = this.R;
        UG2 ug2 = UG2.a;
        C5730lH1 c5730lH1 = this.Q;
        switch (this.P) {
            case 0:
                C5998mH1 c5998mH1A = (C5998mH1) c5730lH1.d.getValue();
                if (!c5998mH1A.d(str)) {
                    List<C5042ii0> list = c5998mH1A.c;
                    if ((list instanceof Collection) && list.isEmpty()) {
                        c5998mH1A = C5998mH1.a(c5998mH1A, null, null, AbstractC6552oM.d0(new C5042ii0(str, "", true), list), null, null, 27);
                    } else {
                        for (C5042ii0 c5042ii0 : list) {
                            if (!AbstractC2894ag3.b(c5042ii0.a, str) || !c5042ii0.c) {
                            }
                        }
                        c5998mH1A = C5998mH1.a(c5998mH1A, null, null, AbstractC6552oM.d0(new C5042ii0(str, "", true), list), null, null, 27);
                    }
                }
                c5730lH1.M(c5998mH1A, false);
                break;
            case 1:
                C5998mH1 c5998mH1 = (C5998mH1) c5730lH1.d.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : c5998mH1.c) {
                    C5042ii0 c5042ii1 = (C5042ii0) obj;
                    if (!AbstractC2894ag3.b(c5042ii1.a, str) || c5042ii1.c) {
                        arrayList.add(obj);
                    }
                }
                c5730lH1.M(C5998mH1.a(c5998mH1, null, null, arrayList, null, null, 27), false);
                try {
                    Object systemService = c5730lH1.a.getSystemService("notification");
                    notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
                    if (notificationManager != null) {
                        notificationManager.cancel((1048575 & str.hashCode()) + 61200000);
                    }
                } catch (Throwable unused) {
                }
                break;
            case 2:
                C0440Ef1 c0440Ef1 = c5730lH1.y;
                GD0 gd0 = HD0.Q;
                c0440Ef1.e(this.R, SystemClock.elapsedRealtime(), "expired", null);
                try {
                    Object systemService2 = c5730lH1.a.getSystemService("notification");
                    notificationManager = systemService2 instanceof NotificationManager ? (NotificationManager) systemService2 : null;
                    if (notificationManager != null) {
                        notificationManager.cancel((1048575 & str.hashCode()) + 61100000);
                    }
                    break;
                } catch (Throwable unused2) {
                }
                c5730lH1.C();
                break;
            case 3:
                c5730lH1.V.add(str);
                break;
            case 4:
                C0440Ef1 c0440Ef2 = c5730lH1.y;
                c0440Ef2.getClass();
                GD0 gd1 = HD0.Q;
                c0440Ef2.e(this.R, 0L, "cancelled", null);
                c5730lH1.C();
                break;
            case 5:
                FW1 fw1 = (FW1) c5730lH1.h.getValue();
                if (fw1 != null) {
                    FW1 fw1A = AbstractC2894ag3.b(fw1.a, str) ? fw1 : null;
                    if (fw1A != null) {
                        if (!fw1A.k) {
                            fw1A = FW1.a(fw1A, null, 0, null, null, null, false, null, null, 2, null, null, null, null, 33546239);
                        }
                        C2544Yl2 c2544Yl2 = c5730lH1.h;
                        c2544Yl2.getClass();
                        c2544Yl2.j(null, fw1A);
                    }
                }
                break;
            case 6:
                FW1 fw2 = (FW1) c5730lH1.h.getValue();
                if (fw2 != null && AbstractC2894ag3.b(fw2.a, str)) {
                    if (fw2.h == GW1.LOBBY) {
                        c5730lH1.h.i(null);
                        Q50 q50 = Q50.O;
                        C2544Yl2 c2544Yl3 = c5730lH1.j;
                        c2544Yl3.getClass();
                        c2544Yl3.j(null, q50);
                    }
                }
                break;
            case 7:
                C5998mH1 c5998mH1A2 = (C5998mH1) c5730lH1.d.getValue();
                XI1 xi1 = c5998mH1A2.a;
                if (xi1 != null) {
                    c5998mH1A2 = C5998mH1.a(c5998mH1A2, new XI1(xi1.a, str), null, null, null, null, 30);
                }
                c5730lH1.M(c5998mH1A2, false);
                break;
            case 8:
                C5998mH1 c5998mH2 = (C5998mH1) c5730lH1.d.getValue();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : c5998mH2.b) {
                    if (!AbstractC2894ag3.b(((C3971ei0) obj2).a, str)) {
                        arrayList2.add(obj2);
                    }
                }
                c5730lH1.M(C5998mH1.a(c5998mH2, null, arrayList2, null, null, null, 29), false);
                break;
            default:
                C5998mH1 c5998mH3 = (C5998mH1) c5730lH1.d.getValue();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : c5998mH3.d) {
                    if (!AbstractC2894ag3.b(((XI1) obj3).a, str)) {
                        arrayList3.add(obj3);
                    }
                }
                c5730lH1.M(C5998mH1.a(c5998mH3, null, null, null, arrayList3, null, 23), false);
                break;
        }
        return ug2;
        return ug2;
    }
}
