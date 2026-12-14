package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Collections;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: s81, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7567s81 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ C5498kQ1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7567s81(MayaForegroundService mayaForegroundService, C5498kQ1 c5498kQ1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
        this.T = c5498kQ1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7567s81) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7567s81(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        ExecutorService executorService = HC0.a;
        long j = this.T.O;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Context applicationContext = this.S.getApplicationContext();
        try {
            C4561gv1.g.g(applicationContext).a(new C3223bv1(jCurrentTimeMillis, "intimacy", "SAFETY_HOLD", Boolean.TRUE, Collections.singletonMap("since", String.valueOf(j)), 16));
        } catch (Throwable unused) {
        }
        boolean z = false;
        try {
            nu1 = applicationContext.getSharedPreferences("maya_intimacy", 0);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        SharedPreferences sharedPreferences = (SharedPreferences) nu1;
        if (sharedPreferences == null) {
            z = true;
        } else {
            long j2 = sharedPreferences.getLong("hold_reminded_at", 0L);
            if (j2 <= 0 || jCurrentTimeMillis < j2 || jCurrentTimeMillis - j2 >= 72000000) {
                try {
                    sharedPreferences.edit().putLong("hold_reminded_at", jCurrentTimeMillis).apply();
                } catch (Throwable unused2) {
                }
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }
}
