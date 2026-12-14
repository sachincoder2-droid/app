package defpackage;

import android.net.TrafficStats;
import android.text.TextUtils;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Ud0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2094Ud0 implements InterfaceC2198Vd0 {
    public static final Object m = new Object();
    public final C1678Qd0 a;
    public final C1886Sd0 b;
    public final NY c;
    public final BJ2 d;
    public final C3061bJ0 e;
    public final QN1 f;
    public final Object g;
    public final ExecutorService h;
    public final Executor i;
    public String j;
    public final HashSet k;
    public final ArrayList l;

    static {
        new AtomicInteger(1);
    }

    public C2094Ud0(C1678Qd0 c1678Qd0, LM1 lm1, ExecutorService executorService, ExecutorC3537d52 executorC3537d52) {
        c1678Qd0.a();
        C1886Sd0 c1886Sd0 = new C1886Sd0(c1678Qd0.a, lm1);
        NY ny = new NY(c1678Qd0);
        if (C0715Gw0.P == null) {
            C0715Gw0.P = new C0715Gw0(14);
        }
        C0715Gw0 c0715Gw0 = C0715Gw0.P;
        if (BJ2.d == null) {
            BJ2.d = new BJ2(c0715Gw0);
        }
        BJ2 bj2 = BJ2.d;
        C3061bJ0 c3061bJ0 = new C3061bJ0(new DN(c1678Qd0, 2));
        QN1 qn1 = new QN1();
        this.g = new Object();
        this.k = new HashSet();
        this.l = new ArrayList();
        this.a = c1678Qd0;
        this.b = c1886Sd0;
        this.c = ny;
        this.d = bj2;
        this.e = c3061bJ0;
        this.f = qn1;
        this.h = executorService;
        this.i = executorC3537d52;
    }

    public final void a() {
        C4791hm c4791hmG;
        synchronized (m) {
            try {
                C1678Qd0 c1678Qd0 = this.a;
                c1678Qd0.a();
                RA0 ra0J = RA0.j(c1678Qd0.a);
                try {
                    c4791hmG = this.c.G();
                    int i = c4791hmG.b;
                    boolean z = true;
                    if (i != 2 && i != 1) {
                        z = false;
                    }
                    if (z) {
                        String strF = f(c4791hmG);
                        NY ny = this.c;
                        C4523gm c4523gmA = c4791hmG.a();
                        c4523gmA.O = strF;
                        c4523gmA.P = 3;
                        c4791hmG = c4523gmA.a();
                        ny.E(c4791hmG);
                    }
                    if (ra0J != null) {
                        ra0J.r();
                    }
                } catch (Throwable th) {
                    if (ra0J != null) {
                        ra0J.r();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        i(c4791hmG);
        this.i.execute(new RunnableC9600zj(this));
    }

    public final C4791hm b(C4791hm c4791hm) {
        HttpURLConnection httpURLConnectionC;
        C0570Fm c0570FmF;
        C1678Qd0 c1678Qd0 = this.a;
        c1678Qd0.a();
        String str = c1678Qd0.c.a;
        String str2 = c4791hm.a;
        C1678Qd0 c1678Qd1 = this.a;
        c1678Qd1.a();
        String str3 = c1678Qd1.c.g;
        String str4 = c4791hm.d;
        C1886Sd0 c1886Sd0 = this.b;
        RT1 rt1 = c1886Sd0.c;
        if (!rt1.a()) {
            throw new C2302Wd0("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlA = C1886Sd0.a("projects/" + str3 + "/installations/" + str2 + "/authTokens:generate");
        int i = 0;
        while (true) {
            if (i > 1) {
                throw new C2302Wd0("Firebase Installations Service is unavailable. Please try again later.");
            }
            TrafficStats.setThreadStatsTag(32771);
            httpURLConnectionC = c1886Sd0.c(urlA, str);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    httpURLConnectionC.setDoOutput(true);
                    C1886Sd0.h(httpURLConnectionC);
                    int responseCode = httpURLConnectionC.getResponseCode();
                    rt1.b(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        c0570FmF = C1886Sd0.f(httpURLConnectionC);
                        break;
                    }
                    C1886Sd0.b(httpURLConnectionC, null, str, str3);
                    if (responseCode == 401 || responseCode == 404) {
                        C0991Jn0 c0991Jn0A = C0570Fm.a();
                        c0991Jn0A.P = 3;
                        c0570FmF = c0991Jn0A.d();
                        break;
                    }
                    if (responseCode == 429) {
                        throw new C2302Wd0("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        C0991Jn0 c0991Jn0A2 = C0570Fm.a();
                        c0991Jn0A2.P = 2;
                        c0570FmF = c0991Jn0A2.d();
                        break;
                    }
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    i++;
                } catch (IOException | AssertionError unused) {
                }
            } catch (Throwable th) {
                httpURLConnectionC.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th;
            }
        }
        httpURLConnectionC.disconnect();
        TrafficStats.clearThreadStatsTag();
        int iC = AbstractC0094Ax.C(c0570FmF.c);
        if (iC == 0) {
            BJ2 bj2 = this.d;
            bj2.getClass();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            bj2.a.getClass();
            long seconds = timeUnit.toSeconds(System.currentTimeMillis());
            C4523gm c4523gmA = c4791hm.a();
            c4523gmA.Q = c0570FmF.a;
            c4523gmA.T = Long.valueOf(c0570FmF.b);
            c4523gmA.U = Long.valueOf(seconds);
            return c4523gmA.a();
        }
        if (iC == 1) {
            C4523gm c4523gmA2 = c4791hm.a();
            c4523gmA2.S = "BAD CONFIG";
            c4523gmA2.P = 5;
            return c4523gmA2.a();
        }
        if (iC != 2) {
            throw new C2302Wd0("Firebase Installations Service is unavailable. Please try again later.");
        }
        synchronized (this) {
            this.j = null;
        }
        C4523gm c4523gmA3 = c4791hm.a();
        c4523gmA3.P = 2;
        return c4523gmA3.a();
    }

    public final C8795wi3 c() {
        String str;
        e();
        synchronized (this) {
            str = this.j;
        }
        if (str != null) {
            return W83.k(str);
        }
        C2272Vv2 c2272Vv2 = new C2272Vv2();
        C2226Vk0 c2226Vk0 = new C2226Vk0(c2272Vv2);
        synchronized (this.g) {
            this.l.add(c2226Vk0);
        }
        C8795wi3 c8795wi3 = c2272Vv2.a;
        this.h.execute(new RunnableC1990Td0(this, 0));
        return c8795wi3;
    }

    public final C8795wi3 d() {
        e();
        C2272Vv2 c2272Vv2 = new C2272Vv2();
        C2122Uk0 c2122Uk0 = new C2122Uk0(this.d, c2272Vv2);
        synchronized (this.g) {
            this.l.add(c2122Uk0);
        }
        this.h.execute(new RunnableC1990Td0(this, 1));
        return c2272Vv2.a;
    }

    public final void e() {
        C1678Qd0 c1678Qd0 = this.a;
        c1678Qd0.a();
        Je3.f(c1678Qd0.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        c1678Qd0.a();
        Je3.f(c1678Qd0.c.g, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        c1678Qd0.a();
        Je3.f(c1678Qd0.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        c1678Qd0.a();
        String str = c1678Qd0.c.b;
        Pattern pattern = BJ2.c;
        Je3.c("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        c1678Qd0.a();
        Je3.c("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", BJ2.c.matcher(c1678Qd0.c.a).matches());
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003d A[Catch: all -> 0x003f, DONT_GENERATE, TRY_ENTER, TryCatch #1 {all -> 0x003f, blocks: (B:10:0x002e, B:11:0x0030, B:15:0x003d, B:19:0x0041, B:20:0x0045, B:27:0x0058, B:12:0x0031, B:13:0x003a), top: B:34:0x002e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0041 A[Catch: all -> 0x003f, TryCatch #1 {all -> 0x003f, blocks: (B:10:0x002e, B:11:0x0030, B:15:0x003d, B:19:0x0041, B:20:0x0045, B:27:0x0058, B:12:0x0031, B:13:0x003a), top: B:34:0x002e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0031 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x002e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
    /* JADX WARN: Code duplicated, block: B:8:0x0023  */
    public final String f(C4791hm c4791hm) {
        C4564gw0 c4564gw0;
        String string;
        C1678Qd0 c1678Qd0 = this.a;
        c1678Qd0.a();
        if (!c1678Qd0.b.equals("CHIME_ANDROID_SDK")) {
            C1678Qd0 c1678Qd1 = this.a;
            c1678Qd1.a();
            if ("[DEFAULT]".equals(c1678Qd1.b)) {
                if (c4791hm.b == 1) {
                    c4564gw0 = (C4564gw0) this.e.get();
                    synchronized (c4564gw0.a) {
                        try {
                            synchronized (c4564gw0.a) {
                                string = c4564gw0.a.getString("|S|id", null);
                            }
                            if (string != null) {
                                string = c4564gw0.a();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (TextUtils.isEmpty(string)) {
                        return string;
                    }
                    this.f.getClass();
                    return QN1.a();
                }
            }
        } else if (c4791hm.b == 1) {
            c4564gw0 = (C4564gw0) this.e.get();
            synchronized (c4564gw0.a) {
                synchronized (c4564gw0.a) {
                    string = c4564gw0.a.getString("|S|id", null);
                    if (string != null) {
                        string = c4564gw0.a();
                    }
                    if (TextUtils.isEmpty(string)) {
                        return string;
                    }
                    this.f.getClass();
                    return QN1.a();
                }
            }
        }
        this.f.getClass();
        return QN1.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [Sd0] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [Sl] */
    public final C4791hm g(C4791hm c4791hm) {
        String str = c4791hm.a;
        String string = null;
        if (str != null && str.length() == 11) {
            C4564gw0 c4564gw0 = (C4564gw0) this.e.get();
            synchronized (c4564gw0.a) {
                try {
                    String[] strArr = C4564gw0.c;
                    int i = 0;
                    while (true) {
                        if (i >= 4) {
                            break;
                        }
                        String str2 = strArr[i];
                        String string2 = c4564gw0.a.getString("|T|" + c4564gw0.b + "|" + str2, null);
                        if (string2 != null && !string2.isEmpty()) {
                            if (string2.startsWith("{")) {
                                try {
                                    string = new JSONObject(string2).getString("token");
                                } catch (JSONException unused) {
                                }
                            } else {
                                string = string2;
                            }
                            break;
                        }
                        i++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C1886Sd0 c1886Sd0 = this.b;
        C1678Qd0 c1678Qd0 = this.a;
        c1678Qd0.a();
        String str3 = c1678Qd0.c.a;
        String str4 = c4791hm.a;
        C1678Qd0 c1678Qd1 = this.a;
        c1678Qd1.a();
        String str5 = c1678Qd1.c.g;
        C1678Qd0 c1678Qd2 = this.a;
        c1678Qd2.a();
        String str6 = c1678Qd2.c.b;
        RT1 rt1 = c1886Sd0.c;
        if (!rt1.a()) {
            throw new C2302Wd0("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlA = C1886Sd0.a("projects/" + str5 + "/installations");
        int i2 = 0;
        C1917Sl c1917Sl = c1886Sd0;
        while (i2 <= 1) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionC = c1917Sl.c(urlA, str3);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.setDoOutput(true);
                    if (string != null) {
                        httpURLConnectionC.addRequestProperty("x-goog-fis-android-iid-migration-auth", string);
                    }
                    C1886Sd0.g(httpURLConnectionC, str4, str6);
                    int responseCode = httpURLConnectionC.getResponseCode();
                    rt1.b(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        C1917Sl c1917SlE = C1886Sd0.e(httpURLConnectionC);
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        c1917Sl = c1917SlE;
                    } else {
                        try {
                            C1886Sd0.b(httpURLConnectionC, str6, str3, str5);
                            if (responseCode == 429) {
                                throw new C2302Wd0("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                            }
                            if (responseCode < 500 || responseCode >= 600) {
                                C1917Sl c1917Sl2 = new C1917Sl(null, null, null, null, 2);
                                httpURLConnectionC.disconnect();
                                TrafficStats.clearThreadStatsTag();
                                c1917Sl = c1917Sl2;
                            } else {
                                httpURLConnectionC.disconnect();
                                TrafficStats.clearThreadStatsTag();
                                i2++;
                                c1917Sl = c1917Sl;
                            }
                        } catch (IOException | AssertionError unused2) {
                            httpURLConnectionC.disconnect();
                            TrafficStats.clearThreadStatsTag();
                        }
                    }
                    int iC = AbstractC0094Ax.C(c1917Sl.e);
                    if (iC != 0) {
                        if (iC != 1) {
                            throw new C2302Wd0("Firebase Installations Service is unavailable. Please try again later.");
                        }
                        C4523gm c4523gmA = c4791hm.a();
                        c4523gmA.S = "BAD CONFIG";
                        c4523gmA.P = 5;
                        return c4523gmA.a();
                    }
                    String str7 = c1917Sl.b;
                    String str8 = c1917Sl.c;
                    BJ2 bj2 = this.d;
                    bj2.getClass();
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    bj2.a.getClass();
                    long seconds = timeUnit.toSeconds(System.currentTimeMillis());
                    C0570Fm c0570Fm = c1917Sl.d;
                    String str9 = c0570Fm.a;
                    long j = c0570Fm.b;
                    C4523gm c4523gmA2 = c4791hm.a();
                    c4523gmA2.O = str7;
                    c4523gmA2.P = 4;
                    c4523gmA2.Q = str9;
                    c4523gmA2.R = str8;
                    c4523gmA2.T = Long.valueOf(j);
                    c4523gmA2.U = Long.valueOf(seconds);
                    return c4523gmA2.a();
                } catch (IOException | AssertionError unused3) {
                }
            } catch (Throwable th2) {
                httpURLConnectionC.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th2;
            }
        }
        throw new C2302Wd0("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void h(Exception exc) {
        synchronized (this.g) {
            try {
                Iterator it = this.l.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC3455cm2) it.next()).a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(C4791hm c4791hm) {
        synchronized (this.g) {
            try {
                Iterator it = this.l.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC3455cm2) it.next()).b(c4791hm)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
