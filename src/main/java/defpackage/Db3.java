package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class Db3 {
    public static C6986pz0 a;

    public static final void a(String str, C4804hp0 c4804hp0, C4804hp0 c4804hp1, String str2, InterfaceC3170bi1 interfaceC3170bi1, String str3, String str4, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC3170bi1 interfaceC3170bi2;
        InterfaceC3170bi1 interfaceC3170bi3;
        c7639sQ.d0(-1540783128);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(c4804hp0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.g(c4804hp1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.g(str2) ? 2048 : 1024;
        }
        int i3 = i2 | 24576;
        if ((458752 & i) == 0) {
            i3 |= c7639sQ.g(str3) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i3 |= c7639sQ.g(str4) ? 1048576 : 524288;
        }
        if ((29360128 & i) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? 8388608 : 4194304;
        }
        if ((i3 & 23967451) == 4793490 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi3 = interfaceC3170bi1;
        } else {
            c7639sQ.X();
            if ((i & 1) == 0 || c7639sQ.D()) {
                interfaceC3170bi2 = C2527Yh1.b;
            } else {
                c7639sQ.V();
                interfaceC3170bi2 = interfaceC3170bi1;
            }
            c7639sQ.s();
            AbstractC3692df3.a(a.b(interfaceC3170bi2.k(d.c), C0247Cj0.a, AbstractC5416k63.a), null, false, ZF2.m(-292602306, c7639sQ, new C7530s1(c4804hp0, c4804hp1, str, str3, str2, str4, interfaceC0035Ai0, 6)), c7639sQ, 3072);
            interfaceC3170bi3 = interfaceC3170bi2;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5129j3(str, c4804hp0, c4804hp1, str2, interfaceC3170bi3, str3, str4, interfaceC0035Ai0, i);
        }
    }

    public static final void b(InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(851096328);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(1217732339);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = PU0.a(0.0f);
                c7639sQ.l0(objQ);
            }
            C2505Yc c2505Yc = (C2505Yc) objQ;
            c7639sQ.r(false);
            A03.e(c7639sQ, new C4268fp0(c2505Yc, null), UG2.a);
            String strI = AbstractC5952m63.i(R.string.toolsui_gz_vs, c7639sQ);
            float fC = ((GY) c7639sQ.l(CQ.f)).C(AbstractC0039Aj0.y0);
            ZA2 za2H = AbstractC9564zb3.h(AbstractC0143Bj0.a, c7639sQ);
            ZA2 za2B = ZA2.b(za2H, 0L, 0L, null, null, null, null, 0L, new C8279un2(fC, 0.0f, 0, 0, null, 30), 0, 0L, null, null, 16760831);
            InterfaceC3170bi1 interfaceC3170bi1A = androidx.compose.ui.graphics.a.a(AbstractC5673l42.a(interfaceC3170bi1, C3461co0.p0), new C4536gp0(c2505Yc, 0));
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.P, false);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1K = androidx.compose.foundation.layout.a.k(C2527Yh1.b, 0.0f, AbstractC0039Aj0.z0, 1);
            long j = C0247Cj0.a;
            DA2.b(strI, interfaceC3170bi1K, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B, c7639sQ, 48, 0, 65528);
            DA2.b(strI, interfaceC3170bi1K, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2H, c7639sQ, 48, 0, 65528);
            DA2.b(strI, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B, c7639sQ, 0, 0, 65530);
            DA2.b(strI, null, C0247Cj0.n, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2H, c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1733Qr(interfaceC3170bi1, i, 4);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r5v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v13 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v13 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v15 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v13 ??, new type: char
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static final void c(defpackage.C4804hp0 r44, long r45, boolean r47, defpackage.InterfaceC3170bi1 r48, defpackage.C7639sQ r49, int r50) {
        /*
            Method dump skipped, instruction units count: 825
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.Db3.c(hp0, long, boolean, bi1, sQ, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    /* JADX WARN: Code duplicated, block: B:17:0x002f A[PHI: r11
  0x002f: PHI (r11v20 java.lang.Long) = (r11v5 java.lang.Long), (r11v7 java.lang.Long) binds: [B:16:0x002d, B:29:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    public static LE1 d(LE1 le1, Bb3 bb3, OE1 oe1) {
        Long lValueOf;
        Long l = null;
        long jLongValue = 0;
        boolean z = false;
        if (!(bb3.equals(AE1.c) ? true : bb3 instanceof DE1 ? true : bb3 instanceof EE1)) {
            if (!(bb3 instanceof CE1)) {
                if (bb3.equals(AE1.e) ? true : bb3.equals(AE1.h) ? true : bb3 instanceof FE1 ? true : bb3 instanceof HE1) {
                    return new LE1(3, 0L, false);
                }
                if (bb3.equals(AE1.f) ? true : bb3 instanceof BE1 ? true : bb3 instanceof IE1 ? true : bb3.equals(AE1.d) ? true : bb3 instanceof GE1 ? true : bb3.equals(AE1.g)) {
                    return le1;
                }
                throw new C6288nN();
            }
            long j = ((CE1) bb3).b;
            Long lValueOf2 = Long.valueOf(j);
            if (!(j > 0)) {
                lValueOf2 = null;
            }
            if (lValueOf2 != null) {
                jLongValue = lValueOf2.longValue();
            } else {
                if (oe1 != null) {
                    long jMax = Math.max(oe1.a, oe1.h);
                    Long lValueOf3 = Long.valueOf(jMax);
                    if (jMax > 0) {
                        l = lValueOf3;
                    }
                }
                if (l != null) {
                    jLongValue = l.longValue();
                }
            }
            return new LE1(2, jLongValue, oe1 != null ? oe1.f : false);
        }
        if (oe1 != null) {
            long jMax2 = Math.max(oe1.a, oe1.h);
            lValueOf = Long.valueOf(jMax2);
            if (jMax2 <= 0) {
                lValueOf = null;
            }
        } else {
            lValueOf = null;
        }
        if (lValueOf == null) {
            if (le1 == null) {
                lValueOf = null;
            } else {
                LE1 le2 = le1.a == 1 ? le1 : null;
                if (le2 != null) {
                    lValueOf = Long.valueOf(le2.b);
                } else {
                    lValueOf = null;
                }
            }
            jLongValue = lValueOf != null ? lValueOf.longValue() : 0L;
        }
        if (oe1 != null) {
            z = oe1.f;
        } else if (le1 != null) {
            if (!(le1.a == 1)) {
                le1 = null;
            }
            if (le1 != null) {
                z = le1.c;
            }
        }
        return new LE1(1, jLongValue, z);
    }

    public static void e(Context context) {
        FD2 fd2R = FD2.c.r(context);
        try {
            if (!fd2R.c() || fd2R.i()) {
                ((NotificationManager) context.getApplicationContext().getSystemService("notification")).cancel(12);
            } else {
                Context applicationContext = context.getApplicationContext();
                NotificationManager notificationManager = (NotificationManager) applicationContext.getSystemService("notification");
                notificationManager.createNotificationChannel(new NotificationChannel("maya_touch_guard", AbstractC8765wc3.h(applicationContext, R.string.system_channel_touch_guard, new Object[0]), 2));
                PendingIntent activity = PendingIntent.getActivity(applicationContext, 25, new Intent(applicationContext, (Class<?>) MainActivity.class).addFlags(268435456), 201326592);
                C0892Io1 c0892Io1 = new C0892Io1(applicationContext, "maya_touch_guard");
                c0892Io1.B.icon = android.R.drawable.ic_lock_idle_lock;
                c0892Io1.e = C0892Io1.c(AbstractC8765wc3.h(applicationContext, R.string.system_touch_guard_title, new Object[0]));
                c0892Io1.f = C0892Io1.c(AbstractC8765wc3.h(applicationContext, R.string.system_touch_guard_text, new Object[0]));
                C0684Go1 c0684Go1 = new C0684Go1();
                c0684Go1.P = C0892Io1.c(AbstractC8765wc3.h(applicationContext, R.string.system_touch_guard_text, new Object[0]));
                c0892Io1.e(c0684Go1);
                c0892Io1.k = -1;
                c0892Io1.d(2, true);
                c0892Io1.g = activity;
                notificationManager.notify(12, c0892Io1.b());
            }
        } catch (Exception unused) {
        }
    }
}
