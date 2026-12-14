package defpackage;

import android.app.NotificationManager;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class JG1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Long T;
    public final /* synthetic */ C5730lH1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JG1(Long l, C5730lH1 c5730lH1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = l;
        this.U = c5730lH1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((JG1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new JG1(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String str;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            long jLongValue = this.T.longValue() + 50;
            this.S = 1;
            if (R03.b(jLongValue, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C5730lH1 c5730lH1 = this.U;
        C0440Ef1 c0440Ef1 = c5730lH1.y;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        c0440Ef1.getClass();
        ArrayList<ED0> arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = c0440Ef1.a;
        for (Map.Entry entry : AbstractC6552oM.q0(linkedHashMap.entrySet())) {
            String str2 = (String) entry.getKey();
            ED0 ed0 = (ED0) entry.getValue();
            boolean z = ed0.f.P;
            long j = ed0.i;
            if (!z) {
                if (ed0.c) {
                    j += 5000;
                }
                if (jElapsedRealtime >= j) {
                    ED0 ed0A = ED0.a(ed0, null, null, false, null, null, HD0.W, null, 0L, 0L, null, 991);
                    linkedHashMap.put(str2, ed0A);
                    arrayList.add(ed0A);
                }
            } else if (jElapsedRealtime - j > 600000) {
                linkedHashMap.remove(str2);
            }
        }
        for (ED0 ed1 : arrayList) {
            if (!ed1.c && (str = ed1.b) != null) {
                try {
                    Object systemService = c5730lH1.a.getSystemService("notification");
                    NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
                    if (notificationManager != null) {
                        notificationManager.cancel((str.hashCode() & 1048575) + 61100000);
                    }
                } catch (Throwable unused) {
                }
            }
        }
        c5730lH1.C();
        return UG2.a;
    }
}
