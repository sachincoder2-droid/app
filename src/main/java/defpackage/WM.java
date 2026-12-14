package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class WM implements InterfaceC4085f80 {
    public static final /* synthetic */ int T = 0;
    public final Context O;
    public final HashMap P = new HashMap();
    public final Object Q = new Object();
    public final C7781sx0 R;
    public final NY S;

    static {
        Ki3.U("CommandHandler");
    }

    public WM(Context context, C7781sx0 c7781sx0, NY ny) {
        this.O = context;
        this.R = c7781sx0;
        this.S = ny;
    }

    public static C3382cW2 b(Intent intent) {
        return new C3382cW2(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    public static void c(Intent intent, C3382cW2 c3382cW2) {
        intent.putExtra("KEY_WORKSPEC_ID", c3382cW2.a);
        intent.putExtra("KEY_WORKSPEC_GENERATION", c3382cW2.b);
    }

    public final void a(Intent intent, int i, C4546gr2 c4546gr2) {
        List<C1504Ol2> listI;
        int i2 = 2;
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            Ki3 ki3W = Ki3.w();
            Objects.toString(intent);
            ki3W.getClass();
            C6040mS c6040mS = new C6040mS(this.O, this.R, i, c4546gr2);
            ArrayList<C9006xW2> arrayListK = c4546gr2.S.j.u().k();
            int i3 = AbstractC3898eS.a;
            Iterator it = arrayListK.iterator();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            while (it.hasNext()) {
                C5504kS c5504kS = ((C9006xW2) it.next()).j;
                z |= c5504kS.d;
                z2 |= c5504kS.b;
                z3 |= c5504kS.e;
                z4 |= c5504kS.a != 1;
                if (z && z2 && z3 && z4) {
                    break;
                }
            }
            int i4 = ConstraintProxyUpdateReceiver.a;
            Intent intent2 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
            Context context = c6040mS.a;
            intent2.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
            intent2.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z2).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z3).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z4);
            context.sendBroadcast(intent2);
            ArrayList<C9006xW2> arrayList = new ArrayList(arrayListK.size());
            c6040mS.b.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (C9006xW2 c9006xW2 : arrayListK) {
                if (jCurrentTimeMillis >= c9006xW2.a() && (!c9006xW2.b() || c6040mS.d.f(c9006xW2))) {
                    arrayList.add(c9006xW2);
                }
            }
            for (C9006xW2 c9006xW3 : arrayList) {
                String str = c9006xW3.a;
                C3382cW2 c3382cW2D = Mg3.d(c9006xW3);
                Intent intent3 = new Intent(context, (Class<?>) SystemAlarmService.class);
                intent3.setAction("ACTION_DELAY_MET");
                c(intent3, c3382cW2D);
                Ki3.w().getClass();
                c4546gr2.P.d.execute(new RunnableC7704sf(c4546gr2, intent3, c6040mS.c, i2));
            }
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            Ki3 ki3W2 = Ki3.w();
            Objects.toString(intent);
            ki3W2.getClass();
            c4546gr2.S.p();
            return;
        }
        Bundle extras = intent.getExtras();
        String[] strArr = {"KEY_WORKSPEC_ID"};
        if (extras == null || extras.isEmpty() || extras.get(strArr[0]) == null) {
            Ki3.w().getClass();
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            C3382cW2 c3382cW2B = b(intent);
            Ki3 ki3W3 = Ki3.w();
            c3382cW2B.toString();
            ki3W3.getClass();
            WorkDatabase workDatabase = c4546gr2.S.j;
            workDatabase.c();
            try {
                C9006xW2 c9006xW2O = workDatabase.u().o(c3382cW2B.a);
                if (c9006xW2O == null) {
                    Ki3 ki3W4 = Ki3.w();
                    c3382cW2B.toString();
                    ki3W4.getClass();
                } else if (AbstractC8442vP2.a(c9006xW2O.b)) {
                    Ki3 ki3W5 = Ki3.w();
                    c3382cW2B.toString();
                    ki3W5.getClass();
                } else {
                    long jA = c9006xW2O.a();
                    boolean zB = c9006xW2O.b();
                    Context context2 = this.O;
                    if (zB) {
                        Ki3 ki3W6 = Ki3.w();
                        c3382cW2B.toString();
                        ki3W6.getClass();
                        D8.b(context2, workDatabase, c3382cW2B, jA);
                        Intent intent4 = new Intent(context2, (Class<?>) SystemAlarmService.class);
                        intent4.setAction("ACTION_CONSTRAINTS_CHANGED");
                        c4546gr2.P.d.execute(new RunnableC7704sf(c4546gr2, intent4, i, i2));
                    } else {
                        Ki3 ki3W7 = Ki3.w();
                        c3382cW2B.toString();
                        ki3W7.getClass();
                        D8.b(context2, workDatabase, c3382cW2B, jA);
                    }
                    workDatabase.p();
                }
                return;
            } finally {
                workDatabase.k();
            }
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            synchronized (this.Q) {
                try {
                    C3382cW2 c3382cW2B2 = b(intent);
                    Ki3 ki3W8 = Ki3.w();
                    c3382cW2B2.toString();
                    ki3W8.getClass();
                    if (this.P.containsKey(c3382cW2B2)) {
                        Ki3 ki3W9 = Ki3.w();
                        c3382cW2B2.toString();
                        ki3W9.getClass();
                    } else {
                        C3655dY c3655dY = new C3655dY(this.O, i, c4546gr2, this.S.L(c3382cW2B2));
                        this.P.put(c3382cW2B2, c3655dY);
                        c3655dY.e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (!"ACTION_STOP_WORK".equals(action)) {
            if (!"ACTION_EXECUTION_COMPLETED".equals(action)) {
                Ki3 ki3W10 = Ki3.w();
                intent.toString();
                ki3W10.getClass();
                return;
            } else {
                C3382cW2 c3382cW2B3 = b(intent);
                boolean z5 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
                Ki3 ki3W11 = Ki3.w();
                intent.toString();
                ki3W11.getClass();
                d(c3382cW2B3, z5);
                return;
            }
        }
        Bundle extras2 = intent.getExtras();
        String string = extras2.getString("KEY_WORKSPEC_ID");
        boolean zContainsKey = extras2.containsKey("KEY_WORKSPEC_GENERATION");
        NY ny = this.S;
        if (zContainsKey) {
            int i5 = extras2.getInt("KEY_WORKSPEC_GENERATION");
            ArrayList arrayList2 = new ArrayList(1);
            C1504Ol2 c1504Ol2H = ny.H(new C3382cW2(string, i5));
            listI = arrayList2;
            if (c1504Ol2H != null) {
                arrayList2.add(c1504Ol2H);
                listI = arrayList2;
            }
        } else {
            listI = ny.I(string);
        }
        for (C1504Ol2 c1504Ol2 : listI) {
            Ki3.w().getClass();
            c4546gr2.X.w(c1504Ol2, -512);
            WorkDatabase workDatabase2 = c4546gr2.S.j;
            int i6 = D8.a;
            C6956pr2 c6956pr2Q = workDatabase2.q();
            C3382cW2 c3382cW2 = c1504Ol2.a;
            C6420nr2 c6420nr2E = c6956pr2Q.e(c3382cW2);
            if (c6420nr2E != null) {
                D8.a(this.O, c3382cW2, c6420nr2E.c);
                Ki3 ki3W12 = Ki3.w();
                c3382cW2.toString();
                ki3W12.getClass();
                WorkDatabase workDatabase3 = (WorkDatabase) c6956pr2Q.P;
                workDatabase3.b();
                C6688or2 c6688or2 = (C6688or2) c6956pr2Q.R;
                C9323yh0 c9323yh0A = c6688or2.a();
                String str2 = c3382cW2.a;
                if (str2 == null) {
                    c9323yh0A.A(1);
                } else {
                    c9323yh0A.q(1, str2);
                }
                c9323yh0A.b0(2, c3382cW2.b);
                workDatabase3.c();
                try {
                    c9323yh0A.d();
                    workDatabase3.p();
                    workDatabase3.k();
                    c6688or2.e(c9323yh0A);
                } catch (Throwable th2) {
                    workDatabase3.k();
                    c6688or2.e(c9323yh0A);
                    throw th2;
                }
            }
            c4546gr2.d(c3382cW2, false);
        }
    }

    @Override // defpackage.InterfaceC4085f80
    public final void d(C3382cW2 c3382cW2, boolean z) {
        synchronized (this.Q) {
            try {
                C3655dY c3655dY = (C3655dY) this.P.remove(c3382cW2);
                this.S.H(c3382cW2);
                if (c3655dY != null) {
                    c3655dY.f(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
