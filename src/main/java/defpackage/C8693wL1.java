package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: wL1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8693wL1 implements InterfaceC2626Zg0 {
    public final Context b;
    public final QQ c;
    public final C6595oW2 d;
    public final WorkDatabase e;
    public final HashMap g = new HashMap();
    public final HashMap f = new HashMap();
    public final HashSet i = new HashSet();
    public final ArrayList j = new ArrayList();
    public PowerManager.WakeLock a = null;
    public final Object k = new Object();
    public final HashMap h = new HashMap();

    static {
        Ki3.U("Processor");
    }

    public C8693wL1(Context context, QQ qq, C6595oW2 c6595oW2, WorkDatabase workDatabase) {
        this.b = context;
        this.c = qq;
        this.d = c6595oW2;
        this.e = workDatabase;
    }

    public static boolean d(FW2 fw2, int i) {
        if (fw2 == null) {
            Ki3.w().getClass();
            return false;
        }
        fw2.e0 = i;
        fw2.h();
        fw2.d0.cancel(true);
        if (fw2.R == null || !(fw2.d0.O instanceof Q)) {
            Objects.toString(fw2.Q);
            Ki3.w().getClass();
        } else {
            fw2.R.e(i);
        }
        Ki3.w().getClass();
        return true;
    }

    public final void a(InterfaceC4085f80 interfaceC4085f80) {
        synchronized (this.k) {
            this.j.add(interfaceC4085f80);
        }
    }

    public final FW2 b(String str) {
        FW2 fw2 = (FW2) this.f.remove(str);
        boolean z = fw2 != null;
        if (!z) {
            fw2 = (FW2) this.g.remove(str);
        }
        this.h.remove(str);
        if (z) {
            synchronized (this.k) {
                try {
                    if (!(true ^ this.f.isEmpty())) {
                        Context context = this.b;
                        int i = C5348jr2.X;
                        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                        intent.setAction("ACTION_STOP_FOREGROUND");
                        try {
                            this.b.startService(intent);
                        } catch (Throwable unused) {
                            Ki3.w().getClass();
                        }
                        PowerManager.WakeLock wakeLock = this.a;
                        if (wakeLock != null) {
                            wakeLock.release();
                            this.a = null;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return fw2;
    }

    public final FW2 c(String str) {
        FW2 fw2 = (FW2) this.f.get(str);
        return fw2 == null ? (FW2) this.g.get(str) : fw2;
    }

    public final boolean e(String str) {
        boolean z;
        synchronized (this.k) {
            z = c(str) != null;
        }
        return z;
    }

    public final void f(InterfaceC4085f80 interfaceC4085f80) {
        synchronized (this.k) {
            this.j.remove(interfaceC4085f80);
        }
    }

    public final void g(String str, C2522Yg0 c2522Yg0) {
        synchronized (this.k) {
            try {
                Ki3.w().getClass();
                FW2 fw2 = (FW2) this.g.remove(str);
                if (fw2 != null) {
                    if (this.a == null) {
                        PowerManager.WakeLock wakeLockA = AbstractC6839pQ2.a(this.b, "ProcessorForegroundLck");
                        this.a = wakeLockA;
                        wakeLockA.acquire();
                    }
                    this.f.put(str, fw2);
                    LT.b(this.b, C5348jr2.c(this.b, Mg3.d(fw2.Q), c2522Yg0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean h(C1504Ol2 c1504Ol2, AW2 aw2) {
        C3382cW2 c3382cW2 = c1504Ol2.a;
        String str = c3382cW2.a;
        ArrayList arrayList = new ArrayList();
        C9006xW2 c9006xW2 = (C9006xW2) this.e.o(new CallableC6600oY(this, arrayList, str, 1));
        if (c9006xW2 == null) {
            Ki3 ki3W = Ki3.w();
            c3382cW2.toString();
            ki3W.getClass();
            this.d.d.execute(new RunnableC8425vL1(this, c3382cW2));
            return false;
        }
        synchronized (this.k) {
            try {
                if (e(str)) {
                    Set set = (Set) this.h.get(str);
                    if (((C1504Ol2) set.iterator().next()).a.b == c3382cW2.b) {
                        set.add(c1504Ol2);
                        Ki3 ki3W2 = Ki3.w();
                        c3382cW2.toString();
                        ki3W2.getClass();
                    } else {
                        this.d.d.execute(new RunnableC8425vL1(this, c3382cW2));
                    }
                    return false;
                }
                if (c9006xW2.t != c3382cW2.b) {
                    this.d.d.execute(new RunnableC8425vL1(this, c3382cW2));
                    return false;
                }
                Context context = this.b;
                QQ qq = this.c;
                C6595oW2 c6595oW2 = this.d;
                WorkDatabase workDatabase = this.e;
                IN in = new IN();
                new AW2(20);
                in.a = context.getApplicationContext();
                in.c = c6595oW2;
                in.b = this;
                in.d = qq;
                in.e = workDatabase;
                in.f = c9006xW2;
                in.g = arrayList;
                FW2 fw2 = new FW2(in);
                C52 c52 = fw2.c0;
                c52.a(new RunnableC3524d3(this, c52, fw2, 18), this.d.d);
                this.g.put(str, fw2);
                HashSet hashSet = new HashSet();
                hashSet.add(c1504Ol2);
                this.h.put(str, hashSet);
                this.d.a.execute(fw2);
                Ki3 ki3W3 = Ki3.w();
                c3382cW2.toString();
                ki3W3.getClass();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
