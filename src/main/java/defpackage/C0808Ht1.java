package defpackage;

import android.os.SystemClock;
import android.util.Base64;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Ht1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0808Ht1 implements GM2 {
    public final FM2 a;
    public final C6122mk0 b;

    public C0808Ht1(String str, XO0 xo0, String str2, boolean z, C0836Ia1 c0836Ia1, JSONArray jSONArray, FM2 fm2, String str3, List list, String str4, boolean z2, String str5) {
        this.a = fm2;
        this.b = new C6122mk0(str, xo0, z, str2, c0836Ia1, jSONArray, new C1563Pa1(this, 2), str3, list, str4, z2, str5);
    }

    @Override // defpackage.GM2
    public final void a(byte[] bArr) {
        C7098qO1 c7098qO1;
        byte[] bArrB;
        byte[] bArrA;
        C6122mk0 c6122mk0 = this.b;
        if (c6122mk0.L && (c7098qO1 = c6122mk0.n) != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (c6122mk0.h0 || bArr == null) {
                QZ1 qz1 = c6122mk0.f0;
                long jG = c7098qO1.g();
                synchronized (qz1) {
                    bArrB = qz1.b(jElapsedRealtime, jG);
                }
                bArrA = bArrB;
            } else {
                c6122mk0.h0 = true;
                bArrA = c6122mk0.f0.a(bArr, jElapsedRealtime, c7098qO1.g());
            }
            if (bArrA != null) {
                c6122mk0.i(c7098qO1, bArrA);
            }
            c6122mk0.j(jElapsedRealtime);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00e3 A[Catch: all -> 0x00e1, TRY_ENTER, TryCatch #0 {, blocks: (B:30:0x00c9, B:32:0x00d6, B:39:0x00e3, B:41:0x00f3, B:43:0x00f9, B:44:0x00fb, B:46:0x0104, B:47:0x010c, B:48:0x0111, B:50:0x011e, B:51:0x0121, B:57:0x0132), top: B:63:0x00c9 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00f3 A[Catch: all -> 0x00e1, TryCatch #0 {, blocks: (B:30:0x00c9, B:32:0x00d6, B:39:0x00e3, B:41:0x00f3, B:43:0x00f9, B:44:0x00fb, B:46:0x0104, B:47:0x010c, B:48:0x0111, B:50:0x011e, B:51:0x0121, B:57:0x0132), top: B:63:0x00c9 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00f9 A[Catch: all -> 0x00e1, TryCatch #0 {, blocks: (B:30:0x00c9, B:32:0x00d6, B:39:0x00e3, B:41:0x00f3, B:43:0x00f9, B:44:0x00fb, B:46:0x0104, B:47:0x010c, B:48:0x0111, B:50:0x011e, B:51:0x0121, B:57:0x0132), top: B:63:0x00c9 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0104 A[Catch: all -> 0x00e1, TryCatch #0 {, blocks: (B:30:0x00c9, B:32:0x00d6, B:39:0x00e3, B:41:0x00f3, B:43:0x00f9, B:44:0x00fb, B:46:0x0104, B:47:0x010c, B:48:0x0111, B:50:0x011e, B:51:0x0121, B:57:0x0132), top: B:63:0x00c9 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0111 A[Catch: all -> 0x00e1, TryCatch #0 {, blocks: (B:30:0x00c9, B:32:0x00d6, B:39:0x00e3, B:41:0x00f3, B:43:0x00f9, B:44:0x00fb, B:46:0x0104, B:47:0x010c, B:48:0x0111, B:50:0x011e, B:51:0x0121, B:57:0x0132), top: B:63:0x00c9 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x011e A[Catch: all -> 0x00e1, TryCatch #0 {, blocks: (B:30:0x00c9, B:32:0x00d6, B:39:0x00e3, B:41:0x00f3, B:43:0x00f9, B:44:0x00fb, B:46:0x0104, B:47:0x010c, B:48:0x0111, B:50:0x011e, B:51:0x0121, B:57:0x0132), top: B:63:0x00c9 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0127  */
    /* JADX WARN: Code duplicated, block: B:56:0x012e  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.GM2
    public final void b(byte[] bArr) throws JSONException {
        C7098qO1 c7098qO1;
        float fH;
        long length;
        long j;
        long j2;
        float f;
        float f2;
        C6122mk0 c6122mk0 = this.b;
        if (c6122mk0.V) {
            if (!c6122mk0.o) {
                c6122mk0.o = true;
                c6122mk0.p = true;
                c6122mk0.s = System.currentTimeMillis();
                AbstractC5733lI0.c("t3", "first-mic-audio");
            }
            String strEncodeToString = Base64.encodeToString(bArr, 2);
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("audio", AbstractC0094Ax.q("data", strEncodeToString, "mimeType", "audio/pcm;rate=16000"));
            jSONObject.put("realtimeInput", jSONObject2);
            C7098qO1 c7098qO2 = c6122mk0.n;
            if (c7098qO2 == null) {
                return;
            }
            String string = jSONObject.toString();
            c6122mk0.g(string.length(), "audio");
            if (!c7098qO2.j(string)) {
                C6122mk0.h(c7098qO2);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jElapsedRealtime - c6122mk0.F >= 5000) {
                    c6122mk0.F = jElapsedRealtime;
                    File file = AbstractC3806e6.a;
                    AbstractC0094Ax.t(c7098qO2.g(), "NET audio frame refused (queued=", ")");
                    return;
                }
                return;
            }
            UO0 uo0 = c6122mk0.j0;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            long length2 = string.length();
            int length3 = bArr.length;
            if (length3 >= 2) {
                double d = 0.0d;
                int i = 0;
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    if (i3 >= length3) {
                        break;
                    }
                    int i4 = (bArr[i2] & 255) | (bArr[i3] << 8);
                    d += (double) (i4 * i4);
                    i++;
                    i2 += 2;
                    c7098qO2 = c7098qO2;
                    length3 = length3;
                }
                c7098qO1 = c7098qO2;
                if (i != 0) {
                    fH = AbstractC9316yf3.h((float) (Math.sqrt(d / ((double) i)) / 32768.0d), 0.0f, 1.0f);
                }
                length = bArr.length / 32;
                synchronized (uo0) {
                    uo0.h(length2);
                    uo0.x = true;
                    j = uo0.w;
                    if (j != Long.MIN_VALUE || jElapsedRealtime2 >= j + uo0.a.f) {
                        if (fH >= Math.max(0.012f, uo0.q * 3.0f)) {
                            if (uo0.t == Long.MIN_VALUE) {
                                uo0.t = jElapsedRealtime2;
                            }
                            uo0.r += length;
                            if (!uo0.u) {
                                uo0.s++;
                                uo0.u = true;
                            }
                            uo0.v = 0L;
                        } else {
                            j2 = uo0.v + length;
                            uo0.v = j2;
                            if (j2 >= uo0.a.e) {
                                uo0.u = false;
                            }
                            f = uo0.q;
                            if (fH < f) {
                                f2 = 0.25f;
                            } else {
                                f2 = 0.02f;
                            }
                            float fC = AbstractC6494o8.c(fH, f, f2, f);
                            uo0.q = fC;
                            uo0.q = AbstractC9316yf3.h(fC, 0.002f, 0.08f);
                        }
                    }
                }
                C6122mk0.h(c7098qO1);
            }
            c7098qO1 = c7098qO2;
            fH = 0.0f;
            length = bArr.length / 32;
            synchronized (uo0) {
                uo0.h(length2);
                uo0.x = true;
                j = uo0.w;
                if (j != Long.MIN_VALUE) {
                    if (fH >= Math.max(0.012f, uo0.q * 3.0f)) {
                        if (uo0.t == Long.MIN_VALUE) {
                            uo0.t = jElapsedRealtime2;
                        }
                        uo0.r += length;
                        if (!uo0.u) {
                            uo0.s++;
                            uo0.u = true;
                        }
                        uo0.v = 0L;
                    } else {
                        j2 = uo0.v + length;
                        uo0.v = j2;
                        if (j2 >= uo0.a.e) {
                            uo0.u = false;
                        }
                        f = uo0.q;
                        if (fH < f) {
                            f2 = 0.25f;
                        } else {
                            f2 = 0.02f;
                        }
                        float fC2 = AbstractC6494o8.c(fH, f, f2, f);
                        uo0.q = fC2;
                        uo0.q = AbstractC9316yf3.h(fC2, 0.002f, 0.08f);
                    }
                } else if (fH >= Math.max(0.012f, uo0.q * 3.0f)) {
                    if (uo0.t == Long.MIN_VALUE) {
                        uo0.t = jElapsedRealtime2;
                    }
                    uo0.r += length;
                    if (!uo0.u) {
                        uo0.s++;
                        uo0.u = true;
                    }
                    uo0.v = 0L;
                } else {
                    j2 = uo0.v + length;
                    uo0.v = j2;
                    if (j2 >= uo0.a.e) {
                        uo0.u = false;
                    }
                    f = uo0.q;
                    if (fH < f) {
                        f2 = 0.25f;
                    } else {
                        f2 = 0.02f;
                    }
                    float fC3 = AbstractC6494o8.c(fH, f, f2, f);
                    uo0.q = fC3;
                    uo0.q = AbstractC9316yf3.h(fC3, 0.002f, 0.08f);
                }
                C6122mk0.h(c7098qO1);
            }
        }
    }

    @Override // defpackage.GM2
    public final void c() {
        C2754a92 c2754a92;
        C2754a92 c2754a93;
        C2754a92 c2754a94;
        C6122mk0 c6122mk0 = this.b;
        c6122mk0.getClass();
        DI2 di2 = DI2.g;
        synchronized (di2) {
            di2.d = false;
            di2.f = 0L;
            di2.e = 0L;
        }
        c6122mk0.e0 = 0;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c6122mk0.q = jCurrentTimeMillis;
        c6122mk0.u = jCurrentTimeMillis;
        c6122mk0.r = 0L;
        c6122mk0.s = 0L;
        c6122mk0.v.set(0);
        c6122mk0.w = new YJ1(18);
        c6122mk0.y = false;
        c6122mk0.G = false;
        c6122mk0.F = 0L;
        c6122mk0.z = 0L;
        c6122mk0.A = 0L;
        c6122mk0.B = 0L;
        c6122mk0.I = false;
        c6122mk0.J = false;
        c6122mk0.U = false;
        c6122mk0.K = false;
        c6122mk0.N = false;
        c6122mk0.L = false;
        c6122mk0.V = false;
        c6122mk0.X = false;
        c6122mk0.Y = "none";
        c6122mk0.Z = 0;
        c6122mk0.M = false;
        c6122mk0.a0 = 0;
        c6122mk0.b0 = null;
        c6122mk0.c0 = 0L;
        c6122mk0.d0 = 0;
        c6122mk0.i0 = 0;
        c6122mk0.l0 = null;
        C3022b92 c3022b92 = C3022b92.l;
        synchronized (c3022b92) {
            boolean z = c3022b92.a;
            int i = c3022b92.b;
            long j = c3022b92.c;
            if (z) {
                if (i >= 1) {
                    c2754a93 = new C2754a92(55000L, "unanswered");
                } else if (j >= 15000) {
                    c2754a93 = new C2754a92(55000L, "slow-link");
                } else {
                    c2754a92 = new C2754a92(30000L, null);
                }
                c2754a92 = c2754a93;
            } else {
                c2754a92 = new C2754a92(30000L, null);
            }
            c2754a94 = new C2754a92(i, c2754a92.a, j, c2754a92.b);
        }
        c6122mk0.k0 = c2754a94;
        UO0 uo0 = new UO0(new TO0(3839, c6122mk0.k0.a));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (uo0) {
            uo0.b = jElapsedRealtime;
            uo0.c = jElapsedRealtime;
            uo0.d = Long.MIN_VALUE;
            uo0.e = Long.MIN_VALUE;
            uo0.f = false;
            uo0.g = Long.MIN_VALUE;
            uo0.h = 0;
            uo0.i = 0;
            uo0.j.clear();
            uo0.k = Long.MIN_VALUE;
            uo0.l.clear();
            uo0.m = 0L;
            uo0.n = 0L;
            uo0.o = Long.MIN_VALUE;
            uo0.p = Long.MIN_VALUE;
            uo0.q = 0.005f;
            uo0.r = 0L;
            uo0.s = 0;
            uo0.t = Long.MIN_VALUE;
            uo0.v = 0L;
            uo0.u = false;
            uo0.w = Long.MIN_VALUE;
            uo0.x = false;
            uo0.y = true;
            uo0.z = 0L;
            uo0.A = null;
            uo0.B = Long.MIN_VALUE;
            uo0.C = false;
        }
        c6122mk0.j0 = uo0;
        synchronized (c6122mk0.W) {
            c6122mk0.W.clear();
        }
        int i2 = AbstractC6490o70.a;
        KT1 kt1 = new KT1();
        kt1.f(c6122mk0.p0 + "?key=" + c6122mk0.a);
        LT1 lt1A = kt1.a();
        File file = AbstractC3806e6.a;
        String strJ = AbstractC3708dj.j(c6122mk0.l, "-key");
        String strName = c6122mk0.b.name();
        c6122mk0.b.getClass();
        boolean z2 = c6122mk0.b.P && !c6122mk0.c;
        int i3 = c6122mk0.m0;
        StringBuilder sbN = AbstractC0094Ax.n("LIVE auth=", strJ, " profile=", strName, " api=v1beta affect=");
        sbN.append(z2);
        sbN.append(" client=");
        sbN.append(i3);
        AbstractC3806e6.c(sbN.toString());
        c6122mk0.n = c6122mk0.o0.c(lt1A, c6122mk0.q0);
        C2020Tk2 c2020Tk2 = c6122mk0.t;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        c6122mk0.t = AbstractC5030if3.f(c6122mk0.m, null, 0, new C5854lk0(c6122mk0, null), 3);
    }

    @Override // defpackage.GM2
    public final void close() {
        C6122mk0 c6122mk0 = this.b;
        C2020Tk2 c2020Tk2 = c6122mk0.t;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        c6122mk0.t = null;
        c6122mk0.s = 0L;
        c6122mk0.U = true;
        if (c6122mk0.V) {
            C7098qO1 c7098qO1 = c6122mk0.n;
            if (c7098qO1 != null) {
                c7098qO1.c(1000, "client closing");
            }
        } else {
            C7098qO1 c7098qO2 = c6122mk0.n;
            if (c7098qO2 != null) {
                c7098qO2.a();
            }
        }
        c6122mk0.n = null;
    }

    @Override // defpackage.GM2
    public final void d(String str, String str2, String str3, JSONObject jSONObject) throws JSONException {
        C1857Rw c1857Rw;
        C6122mk0 c6122mk0 = this.b;
        c6122mk0.getClass();
        if (str3 != null) {
            jSONObject.put("scheduling", str3);
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObjectQ = AbstractC0094Ax.q("id", str, "name", str2);
        jSONObjectQ.put("response", jSONObject);
        jSONObject3.put("functionResponses", jSONArray.put(jSONObjectQ));
        jSONObject2.put("toolResponse", jSONObject3);
        if (!c6122mk0.L) {
            File file = AbstractC3806e6.a;
            AbstractC7896tN0.l("LIVE tool-response DROPPED name=", str2, " socket=", c6122mk0.V ? "setup-pending" : "connecting");
            return;
        }
        if (!c6122mk0.w.u(str)) {
            File file2 = AbstractC3806e6.a;
            AbstractC0094Ax.v("LIVE tool-response DROPPED name=", str2, " reason=cancelled");
            return;
        }
        C7098qO1 c7098qO1 = c6122mk0.n;
        String string = jSONObject2.toString();
        c6122mk0.g(string.length(), "tool-response");
        if (c7098qO1 == null || !c7098qO1.j(string)) {
            File file3 = AbstractC3806e6.a;
            AbstractC7896tN0.l("LIVE tool-response REFUSED name=", str2, " socket=", c7098qO1 == null ? "gone" : "dead");
            return;
        }
        c6122mk0.j0.f(AbstractC2889af3.c(string));
        boolean z = true;
        c6122mk0.p = true;
        c6122mk0.s = System.currentTimeMillis();
        c6122mk0.v.updateAndGet(new C5051ik0());
        YJ1 yj1 = c6122mk0.w;
        synchronized (yj1) {
            ((LinkedHashMap) yj1.P).remove(str);
        }
        c6122mk0.y = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c6122mk0.q = jCurrentTimeMillis;
        c6122mk0.z = jCurrentTimeMillis;
        c6122mk0.A = jCurrentTimeMillis;
        AtomicInteger atomicInteger = AbstractC5733lI0.a;
        AbstractC5733lI0.c("t7.5", "tool-response-sent name=".concat(str2));
        C1961Sw c1961Sw = c6122mk0.P;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (c1961Sw) {
            C1753Qw c1753Qw = (C1753Qw) ((LinkedHashMap) c1961Sw.e).remove(str);
            if (c1753Qw == null) {
                c1857Rw = null;
            } else {
                String str4 = c1753Qw.a;
                long jC = AbstractC9316yf3.c(jElapsedRealtime - c1753Qw.b, 0L);
                boolean z2 = c1961Sw.b > c1753Qw.c;
                if (c1961Sw.c <= c1753Qw.d) {
                    z = false;
                }
                c1857Rw = new C1857Rw(str4, jC, z2, z, c1961Sw.d - c1753Qw.e);
            }
        }
        if (c1857Rw == null || !c6122mk0.b.Y) {
            return;
        }
        File file4 = AbstractC3806e6.a;
        String strP0 = AbstractC5868ln2.p0(40, c1857Rw.a);
        long j = c1857Rw.b;
        boolean z3 = c1857Rw.c;
        boolean z4 = c1857Rw.d;
        boolean z5 = c6122mk0.O;
        String strName = c6122mk0.b.name();
        int i = c1857Rw.e;
        StringBuilder sbM = AbstractC0094Ax.m("LIVE call-turn tool=", strP0, " ms=", j);
        sbM.append(" tc_before=");
        sbM.append(z3 ? 1 : 0);
        sbM.append(" gc_before=");
        sbM.append(z4 ? 1 : 0);
        sbM.append(" blocking=");
        sbM.append(z5 ? 1 : 0);
        sbM.append(" profile=");
        sbM.append(strName);
        sbM.append(" nudged=");
        sbM.append(i);
        AbstractC3806e6.c(sbM.toString());
    }

    @Override // defpackage.GM2
    public final void e() {
        C6122mk0 c6122mk0 = this.b;
        if (c6122mk0.k || !c6122mk0.V) {
            return;
        }
        String string = new JSONObject().put("realtimeInput", new JSONObject().put("audioStreamEnd", true)).toString();
        C7098qO1 c7098qO1 = c6122mk0.n;
        if (c7098qO1 != null && c7098qO1.j(string)) {
            c6122mk0.j0.f(string.length());
        }
        c6122mk0.g(0, "audio-stream-end");
    }

    @Override // defpackage.GM2
    public final void f(byte[] bArr, boolean z) {
        this.b.m(bArr, z);
    }

    @Override // defpackage.GM2
    public final void g(String str) {
        i(str);
    }

    @Override // defpackage.GM2
    public final boolean h(String str, byte[] bArr) {
        f(bArr, false);
        return true;
    }

    @Override // defpackage.GM2
    public final void i(String str) {
        this.b.k(str);
    }

    @Override // defpackage.GM2
    public final void j() {
    }

    @Override // defpackage.GM2
    public final void k(String str) throws JSONException {
        C6122mk0 c6122mk0 = this.b;
        c6122mk0.getClass();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObjectJ = AbstractC6079mb1.j("role", "user");
        jSONObjectJ.put("parts", new JSONArray().put(new JSONObject().put("text", str)));
        jSONObject2.put("turns", jSONArray.put(jSONObjectJ));
        jSONObject2.put("turnComplete", false);
        jSONObject.put("clientContent", jSONObject2);
        c6122mk0.l(jSONObject.toString(), "silent-context");
    }

    @Override // defpackage.GM2
    public final boolean l(String str) {
        return !this.b.w.u(str);
    }

    @Override // defpackage.GM2
    public final void m(String str, byte[] bArr) {
        boolean z = C6122mk0.r0;
        C6122mk0 c6122mk0 = this.b;
        c6122mk0.m(bArr, false);
        if (AbstractC8011tn2.o(str)) {
            str = "Is photo me kya hai? Describe karo.";
        }
        c6122mk0.k("[USER ne abhi ek PHOTO gallery se bheji hai — wo tumhe frame me dikh rahi hai. Camera kholne ko mat bolo, koi camera tool use mat karo; photo DEKH ke seedha jawab do.] ".concat(str));
    }
}
