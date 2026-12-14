package defpackage;

import android.content.Context;
import android.os.SystemClock;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: aa1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2862aa1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C3937eb1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2862aa1(C3937eb1 c3937eb1, int i) {
        super(1);
        this.P = i;
        this.Q = c3937eb1;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x028b A[Catch: all -> 0x0291, TRY_LEAVE, TryCatch #0 {, blocks: (B:138:0x0275, B:140:0x0279, B:148:0x028b, B:153:0x0294, B:155:0x029a, B:159:0x02a0, B:162:0x02a6, B:169:0x02b8, B:171:0x02be, B:172:0x02c1, B:165:0x02ad, B:167:0x02b3), top: B:214:0x0275 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x0294 A[Catch: all -> 0x0291, TRY_ENTER, TryCatch #0 {, blocks: (B:138:0x0275, B:140:0x0279, B:148:0x028b, B:153:0x0294, B:155:0x029a, B:159:0x02a0, B:162:0x02a6, B:169:0x02b8, B:171:0x02be, B:172:0x02c1, B:165:0x02ad, B:167:0x02b3), top: B:214:0x0275 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x029a A[Catch: all -> 0x0291, TRY_LEAVE, TryCatch #0 {, blocks: (B:138:0x0275, B:140:0x0279, B:148:0x028b, B:153:0x0294, B:155:0x029a, B:159:0x02a0, B:162:0x02a6, B:169:0x02b8, B:171:0x02be, B:172:0x02c1, B:165:0x02ad, B:167:0x02b3), top: B:214:0x0275 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x029e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x02a0 A[Catch: all -> 0x0291, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:138:0x0275, B:140:0x0279, B:148:0x028b, B:153:0x0294, B:155:0x029a, B:159:0x02a0, B:162:0x02a6, B:169:0x02b8, B:171:0x02be, B:172:0x02c1, B:165:0x02ad, B:167:0x02b3), top: B:214:0x0275 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x02a6 A[Catch: all -> 0x0291, TRY_ENTER, TryCatch #0 {, blocks: (B:138:0x0275, B:140:0x0279, B:148:0x028b, B:153:0x0294, B:155:0x029a, B:159:0x02a0, B:162:0x02a6, B:169:0x02b8, B:171:0x02be, B:172:0x02c1, B:165:0x02ad, B:167:0x02b3), top: B:214:0x0275 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:165:0x02ad A[Catch: all -> 0x0291, TryCatch #0 {, blocks: (B:138:0x0275, B:140:0x0279, B:148:0x028b, B:153:0x0294, B:155:0x029a, B:159:0x02a0, B:162:0x02a6, B:169:0x02b8, B:171:0x02be, B:172:0x02c1, B:165:0x02ad, B:167:0x02b3), top: B:214:0x0275 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x02b3 A[Catch: all -> 0x0291, TryCatch #0 {, blocks: (B:138:0x0275, B:140:0x0279, B:148:0x028b, B:153:0x0294, B:155:0x029a, B:159:0x02a0, B:162:0x02a6, B:169:0x02b8, B:171:0x02be, B:172:0x02c1, B:165:0x02ad, B:167:0x02b3), top: B:214:0x0275 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:171:0x02be A[Catch: all -> 0x0291, TryCatch #0 {, blocks: (B:138:0x0275, B:140:0x0279, B:148:0x028b, B:153:0x0294, B:155:0x029a, B:159:0x02a0, B:162:0x02a6, B:169:0x02b8, B:171:0x02be, B:172:0x02c1, B:165:0x02ad, B:167:0x02b3), top: B:214:0x0275 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x02c1 A[Catch: all -> 0x0291, TRY_LEAVE, TryCatch #0 {, blocks: (B:138:0x0275, B:140:0x0279, B:148:0x028b, B:153:0x0294, B:155:0x029a, B:159:0x02a0, B:162:0x02a6, B:169:0x02b8, B:171:0x02be, B:172:0x02c1, B:165:0x02ad, B:167:0x02b3), top: B:214:0x0275 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code duplicated, block: B:223:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x007f  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bc  */
    private final Object c(Object obj) {
        long j;
        boolean z;
        long j2;
        long j3;
        Object c5859ll1;
        boolean z2;
        AtomicBoolean atomicBoolean;
        Object nu1;
        byte[] bArr = (byte[]) obj;
        if (!this.Q.g0.i0()) {
            this.Q.h.k(bArr);
        }
        C3937eb1 c3937eb1 = this.Q;
        EC0 ec0 = c3937eb1.T;
        boolean zI0 = c3937eb1.g0.i0();
        AM2 am2 = ec0.k;
        if (am2.e.get()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (am2.h) {
                if (jCurrentTimeMillis >= am2.i) {
                    am2.h = false;
                    am2.j = System.currentTimeMillis() + 240000;
                    synchronized (am2) {
                        ArrayList arrayList = new ArrayList(am2.g);
                    }
                    try {
                        am2.b.execute(new PO1(14, arrayList, am2));
                    } catch (Throwable unused) {
                    }
                } else if (!zI0 && am2.c.size() < 64) {
                    am2.c.add(Arrays.copyOf(bArr, bArr.length));
                    atomicBoolean = am2.d;
                    if (atomicBoolean.compareAndSet(false, true)) {
                        try {
                            am2.b.execute(new RunnableC1963Sw1(am2, 22));
                            nu1 = UG2.a;
                        } catch (Throwable th) {
                            nu1 = new NU1(th);
                        }
                        if (OU1.a(nu1) != null) {
                            atomicBoolean.set(false);
                        }
                    }
                }
            } else if (am2.j != 0 && jCurrentTimeMillis >= am2.j && (am2.k || am2.l)) {
                am2.l = false;
                am2.b(20000L);
                if (jCurrentTimeMillis >= am2.i) {
                    am2.h = false;
                    am2.j = System.currentTimeMillis() + 240000;
                    synchronized (am2) {
                        ArrayList arrayList2 = new ArrayList(am2.g);
                        am2.b.execute(new PO1(14, arrayList2, am2));
                    }
                } else if (!zI0) {
                    am2.c.add(Arrays.copyOf(bArr, bArr.length));
                    atomicBoolean = am2.d;
                    if (atomicBoolean.compareAndSet(false, true)) {
                        am2.b.execute(new RunnableC1963Sw1(am2, 22));
                        nu1 = UG2.a;
                        if (OU1.a(nu1) != null) {
                            atomicBoolean.set(false);
                        }
                    }
                }
            }
        }
        if (!(this.Q.d0.B instanceof C0922Iw)) {
            this.Q.getClass();
        }
        if (this.Q.d0.B instanceof C0922Iw) {
            C3937eb1.A(this.Q, bArr, false);
        } else {
            C4253fl1 c4253fl1 = this.Q.f0;
            if (c4253fl1 != null) {
                boolean zI1 = this.Q.g0.i0();
                long jC0 = this.Q.g0.c0();
                C8806wl1 c8806wl1 = C8806wl1.a;
                C6931pl1 c6931pl1 = C8806wl1.b;
                if (c6931pl1.b) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    synchronized (c6931pl1) {
                        try {
                            c6931pl1.e = zI1;
                            if (jC0 > c6931pl1.f) {
                                c6931pl1.f = jC0;
                            }
                            if (zI1) {
                                c6931pl1.g = Math.max(c6931pl1.g, jCurrentTimeMillis2);
                            }
                            if (jC0 > c6931pl1.g) {
                                c6931pl1.g = jC0;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (c6931pl1.c > 0) {
                        Context context = (Context) c4253fl1.e;
                        if (c6931pl1.c > 0 && c6931pl1.c <= jCurrentTimeMillis2) {
                            long j4 = jCurrentTimeMillis2 - c6931pl1.c;
                            synchronized (c6931pl1) {
                                if (!c6931pl1.d || c6931pl1.c > jCurrentTimeMillis2) {
                                    z2 = false;
                                } else {
                                    c6931pl1.d = false;
                                    c6931pl1.c = 0L;
                                    c6931pl1.h = 0L;
                                    c6931pl1.i = false;
                                    c6931pl1.k = false;
                                    z2 = c6931pl1.b;
                                }
                            }
                            try {
                                context.getApplicationContext().getSharedPreferences("maya_name_only", 0).edit().remove("open_until").remove("open_boot").apply();
                            } catch (Throwable unused2) {
                            }
                            File file = AbstractC3806e6.a;
                            AbstractC3806e6.c("NAME mode name until=0 by=timer late_ms=" + j4);
                            C8806wl1.d(jCurrentTimeMillis2);
                            try {
                                InterfaceC0035Ai0 interfaceC0035Ai0 = C8806wl1.h;
                                if (interfaceC0035Ai0 != null) {
                                    interfaceC0035Ai0.a();
                                }
                            } catch (Throwable unused3) {
                            }
                            if (z2 && j4 <= 15000) {
                                try {
                                    ((InterfaceC0035Ai0) c4253fl1.h).a();
                                } catch (Throwable unused4) {
                                }
                            }
                        }
                    }
                    boolean zBooleanValue = ((Boolean) c4253fl1.d.a()).booleanValue();
                    if (zBooleanValue) {
                        C4521gl1 c4521gl1 = C4521gl1.a;
                        C4521gl1.l = (String) c4253fl1.f;
                    }
                    C4521gl1 c4521gl2 = C4521gl1.a;
                    C4636hB1 c4636hB1 = C4521gl1.d;
                    long jC = c4636hB1.c();
                    c4636hB1.f(bArr.length, bArr);
                    long jC2 = c4636hB1.c();
                    long[] jArr = C4521gl1.f;
                    synchronized (jArr) {
                        int i = C4521gl1.h;
                        jArr[i] = jCurrentTimeMillis2;
                        C4521gl1.g[i] = jC2;
                        C4521gl1.h = (i + 1) % MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                        int i2 = C4521gl1.i;
                        if (i2 < 256) {
                            C4521gl1.i = i2 + 1;
                        }
                    }
                    Thread thread = C4521gl1.j;
                    if (thread == null || !thread.isAlive()) {
                        synchronized (c4521gl2) {
                            Thread thread2 = C4521gl1.j;
                            if (thread2 == null || !thread2.isAlive()) {
                                Thread thread3 = new Thread(new RunnableC9441z8(3), "name-only-ear");
                                thread3.setDaemon(true);
                                thread3.setPriority(4);
                                thread3.start();
                                C4521gl1.j = thread3;
                            }
                        }
                    }
                    LinkedBlockingQueue linkedBlockingQueue = C4521gl1.e;
                    if (!linkedBlockingQueue.offer(new C3985el1(Arrays.copyOf(bArr, bArr.length), jCurrentTimeMillis2, jC, jC2, zBooleanValue))) {
                        linkedBlockingQueue.poll();
                        linkedBlockingQueue.offer(new C3985el1(Arrays.copyOf(bArr, bArr.length), jCurrentTimeMillis2, jC, jC2, zBooleanValue));
                        if (!C4521gl1.k) {
                            C4521gl1.k = true;
                            AbstractC3806e6.c("NAME ear behind - dropping old audio");
                        }
                    }
                    if (zBooleanValue) {
                        boolean z3 = c4253fl1.a;
                        synchronized (c6931pl1) {
                            if (c6931pl1.b) {
                                j = jCurrentTimeMillis2;
                                if (c6931pl1.c <= j) {
                                    z = false;
                                }
                                if (z) {
                                    c6931pl1.q = -1L;
                                    c5859ll1 = C6127ml1.c;
                                } else if (!c6931pl1.a(j)) {
                                    c5859ll1 = C6127ml1.b;
                                } else if (z3) {
                                    c6931pl1.q = -1L;
                                    c5859ll1 = C6127ml1.c;
                                } else {
                                    j2 = c6931pl1.q;
                                    if (j2 >= 0) {
                                        j3 = c6931pl1.l;
                                        if (j3 > 0) {
                                            j2 = j3 - 400;
                                        } else {
                                            j2 = -1;
                                        }
                                    }
                                    c6931pl1.q = -1L;
                                    if (j2 < 0) {
                                        c5859ll1 = C6127ml1.c;
                                    } else {
                                        c5859ll1 = new C5859ll1(Math.max(j2, j - 8000));
                                    }
                                }
                            } else {
                                j = jCurrentTimeMillis2;
                            }
                            z = true;
                            if (z) {
                                c6931pl1.q = -1L;
                                c5859ll1 = C6127ml1.c;
                            } else if (!c6931pl1.a(j)) {
                                c5859ll1 = C6127ml1.b;
                            } else if (z3) {
                                c6931pl1.q = -1L;
                                c5859ll1 = C6127ml1.c;
                            } else {
                                j2 = c6931pl1.q;
                                if (j2 >= 0) {
                                    j3 = c6931pl1.l;
                                    if (j3 > 0) {
                                        j2 = j3 - 400;
                                    } else {
                                        j2 = -1;
                                    }
                                }
                                c6931pl1.q = -1L;
                                if (j2 < 0) {
                                    c5859ll1 = C6127ml1.c;
                                } else {
                                    c5859ll1 = new C5859ll1(Math.max(j2, j - 8000));
                                }
                            }
                        }
                        if (c5859ll1.equals(C6127ml1.c)) {
                            c4253fl1.c.k(bArr);
                            c4253fl1.a = true;
                        } else if (c5859ll1 instanceof C5859ll1) {
                            long jA = c4253fl1.a(((C5859ll1) c5859ll1).b, bArr, j, jC2);
                            c4253fl1.a = true;
                            File file2 = AbstractC3806e6.a;
                            AbstractC3806e6.c("NAME window open engine=" + ((String) c4253fl1.f) + " backlog_ms=" + jA);
                        } else if (c5859ll1.equals(C6127ml1.b) && c4253fl1.a) {
                            c4253fl1.a = false;
                            try {
                                ((InterfaceC0035Ai0) c4253fl1.g).a();
                            } catch (Throwable unused5) {
                            }
                            File file3 = AbstractC3806e6.a;
                            PU1.f("NAME window close engine=", (String) c4253fl1.f);
                        }
                    } else {
                        c4253fl1.c.k(bArr);
                        c4253fl1.a = true;
                        j = jCurrentTimeMillis2;
                    }
                    EnumC6663ol1 enumC6663ol1F = c6931pl1.f(j);
                    EnumC6663ol1 enumC6663ol1 = (EnumC6663ol1) c4253fl1.j;
                    if (enumC6663ol1F != enumC6663ol1) {
                        if (!zBooleanValue && enumC6663ol1 == EnumC6663ol1.Q && enumC6663ol1F == EnumC6663ol1.R) {
                            File file4 = AbstractC3806e6.a;
                            PU1.f("NAME window close engine=", (String) c4253fl1.f);
                        }
                        c4253fl1.j = enumC6663ol1F;
                        C8806wl1 c8806wl2 = C8806wl1.a;
                        C8806wl1.d(j);
                    }
                } else {
                    c4253fl1.c.k(bArr);
                    c4253fl1.a = true;
                    c4253fl1.j = null;
                }
            } else {
                this.Q.e0.z(bArr);
            }
        }
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:247:0x01d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:94:0x01e3 A[Catch: all -> 0x01e9, TRY_LEAVE, TryCatch #1 {, blocks: (B:91:0x01d4, B:92:0x01d9, B:94:0x01e3), top: B:247:0x01d4 }] */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        Object nu1;
        boolean z;
        JSONArray jSONArrayOptJSONArray;
        Iterator<String> itKeys;
        GM2 gm2 = null;
        boolean z2 = true;
        switch (this.P) {
            case 0:
                this.Q.c.g(new C3307cE("[app] ".concat((String) obj), true, false));
                return UG2.a;
            case 1:
                this.Q.e0.z((byte[]) obj);
                return UG2.a;
            case 2:
                return Boolean.valueOf(C3937eb1.o(this.Q, (String) obj, true));
            case 3:
                JSONObject jSONObject = (JSONObject) obj;
                C3937eb1 c3937eb1 = this.Q;
                if (c3937eb1.d0.r().equals("duet")) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    H7 h7 = c3937eb1.Z;
                    String strOptString = jSONObject.optString("state");
                    if (strOptString != null) {
                        int iHashCode = strOptString.hashCode();
                        if (iHashCode != 3522537) {
                            if (iHashCode != 3552391) {
                                if (iHashCode == 1090594823 && strOptString.equals("release")) {
                                    c3937eb1.o.e = 0L;
                                }
                            } else if (strOptString.equals("take")) {
                                C9040xe0 c9040xe0 = c3937eb1.o;
                                if (c9040xe0.a) {
                                    c9040xe0.a = false;
                                    c9040xe0.d = jCurrentTimeMillis;
                                    c3937eb1.d0.X = false;
                                }
                                C9040xe0 c9040xe1 = c3937eb1.o;
                                int iOptInt = jSONObject.optInt("sec", 20);
                                c9040xe1.getClass();
                                c9040xe1.e = (((long) AbstractC9316yf3.i(iOptInt, 1, 30)) * 1000) + jCurrentTimeMillis;
                                synchronized (c3937eb1.u) {
                                    c3937eb1.u.clear();
                                }
                                c3937eb1.g0.Y();
                                c3937eb1.n = 0L;
                                if (h7 != null) {
                                    h7.a0();
                                    GM2 gm3 = c3937eb1.X;
                                    (gm3 == null ? null : gm3).k("[DUET] Boss abhi dusre device pe bol rahe hain — turant chup ho jao aur suno. Unki baat tumhe text me milegi.");
                                } else {
                                    GM2 gm4 = c3937eb1.X;
                                    (gm4 == null ? null : gm4).i("[DUET] Boss abhi dusre device pe bol rahe hain — turant chup ho jao aur suno. Unki baat tumhe text me milegi.");
                                }
                                File file = AbstractC3806e6.a;
                                AbstractC0094Ax.v("DUET floor held by the PC (", jSONObject.optString("by", "-"), ")");
                            }
                        } else if (strOptString.equals("said")) {
                            String strJ = AbstractC0094Ax.j("text", jSONObject);
                            if (strJ.length() != 0) {
                                c3937eb1.r.b(jCurrentTimeMillis, strJ);
                                AbstractC5030if3.f(c3937eb1.l, null, 0, new C2187Va1(strJ, h7, c3937eb1, null), 3);
                            }
                        }
                    }
                }
                return UG2.a;
            case 4:
                this.Q.c.g(new C3307cE("[app] ".concat((String) obj), true, false));
                return UG2.a;
            case 5:
                MayaForegroundService mayaForegroundService = this.Q.c.a;
                AbstractC5030if3.f(mayaForegroundService.O, AbstractC5651l00.b, 0, new C4885i71(null, mayaForegroundService.getApplicationContext(), ((EnumC5403k40) obj).O), 2);
                return UG2.a;
            case 6:
                this.Q.c.g(new C3307cE("[app] ".concat((String) obj), true, false));
                return UG2.a;
            case 7:
                this.Q.a.getSharedPreferences("attend_mode", 0).edit().putLong("name_only_until", ((Number) obj).longValue()).apply();
                return UG2.a;
            case 8:
                AbstractC0094Ax.d(0, this.Q.a, "maya_agentic").putString("learned_tools_v2", AbstractC6552oM.Q(AbstractC6552oM.m0(30, AbstractC6552oM.C((List) obj)), ",", null, null, null, 62)).apply();
                return UG2.a;
            case 9:
                if (((Boolean) obj).booleanValue()) {
                    C7833t8 c7833t8 = C7833t8.a;
                    Context context = this.Q.a;
                    if ((C7833t8.b.getValue() instanceof C9214yH2) && SystemClock.elapsedRealtime() >= C7833t8.l) {
                        AbstractC5030if3.f(C7833t8.g, null, 0, new C7565s8(context.getApplicationContext(), null), 3);
                    }
                    if (this.Q.U.incrementAndGet() == 1) {
                        this.Q.c.i(true);
                    }
                } else if (this.Q.U.decrementAndGet() == 0) {
                    this.Q.c.i(false);
                }
                return UG2.a;
            case 10:
                this.Q.a.getApplicationContext().getSharedPreferences("maya_agentic", 0).edit().putString("plan_sight", (String) obj).apply();
                return UG2.a;
            case 11:
                AbstractC0094Ax.d(0, this.Q.a, "maya_agentic").putString("plan_served_model", AbstractC5868ln2.s0((String) obj).toString()).apply();
                return UG2.a;
            case 12:
                AO2 ao2 = this.Q.g0;
                List list = AbstractC4267fp.a;
                ArrayList arrayListG = AbstractC0974Jj.g((String) obj);
                if (arrayListG.isEmpty()) {
                    z2 = false;
                } else {
                    Iterator it = arrayListG.iterator();
                    while (it.hasNext()) {
                        ArrayList<String> arrayListH = AbstractC0974Jj.h((String) it.next());
                        if (!arrayListH.isEmpty()) {
                            for (String str : arrayListH) {
                                List list2 = AbstractC4267fp.a;
                                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                    Iterator it2 = list2.iterator();
                                    while (it2.hasNext()) {
                                        if (AbstractC8011tn2.u(str, (String) it2.next(), false)) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                    z2 = false;
                }
                ao2.X1.add(new C4957iO2(ao2.Y1.get(), z2));
                return UG2.a;
            case TYPE_UINT32_VALUE:
                return Long.valueOf(this.Q.S((EnumC4259fn) obj));
            case TYPE_ENUM_VALUE:
                String str2 = (String) obj;
                try {
                    GM2 gm5 = this.Q.X;
                    if (gm5 != null) {
                        gm2 = gm5;
                    }
                    nu1 = Boolean.valueOf(gm2.l(str2));
                    break;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                Boolean bool = Boolean.FALSE;
                boolean z3 = nu1 instanceof NU1;
                Object obj2 = nu1;
                if (z3) {
                    obj2 = bool;
                }
                return (Boolean) obj2;
            case TYPE_SFIXED32_VALUE:
                if (((EnumC7218qq0) obj) != EnumC7218qq0.S) {
                    this.Q.p0(EnumC4259fn.S, "cue_his_laugh");
                }
                return UG2.a;
            case 16:
                byte[] bArr = (byte[]) obj;
                GM2 gm6 = this.Q.X;
                (gm6 != null ? gm6 : null).b(bArr);
                return UG2.a;
            case TYPE_SINT32_VALUE:
                byte[] bArr2 = (byte[]) obj;
                C3937eb1 c3937eb2 = this.Q;
                c3937eb2.getClass();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                String strR = c3937eb2.d0.r();
                if (strR.equals("callee")) {
                    c3937eb2.t = jCurrentTimeMillis2;
                    GM2 gm7 = c3937eb2.X;
                    (gm7 != null ? gm7 : null).b(C8128uE0.m(bArr2, c3937eb2.d0.S, 16000));
                } else if (strR.equals("duet")) {
                    long length = (((long) bArr2.length) / 2) * 1000;
                    int i = c3937eb2.d0.S;
                    if (i < 8000) {
                        i = 8000;
                    }
                    long j = length / ((long) i);
                    c3937eb2.l0 = jCurrentTimeMillis2;
                    C8772we0 c8772we0 = c3937eb2.p;
                    c8772we0.f = jCurrentTimeMillis2;
                    c8772we0.g = AbstractC9316yf3.c(j, 0L) + Math.max(c8772we0.g, jCurrentTimeMillis2);
                    long j2 = c8772we0.h;
                    if (j2 >= 0 && jCurrentTimeMillis2 - j2 <= c8772we0.b) {
                        c8772we0.a();
                    }
                    if (C3937eb1.i0(bArr2)) {
                        c3937eb2.s.a(jCurrentTimeMillis2, false);
                    }
                    if (!c3937eb2.o.a && !c3937eb2.o.a(jCurrentTimeMillis2)) {
                        if (jCurrentTimeMillis2 >= c3937eb2.n) {
                            synchronized (c3937eb2.u) {
                                z = !c3937eb2.u.isEmpty();
                            }
                            if (z) {
                                synchronized (c3937eb2.u) {
                                    c3937eb2.u.addLast(bArr2);
                                    while (c3937eb2.u.size() > 300) {
                                        c3937eb2.u.removeFirst();
                                    }
                                }
                            } else {
                                c3937eb2.T(bArr2, jCurrentTimeMillis2);
                            }
                        } else {
                            synchronized (c3937eb2.u) {
                                c3937eb2.u.addLast(bArr2);
                                while (c3937eb2.u.size() > 300) {
                                    c3937eb2.u.removeFirst();
                                }
                            }
                        }
                    }
                } else {
                    c3937eb2.g0.W(C8128uE0.m(bArr2, c3937eb2.d0.S, 24000));
                }
                return UG2.a;
            case TYPE_SINT64_VALUE:
                JSONObject jSONObjectC = this.Q.b.c((String) obj);
                if (jSONObjectC == null) {
                    return null;
                }
                JSONObject jSONObjectOptJSONObject = jSONObjectC.optJSONObject("parameters");
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("properties") : null;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (jSONObjectOptJSONObject2 != null && (itKeys = jSONObjectOptJSONObject2.keys()) != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(next);
                        String strOptString2 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("type") : null;
                        if (strOptString2 == null) {
                            strOptString2 = "";
                        }
                        linkedHashMap.put(next, strOptString2.toUpperCase(Locale.ROOT));
                    }
                }
                HashSet hashSet = new HashSet();
                if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("required")) != null) {
                    int length2 = jSONArrayOptJSONArray.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        hashSet.add(jSONArrayOptJSONArray.optString(i2));
                    }
                }
                return new C9462zC2(linkedHashMap, hashSet);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return c(obj);
            case 20:
                int iIntValue = ((Number) obj).intValue();
                if (this.Q.d0.B instanceof C0922Iw) {
                    C3937eb1.A(this.Q, new byte[iIntValue], true);
                }
                return UG2.a;
            case 21:
                this.Q.c.e(((Number) obj).floatValue(), true);
                return UG2.a;
            case 22:
                this.Q.c.e(((Number) obj).floatValue(), false);
                return UG2.a;
            case 23:
                C3937eb1 c3937eb3 = this.Q;
                c3937eb3.c.g(new C3307cE("[error] ".concat((String) obj), true, false));
                C5930m21 c5930m21 = c3937eb3.c;
                c5930m21.getClass();
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                MayaForegroundService mayaForegroundService2 = c5930m21.a;
                int i3 = jCurrentTimeMillis3 - mayaForegroundService2.B0 < 180000 ? 1 + mayaForegroundService2.A0 : 1;
                mayaForegroundService2.A0 = i3;
                mayaForegroundService2.B0 = jCurrentTimeMillis3;
                File file2 = AbstractC3806e6.a;
                AbstractC0094Ax.u("MIC failed lap=", i3, " of 2");
                c3937eb3.D0(EnumC5004ia1.S);
                return UG2.a;
            default:
                this.Q.c.g(new C3307cE("[info] ".concat((String) obj), true, false));
                return UG2.a;
        }
    }
}
