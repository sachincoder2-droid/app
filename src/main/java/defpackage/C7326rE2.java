package defpackage;

import android.content.Context;
import com.getmaya.android.MayaApplication;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: rE2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7326rE2 implements GM2 {
    public final InterfaceC0555Fi0 A;
    public final InterfaceC0659Gi0 B;
    public InterfaceC8130uE2 C;
    public final List D;
    public volatile int E;
    public volatile boolean F;
    public volatile long G;
    public volatile long H;
    public volatile int I;
    public volatile boolean J;
    public final StringBuilder K;
    public volatile long L;
    public volatile long M;
    public volatile long N;
    public final C3180bk2 O;
    public final I60 P;
    public long Q;
    public volatile long R;
    public volatile long S;
    public long T;
    public boolean U;
    public volatile long V;
    public volatile long W;
    public volatile boolean X;
    public String Y;
    public long Z;
    public final GM2 a;
    public volatile int a0;
    public final FM2 b;
    public String b0;
    public final InterfaceC0035Ai0 c;
    public volatile long c0;
    public final InterfaceC0139Bi0 d;
    public String d0;
    public final InterfaceC0555Fi0 e;
    public long e0;
    public final InterfaceC0139Bi0 f;
    public final C3184bl2 f0;
    public final InterfaceC0139Bi0 g;
    public volatile int g0;
    public final InterfaceC0035Ai0 h;
    public volatile int h0;
    public final List i;
    public volatile long i0;
    public final String j;
    public volatile long j0;
    public final String k;
    public final Object k0;
    public final InterfaceC0035Ai0 l;
    public long l0;
    public final InterfaceC0035Ai0 m;
    public volatile String m0;
    public final InterfaceC0035Ai0 n;
    public volatile long n0;
    public final InterfaceC0035Ai0 o;
    public volatile long o0;
    public final InterfaceC0659Gi0 p;
    public long p0;
    public final InterfaceC0035Ai0 q;
    public volatile long q0;
    public final InterfaceC0035Ai0 r;
    public volatile C6523oE2 r0;
    public final C7131qW2 s;
    public volatile int s0;
    public final InterfaceC0035Ai0 t;
    public final AF2 u;
    public final InterfaceC0035Ai0 v;
    public final InterfaceC0139Bi0 w;
    public final InterfaceC0555Fi0 x;
    public final InterfaceC0139Bi0 y;
    public final InterfaceC0035Ai0 z;

    public C7326rE2(GM2 gm2, FM2 fm2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0555Fi0 interfaceC0555Fi0, C2862aa1 c2862aa1, InterfaceC0139Bi0 interfaceC0139Bi1, List list, String str, String str2, C8880x3 c8880x3, C5806la1 c5806la1, InterfaceC0035Ai0 interfaceC0035Ai1, C7131qW2 c7131qW2, InterfaceC0035Ai0 interfaceC0035Ai2, AF2 af2, C8091u6 c8091u6, InterfaceC0555Fi0 interfaceC0555Fi1, InterfaceC0139Bi0 interfaceC0139Bi2, InterfaceC0035Ai0 interfaceC0035Ai3, Y91 y91, InterfaceC0659Gi0 interfaceC0659Gi0, int i) {
        InterfaceC0139Bi0 interfaceC0139Bi3 = (i & 32) != 0 ? C2288Vz2.o0 : c2862aa1;
        C5987mE2 c5987mE2 = C5987mE2.W;
        String str3 = (i & 512) != 0 ? "ab jawab slow aayenge" : str;
        String str4 = (i & 1024) != 0 ? "Settings → Voice engine → Maya Soul me Deepgram API key daalo." : str2;
        C8823wp2 c8823wp2 = C8823wp2.e0;
        C8823wp2 c8823wp3 = C8823wp2.f0;
        C8823wp2 c8823wp4 = C8823wp2.g0;
        C8823wp2 c8823wp5 = C8823wp2.h0;
        C8880x3 c8880x4 = (32768 & i) != 0 ? null : c8880x3;
        InterfaceC0035Ai0 interfaceC0035Ai4 = (65536 & i) != 0 ? C8823wp2.c0 : c5806la1;
        C7131qW2 c7131qW3 = (262144 & i) != 0 ? null : c7131qW2;
        C8823wp2 c8823wp6 = C8823wp2.d0;
        InterfaceC0139Bi0 interfaceC0139Bi4 = (4194304 & i) != 0 ? C2288Vz2.n0 : c8091u6;
        InterfaceC0139Bi0 interfaceC0139Bi5 = (i & 16777216) != 0 ? null : interfaceC0139Bi2;
        Y91 y92 = (i & 67108864) != 0 ? null : y91;
        this.a = gm2;
        this.b = fm2;
        this.c = interfaceC0035Ai0;
        this.d = interfaceC0139Bi0;
        this.e = interfaceC0555Fi0;
        this.f = interfaceC0139Bi3;
        this.g = interfaceC0139Bi1;
        this.h = c5987mE2;
        this.i = list;
        this.j = str3;
        this.k = str4;
        this.l = c8823wp2;
        this.m = c8823wp3;
        this.n = c8823wp4;
        this.o = c8823wp5;
        this.p = c8880x4;
        this.q = interfaceC0035Ai4;
        this.r = interfaceC0035Ai1;
        this.s = c7131qW3;
        this.t = interfaceC0035Ai2;
        this.u = af2;
        this.v = c8823wp6;
        this.w = interfaceC0139Bi4;
        this.x = interfaceC0555Fi1;
        this.y = interfaceC0139Bi5;
        this.z = interfaceC0035Ai3;
        this.A = y92;
        this.B = interfaceC0659Gi0;
        this.D = Collections.synchronizedList(new ArrayList());
        this.K = new StringBuilder();
        C3180bk2 c3180bk2 = new C3180bk2();
        c3180bk2.d = 0.005f;
        c3180bk2.f = Float.MAX_VALUE;
        this.O = c3180bk2;
        this.P = new I60();
        this.Y = "";
        this.b0 = "";
        this.d0 = "";
        this.f0 = new C3184bl2(this, 1);
        this.k0 = new Object();
        this.m0 = "";
    }

    public static final void n(C7326rE2 c7326rE2, long j, long j2, boolean z) {
        int i;
        c7326rE2.W = 0L;
        c7326rE2.g.k("EARS final after_flush_ms=" + (j - j2) + (z ? " empty" : ""));
        I60 i60 = c7326rE2.P;
        synchronized (i60) {
            i = i60.b;
        }
        if (i != 1) {
            c7326rE2.g.k("EARS held - talking again");
        } else {
            c7326rE2.u("final", false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0019  */
    public static final void o(C7326rE2 c7326rE2, String str) {
        int i;
        double dB;
        long j;
        boolean zA = c7326rE2.u.a();
        Set set = AbstractC9206yF2.a;
        String string = AbstractC5868ln2.s0(str).toString();
        int i2 = 3;
        if (string.length() == 0) {
            i = 3;
        } else if (AbstractC9206yF2.b(string)) {
            i = 2;
        } else if (!AbstractC8011tn2.l(string, "?", false) && AbstractC9206yF2.d(string).size() < 4) {
            i = 3;
        } else {
            i = 1;
        }
        synchronized (c7326rE2.k0) {
            try {
                if (zA) {
                    I60 i60 = c7326rE2.P;
                    if (i != 1) {
                        i2 = i;
                    }
                    synchronized (i60) {
                        i60.e = i2;
                        long j2 = i60.f;
                        if (j2 > 0) {
                            i60.f = Math.max(j2, (long) i60.b());
                        }
                    }
                } else {
                    I60 i61 = c7326rE2.P;
                    synchronized (i61) {
                        i61.e = i;
                        i61.f = 0L;
                    }
                    long j3 = i == 1 ? 0L : c7326rE2.q0;
                    c7326rE2.n0 = j3;
                    if (j3 > 0) {
                        I60 i62 = c7326rE2.P;
                        synchronized (i62) {
                            try {
                                long j4 = i62.f;
                                dB = j4 > 0 ? j4 : i62.b();
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        i62.c(Math.max(j3, (long) dB));
                    }
                }
                j = c7326rE2.l0 + 1;
                c7326rE2.l0 = j;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (zA) {
            c7326rE2.u.f((List) c7326rE2.t.a(), str, new C1561Pa(c7326rE2, j, 2));
        }
    }

    public static final boolean p(C7326rE2 c7326rE2, long j) {
        long j2 = j - c7326rE2.e0;
        return j2 <= 2500 || (j2 <= 20000 && c7326rE2.R == 0);
    }

    public static final void q(C7326rE2 c7326rE2, String str, boolean z) {
        String str2;
        String str3;
        String strK;
        C6255nE2 c6255nE2 = (C6255nE2) AbstractC6552oM.L(c7326rE2.E, c7326rE2.i);
        if (c6255nE2 == null || (str2 = c6255nE2.a) == null) {
            str2 = "none";
        }
        c7326rE2.D.add(new C5911ly1(str2, str));
        InterfaceC8130uE2 interfaceC8130uE2 = c7326rE2.C;
        if (interfaceC8130uE2 != null) {
            interfaceC8130uE2.close();
        }
        c7326rE2.C = null;
        c7326rE2.E++;
        C6255nE2 c6255nE3 = (C6255nE2) AbstractC6552oM.L(c7326rE2.E, c7326rE2.i);
        InterfaceC0139Bi0 interfaceC0139Bi0 = c7326rE2.g;
        if (c6255nE3 == null || (str3 = c6255nE3.a) == null) {
            str3 = "off";
        }
        StringBuilder sbN = AbstractC0094Ax.n("STT provider ", str2, " -> ", str3, " (spent=");
        sbN.append(z);
        sbN.append(", ");
        sbN.append(str);
        sbN.append(")");
        interfaceC0139Bi0.k(sbN.toString());
        if (c6255nE3 != null) {
            c7326rE2.r.a();
        }
        if (z) {
            C6255nE2 c6255nE4 = (C6255nE2) AbstractC6552oM.L(c7326rE2.E - 1, c7326rE2.i);
            boolean z2 = false;
            if (c6255nE4 != null && c6255nE4.b) {
                z2 = true;
            }
            String str4 = (c6255nE3 == null || !c6255nE3.b) ? "" : " (ye paid hai)";
            InterfaceC0139Bi0 interfaceC0139Bi1 = c7326rE2.d;
            if (c6255nE3 != null && z2) {
                StringBuilder sbC = AbstractC2868ab2.c(w(str2), " ka credit khatam — ab ", w(c6255nE3.a), " ke speech-to-text pe switch kar diya", str4);
                sbC.append(".");
                strK = sbC.toString();
            } else if (c6255nE3 != null) {
                StringBuilder sbC2 = AbstractC2868ab2.c(w(str2), " speech-to-text ki free limit khatam — ab ", w(c6255nE3.a), " pe switch kar diya", str4);
                sbC2.append(".");
                strK = sbC2.toString();
            } else if (str2.equals("deepgram")) {
                strK = AbstractC6079mb1.e("Deepgram ka credit khatam — ", c7326rE2.j, ". Deepgram account me credit daalo, ya Settings me nayi key.");
            } else {
                strK = z2 ? AbstractC7055qD2.k(w(str2), " ka credit khatam — ", c7326rE2.j, ". Us account me credit daalo.") : AbstractC1258Mc0.k(w(str2), " speech-to-text ki free limit khatam — ", c7326rE2.j, ". Fix: ", c7326rE2.k);
            }
            interfaceC0139Bi1.k(strK);
        }
        if (c6255nE3 != null) {
            c7326rE2.y();
            return;
        }
        c7326rE2.t("providers exhausted: " + str);
    }

    public static String w(String str) {
        switch (str.hashCode()) {
            case -1335157162:
                return !str.equals("device") ? str : "phone ke recogniser";
            case -1249537483:
                return !str.equals("gemini") ? str : "Gemini";
            case -1206091904:
                return !str.equals("hunter") ? str : "Hunter STT";
            case 629092675:
                return !str.equals("deepgram") ? str : "Deepgram";
            case 1231576595:
                return !str.equals("openrouter") ? str : "OpenRouter";
            default:
                return str;
        }
    }

    @Override // defpackage.GM2
    public final void a(byte[] bArr) {
        this.a.a(bArr);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x020c  */
    /* JADX WARN: Code duplicated, block: B:110:0x022a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0233  */
    /* JADX WARN: Code duplicated, block: B:114:0x0236  */
    /* JADX WARN: Code duplicated, block: B:119:0x024e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x0250  */
    /* JADX WARN: Code duplicated, block: B:122:0x0254  */
    @Override // defpackage.GM2
    public final void b(byte[] bArr) throws Throwable {
        String string;
        boolean z;
        long j;
        String str;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        C6523oE2 c6523oE2 = this.r0;
        if (c6523oE2 != null && ((Number) this.h.a()).longValue() - c6523oE2.c >= 1600) {
            r(c6523oE2, c6523oE2.a, "late");
        }
        long j2 = this.W;
        if (j2 != 0) {
            long jLongValue = ((Number) this.h.a()).longValue();
            boolean z5 = this.N > 0 && jLongValue - this.N >= ((Number) this.n.a()).longValue();
            long j3 = jLongValue - j2;
            if (j3 >= 700 || z5) {
                this.W = 0L;
                I60 i60 = this.P;
                synchronized (i60) {
                    i = i60.b;
                }
                if (i != 1) {
                    this.g.k("EARS no final in " + j3 + "ms - talking again, held");
                } else {
                    synchronized (this.K) {
                        z2 = this.K.length() > 0;
                        z3 = this.Y.length() > 0;
                        z4 = z3 && this.Z >= this.R;
                    }
                    if (z4) {
                        this.g.k("EARS no final in " + j3 + "ms - sent interim");
                        u("interim", true);
                    } else if (z3) {
                        this.g.k("EARS no final in " + j3 + "ms - interim older than speech, waiting");
                    } else if (z2) {
                        this.g.k("EARS no final in " + j3 + "ms - sent committed");
                        u("committed", false);
                    } else {
                        this.g.k("EARS no final in " + j3 + "ms - nothing heard");
                        synchronized (this.k0) {
                            this.o0 = 0L;
                            this.q0 = 0L;
                        }
                    }
                }
            }
        } else if (this.L != 0) {
            C6255nE2 c6255nE2 = (C6255nE2) AbstractC6552oM.L(this.E, this.i);
            if (c6255nE2 == null || !c6255nE2.c) {
                synchronized (this.K) {
                    string = this.K.toString();
                }
                long jLongValue2 = ((Number) this.h.a()).longValue();
                double dLongValue = ((Number) this.o.a()).longValue() / 700;
                Set set = AbstractC9206yF2.a;
                long j4 = this.N;
                long j5 = this.L;
                long j6 = this.M;
                long jLongValue3 = ((Number) this.n.a()).longValue();
                if (j5 != 0) {
                    if (j4 <= 0 || jLongValue2 - j4 < jLongValue3) {
                        if (jLongValue2 - Math.max(j5, j6) >= ((long) (AbstractC9316yf3.a(dLongValue, 1.0d) * (AbstractC9206yF2.b(string) ? 1500L : 900L)))) {
                            if (this.N > 0 || jLongValue2 - this.N < ((Number) this.n.a()).longValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (this.q0 > 0) {
                                j = this.R;
                            } else {
                                j = 0;
                            }
                            if (z || jLongValue2 - Math.max(this.L, Math.max(this.M, j)) >= this.n0) {
                                if (z) {
                                    str = "cap";
                                } else {
                                    str = "quiet";
                                }
                                u(str, false);
                            }
                        }
                    } else {
                        if (this.N > 0) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (this.q0 > 0) {
                            j = this.R;
                        } else {
                            j = 0;
                        }
                        if (z) {
                            if (z) {
                                str = "cap";
                            } else {
                                str = "quiet";
                            }
                            u(str, false);
                        } else {
                            if (z) {
                                str = "cap";
                            } else {
                                str = "quiet";
                            }
                            u(str, false);
                        }
                    }
                }
            } else {
                long jLongValue4 = ((Number) this.h.a()).longValue();
                boolean z6 = jLongValue4 - Math.max(this.L, this.M) < Math.max(250L, this.n0);
                boolean z7 = this.N > 0 && jLongValue4 - this.N >= ((Number) this.n.a()).longValue();
                if (!z6 || z7) {
                    u(z7 ? "cap" : "endpointed", false);
                }
            }
        }
        if (((Boolean) this.c.a()).booleanValue()) {
            this.G = ((Number) this.h.a()).longValue();
        }
        if (this.F) {
            this.a.b(bArr);
            return;
        }
        InterfaceC8130uE2 interfaceC8130uE2 = this.C;
        if (interfaceC8130uE2 != null && interfaceC8130uE2.a()) {
            interfaceC8130uE2.b(bArr);
            v(interfaceC8130uE2, bArr);
            return;
        }
        if (this.H == 0) {
            this.H = ((Number) this.h.a()).longValue();
        }
        if (((Number) this.h.a()).longValue() - this.H >= 4000) {
            t("not ready within 4000ms");
            this.a.b(bArr);
        }
    }

    @Override // defpackage.GM2
    public final void c() {
        this.a.c();
        if (this.F) {
            return;
        }
        if (AbstractC8070u13.b == null) {
            try {
                Context context = MayaApplication.O;
                if (MayaApplication.O != null) {
                    AbstractC8070u13.b = AbstractC8070u13.c;
                }
            } catch (Throwable unused) {
            }
        }
        y();
    }

    @Override // defpackage.GM2
    public final void close() {
        u("close", false);
        InterfaceC8130uE2 interfaceC8130uE2 = this.C;
        if (interfaceC8130uE2 != null) {
            interfaceC8130uE2.close();
        }
        this.C = null;
        this.a.close();
    }

    @Override // defpackage.GM2
    public final void d(String str, String str2, String str3, JSONObject jSONObject) {
        this.a.d(str, str2, str3, jSONObject);
    }

    @Override // defpackage.GM2
    public final void e() {
        this.a.e();
    }

    @Override // defpackage.GM2
    public final void f(byte[] bArr, boolean z) {
        this.a.f(bArr, z);
    }

    @Override // defpackage.GM2
    public final void g(String str) {
        this.a.g(str);
    }

    @Override // defpackage.GM2
    public final boolean h(String str, byte[] bArr) {
        return this.a.h(str, bArr);
    }

    @Override // defpackage.GM2
    public final void i(String str) {
        this.a.i(str);
    }

    @Override // defpackage.GM2
    public final void j() {
        this.a.j();
    }

    @Override // defpackage.GM2
    public final void k(String str) {
        this.a.k(str);
    }

    @Override // defpackage.GM2
    public final boolean l(String str) {
        return this.a.l(str);
    }

    @Override // defpackage.GM2
    public final void m(String str, byte[] bArr) {
        this.a.m(str, bArr);
    }

    /* JADX WARN: Code duplicated, block: B:65:0x012e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0132  */
    public final boolean r(C6523oE2 c6523oE2, String str, String str2) {
        String str3;
        Object nu1;
        Object nu2;
        String str4;
        Object nu3;
        if (!c6523oE2.g.compareAndSet(false, true)) {
            return false;
        }
        if (this.r0 == c6523oE2) {
            this.r0 = null;
        }
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0) {
            string = c6523oE2.a;
        }
        long jLongValue = ((Number) this.h.a()).longValue();
        long j = c6523oE2.d;
        long j2 = (j <= 0 || jLongValue < j) ? -1L : jLongValue - j;
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.g;
        String str5 = c6523oE2.b;
        int length = string.length();
        if (str2 != null) {
            str3 = " held_ms=" + (jLongValue - c6523oE2.c) + " words=" + str2;
        } else {
            str3 = "";
        }
        StringBuilder sbL = AbstractC0094Ax.l("EARS turn wait_ms=", j2, " via=", str5);
        sbL.append(" chars=");
        sbL.append(length);
        sbL.append(str3);
        interfaceC0139Bi0.k(sbL.toString());
        if (j2 >= 0) {
            try {
                this.w.k(Long.valueOf(j));
            } catch (Throwable unused) {
            }
        }
        InterfaceC0659Gi0 interfaceC0659Gi0 = this.B;
        if (interfaceC0659Gi0 != null) {
            try {
                nu1 = (Boolean) interfaceC0659Gi0.i(string, Long.valueOf(c6523oE2.e), Long.valueOf(c6523oE2.f));
                nu1.getClass();
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj = Boolean.TRUE;
            if (nu1 instanceof NU1) {
                nu1 = obj;
            }
            if (!((Boolean) nu1).booleanValue()) {
                return true;
            }
        }
        this.b.o(string);
        InterfaceC0659Gi0 interfaceC0659Gi1 = this.p;
        InterfaceC0139Bi0 interfaceC0139Bi1 = this.y;
        if (interfaceC0139Bi1 != null) {
            try {
                nu2 = (String) interfaceC0139Bi1.k(string);
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
            if (nu2 instanceof NU1) {
                nu2 = null;
            }
            str4 = (String) nu2;
        } else {
            str4 = null;
        }
        if (interfaceC0659Gi1 != null) {
            interfaceC0659Gi1.i(string, Long.valueOf(c6523oE2.e), Long.valueOf(c6523oE2.f));
        } else if (AbstractC2894ag3.b(c6523oE2.b, "close")) {
            try {
                InterfaceC0555Fi0 interfaceC0555Fi0 = this.A;
                nu3 = interfaceC0555Fi0 != null ? (Boolean) interfaceC0555Fi0.j(string, Long.valueOf(j2)) : null;
            } catch (Throwable th3) {
                nu3 = new NU1(th3);
            }
            if (!AbstractC2894ag3.b(nu3 instanceof NU1 ? null : nu3, Boolean.TRUE)) {
                GM2 gm2 = this.a;
                if (str4 != null) {
                    string = NK.g(string, "\n\n", str4);
                }
                gm2.i(string);
            }
        } else {
            GM2 gm3 = this.a;
            if (str4 != null) {
                string = NK.g(string, "\n\n", str4);
            }
            gm3.i(string);
        }
        return true;
    }

    public final boolean s() {
        if (!this.X && !this.F) {
            C6255nE2 c6255nE2 = (C6255nE2) AbstractC6552oM.L(this.E, this.i);
            if (c6255nE2 == null || !c6255nE2.c) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:159:0x026e A[EDGE_INSN: B:159:0x026e->B:160:0x028d BREAK  A[LOOP:4: B:152:0x023e->B:198:?]] */
    public final void t(String str) {
        EnumC7059qE2 enumC7059qE2;
        boolean z;
        String strF;
        String strE;
        List listQ0;
        Object objPrevious;
        EnumC5403k40 enumC5403k40;
        Object objPrevious2;
        if (this.F) {
            return;
        }
        this.F = true;
        PU1.g("STT fallback — audio back to the live model (", str, ")", this.g);
        InterfaceC8130uE2 interfaceC8130uE2 = this.C;
        if (interfaceC8130uE2 != null) {
            interfaceC8130uE2.close();
        }
        EnumC5403k40 enumC5403k41 = null;
        this.C = null;
        int i = this.s0;
        int i2 = i == 0 ? -1 : AbstractC6791pE2.a[AbstractC0094Ax.C(i)];
        if (i2 == -1) {
            enumC7059qE2 = EnumC7059qE2.R;
        } else if (i2 == 1) {
            enumC7059qE2 = EnumC7059qE2.O;
        } else if (i2 == 2) {
            enumC7059qE2 = EnumC7059qE2.P;
        } else if (i2 != 3) {
            if (i2 != 4) {
                throw new C6288nN();
            }
            enumC7059qE2 = EnumC7059qE2.R;
        } else {
            enumC7059qE2 = EnumC7059qE2.Q;
        }
        List list = this.i;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (AbstractC2894ag3.b(((C6255nE2) it.next()).a, "deepgram")) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (enumC7059qE2 != EnumC7059qE2.O) {
            synchronized (this.D) {
                listQ0 = AbstractC6552oM.q0(this.D);
            }
            ListIterator listIterator = listQ0.listIterator(listQ0.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!AbstractC2894ag3.b(((C5911ly1) objPrevious).O, "deepgram"));
            C5911ly1 c5911ly1 = (C5911ly1) objPrevious;
            String str2 = c5911ly1 != null ? (String) c5911ly1.P : null;
            if (str2 == null) {
                str2 = "";
            }
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            if (AbstractC5868ln2.x(lowerCase, "401", false) || AbstractC5868ln2.x(lowerCase, "unauthorized", false) || AbstractC5868ln2.x(lowerCase, "invalid credentials", false)) {
                enumC5403k40 = EnumC5403k40.DEEPGRAM_KEY;
            } else {
                ListIterator listIterator2 = listQ0.listIterator(listQ0.size());
                do {
                    if (!listIterator2.hasPrevious()) {
                        objPrevious2 = null;
                        break;
                    }
                    objPrevious2 = listIterator2.previous();
                } while (!AbstractC2894ag3.b(((C5911ly1) objPrevious2).O, "device"));
                C5911ly1 c5911ly2 = (C5911ly1) objPrevious2;
                String str3 = c5911ly2 != null ? (String) c5911ly2.P : null;
                String lowerCase2 = (str3 != null ? str3 : "").toLowerCase(Locale.ROOT);
                if (AbstractC5868ln2.x(lowerCase2, "does not have this language", false) || AbstractC5868ln2.x(lowerCase2, "language not supported", false)) {
                    enumC5403k40 = EnumC5403k40.PHONE_LANGUAGE;
                } else if (AbstractC5868ln2.x(lowerCase2, "returned nothing for speech", false) || AbstractC5868ln2.x(lowerCase2, "never finished a session", false)) {
                    enumC5403k40 = EnumC5403k40.PHONE_DEAF;
                } else if (!listQ0.isEmpty()) {
                    if (!listQ0.isEmpty()) {
                        Iterator it2 = listQ0.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                String lowerCase3 = ((String) ((C5911ly1) it2.next()).P).toLowerCase(Locale.ROOT);
                                if (!AbstractC5868ln2.x(lowerCase3, "unable to resolve host", false) && !AbstractC5868ln2.x(lowerCase3, "no address associated", false) && !AbstractC5868ln2.x(lowerCase3, "network is unreachable", false) && !AbstractC5868ln2.x(lowerCase3, "needs a network", false) && !AbstractC5868ln2.x(lowerCase3, "failed to connect", false)) {
                                    enumC5403k40 = null;
                                }
                            }
                        }
                    }
                    enumC5403k40 = EnumC5403k40.OFFLINE;
                } else {
                    enumC5403k40 = null;
                }
            }
            if (enumC5403k40 != null && enumC5403k40 != EnumC5403k40.OFFLINE) {
                enumC5403k41 = enumC5403k40;
            }
        }
        if (enumC5403k41 != null) {
            this.g.k("STT advice=" + enumC5403k41.O);
            InterfaceC0139Bi0 interfaceC0139Bi0 = this.d;
            String str4 = this.j;
            int iOrdinal = enumC5403k41.ordinal();
            if (iOrdinal == 0) {
                strE = AbstractC6079mb1.e("Deepgram ki key galat hai ya expire ho gayi (401) — ", str4, ". Settings → Voice engine me nayi Deepgram key daalo.");
            } else if (iOrdinal == 1) {
                strE = AbstractC6079mb1.e("Phone ke recogniser me is bhasha ki speech nahi hai — ", str4, ". Google app / Speech Services update karo, ya Settings → Voice engine me Deepgram key daalo.");
            } else if (iOrdinal == 2) {
                strE = AbstractC6079mb1.e("Phone ka recogniser kuch sun nahi pa raha — ", str4, ". Settings → Voice engine me Deepgram ki key daalo (free milti hai), wo zyada achha sunta hai.");
            } else {
                if (iOrdinal != 3) {
                    throw new C6288nN();
                }
                strE = AbstractC6079mb1.e("Internet nahi mil raha, isliye speech-to-text nahi chal raha — ", str4, ".");
            }
            interfaceC0139Bi0.k(strE);
            try {
                this.f.k(enumC5403k41);
            } catch (Throwable unused) {
            }
        }
        if (enumC5403k41 == null && (enumC7059qE2 == EnumC7059qE2.P || enumC7059qE2 == EnumC7059qE2.Q)) {
            List list2 = this.i;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                C6255nE2 c6255nE2 = (C6255nE2) obj;
                if (!AbstractC2894ag3.b(c6255nE2.a, "gemini") && !AbstractC2894ag3.b(c6255nE2.a, "deepgram")) {
                    arrayList.add(obj);
                }
            }
            InterfaceC0139Bi0 interfaceC0139Bi1 = this.d;
            if (true ^ arrayList.isEmpty()) {
                strF = AbstractC6079mb1.f("Koi bhi speech-to-text abhi chal nahi raha (", AbstractC6552oM.Q(this.i, ", ", null, null, new C2316Wg2(this, 12), 30), " try kiye) — ", this.j, ".");
                break;
            }
            List list3 = this.i;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator it3 = list3.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (AbstractC2894ag3.b(((C6255nE2) it3.next()).a, "gemini")) {
                            if (z) {
                                strF = AbstractC6079mb1.e("Google aur Deepgram, dono speech-to-text abhi chal nahi rahe — ", this.j, ".");
                                break;
                            } else {
                                strF = AbstractC1258Mc0.j("Google ka speech-to-text abhi chal nahi raha — ", this.j, ". Fix: ", this.k);
                                break;
                            }
                        }
                    } else {
                        strF = AbstractC6079mb1.f("Koi bhi speech-to-text abhi chal nahi raha (", AbstractC6552oM.Q(this.i, ", ", null, null, new C2316Wg2(this, 12), 30), " try kiye) — ", this.j, ".");
                        break;
                    }
                }
            } else {
                strF = AbstractC6079mb1.f("Koi bhi speech-to-text abhi chal nahi raha (", AbstractC6552oM.Q(this.i, ", ", null, null, new C2316Wg2(this, 12), 30), " try kiye) — ", this.j, ".");
                break;
            }
            interfaceC0139Bi1.k(strF);
        }
        this.e.j(enumC7059qE2, Boolean.valueOf(z));
    }

    public final void u(String str, boolean z) {
        String string;
        boolean z2;
        Object nu1;
        C7131qW2 c7131qW2;
        Object nu2;
        C7131qW2 c7131qW3;
        C6523oE2 c6523oE2 = this.r0;
        if (c6523oE2 != null) {
            r(c6523oE2, c6523oE2.a, "overtaken");
        }
        long jLongValue = ((Number) this.h.a()).longValue();
        synchronized (this.K) {
            String str2 = "";
            if (z) {
                try {
                    if (this.Y.length() > 0) {
                        str2 = this.Y;
                        if (this.K.length() > 0) {
                            this.K.append(' ');
                        }
                        this.K.append(this.Y);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            string = AbstractC5868ln2.s0(this.K.toString()).toString();
            this.K.setLength(0);
            this.Y = "";
            if (str2.length() > 0 && string.length() > 0) {
                this.d0 = str2;
                this.e0 = jLongValue;
            }
            z2 = this.b0.length() > 0;
            this.b0 = "";
            this.a0++;
        }
        this.c0 = 0L;
        long j = this.i0 > 0 ? this.i0 - this.j0 : 0L;
        this.i0 = 0L;
        this.g0 = 0;
        this.h0 = 0;
        long j2 = this.R;
        long j3 = this.S;
        this.R = 0L;
        this.S = 0L;
        this.L = 0L;
        this.M = 0L;
        this.N = 0L;
        this.W = 0L;
        this.J = false;
        synchronized (this.k0) {
            this.l0++;
            I60 i60 = this.P;
            synchronized (i60) {
                i60.e = 3;
                i60.f = 0L;
            }
            this.n0 = 0L;
            this.o0 = 0L;
            this.q0 = 0L;
        }
        this.m0 = "";
        if (string.length() == 0) {
            if (!z2 || (c7131qW3 = this.s) == null) {
                return;
            }
            c7131qW3.t("nothing");
            return;
        }
        if (j2 > 0) {
            j = j2;
        }
        InterfaceC0555Fi0 interfaceC0555Fi0 = this.x;
        if (interfaceC0555Fi0 != null) {
            try {
                nu1 = (Boolean) interfaceC0555Fi0.j(string, Long.valueOf(j));
                nu1.getClass();
            } catch (Throwable th2) {
                nu1 = new NU1(th2);
            }
            Object obj = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj;
            }
            if (((Boolean) nu1).booleanValue()) {
                this.g.k("EARS own voice dropped chars=" + string.length() + " via=" + str);
                if (z2 && (c7131qW2 = this.s) != null) {
                    c7131qW2.t("own_voice");
                }
                try {
                    InterfaceC8130uE2 interfaceC8130uE2 = this.C;
                    if (interfaceC8130uE2 != null) {
                        interfaceC8130uE2.d(string, null);
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
        }
        C6523oE2 c6523oE3 = new C6523oE2(string, str, jLongValue, j, j3, j2);
        this.r0 = c6523oE3;
        if (!str.equals("close")) {
            try {
                InterfaceC8130uE2 interfaceC8130uE3 = this.C;
                nu2 = interfaceC8130uE3 != null ? Boolean.valueOf(interfaceC8130uE3.d(string, new C0317Da2(this, c6523oE3, string, 12))) : null;
            } catch (Throwable th3) {
                nu2 = new NU1(th3);
            }
            if (nu2 instanceof NU1) {
                nu2 = null;
            }
            if (AbstractC2894ag3.b(nu2, Boolean.TRUE)) {
                return;
            }
        }
        r(c6523oE3, string, null);
    }

    public final void v(InterfaceC8130uE2 interfaceC8130uE2, byte[] bArr) throws Throwable {
        long j;
        boolean z;
        D63 d63A;
        String str;
        long jMax;
        boolean z2;
        if (!s()) {
            return;
        }
        long jC = AbstractC9316yf3.c(bArr.length / 32, 1L);
        this.Q += jC;
        boolean z3 = ((Boolean) this.c.a()).booleanValue() && !this.J;
        C3180bk2 c3180bk2 = this.O;
        boolean z4 = !z3;
        c3180bk2.getClass();
        double d = 0.0d;
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 1;
            if (i3 >= bArr.length) {
                break;
            }
            int i4 = (bArr[i] & 255) | (bArr[i3] << 8);
            d += (double) (i4 * i4);
            i2++;
            i += 2;
        }
        float fH = i2 != 0 ? AbstractC9316yf3.h((float) (Math.sqrt(d / ((double) i2)) / 32768.0d), 0.0f, 1.0f) : 0.0f;
        long jC2 = AbstractC9316yf3.c(bArr.length / 32, 1L);
        float fMax = Math.max(0.012f, c3180bk2.d * 3.0f);
        float fMax2 = Math.max(0.008f, c3180bk2.d * 1.8f);
        if (c3180bk2.a) {
            j = 0;
            if (fH >= fMax2) {
                c3180bk2.c = 0L;
                if (c3180bk2.b(fH, jC2, false) && z4) {
                    c3180bk2.d = AbstractC9316yf3.h((c3180bk2.f + c3180bk2.g) / 2.0f, 0.002f, 0.08f);
                    c3180bk2.a = false;
                    j = 0;
                    c3180bk2.b = 0L;
                    c3180bk2.e = 0L;
                    jC2 = 0;
                } else {
                    j = 0;
                }
                z = false;
            } else {
                long j2 = c3180bk2.c + jC2;
                c3180bk2.c = j2;
                c3180bk2.e = 0L;
                if (j2 >= 300) {
                    z = false;
                    c3180bk2.a = false;
                    c3180bk2.b = 0L;
                    if (z4) {
                        c3180bk2.a(fH);
                    }
                } else {
                    z = false;
                }
                jC2 = 0;
            }
        } else {
            if (fH >= fMax) {
                long j3 = c3180bk2.b + jC2;
                c3180bk2.b = j3;
                if (j3 >= 150) {
                    c3180bk2.a = true;
                    c3180bk2.c = 0L;
                    c3180bk2.b = 0L;
                    c3180bk2.b(fH, jC2, true);
                    z = false;
                    jC2 = j3;
                    j = 0;
                } else {
                    jC2 = 0;
                }
            } else {
                jC2 = 0;
                c3180bk2.b = 0L;
                if (z4) {
                    c3180bk2.a(fH);
                }
            }
            j = jC2;
            z = false;
        }
        long jLongValue = ((Number) this.h.a()).longValue();
        if (jC2 > j) {
            this.R = jLongValue;
            if (this.S == j) {
                this.S = jLongValue - jC;
            }
            if (!z3) {
                this.U = true;
            }
        }
        this.P.g = ((Number) this.l.a()).longValue();
        I60 i60 = this.P;
        boolean z5 = jC2 > j ? true : z;
        long j4 = this.Q;
        synchronized (i60) {
            try {
                int iC = AbstractC0094Ax.C(i60.b);
                try {
                    if (iC != 0) {
                        if (iC != 1) {
                            if (iC == 2) {
                                if (z5) {
                                    i60.b = 2;
                                    i60.d = j4;
                                } else {
                                    long j5 = j4 - i60.d;
                                    long j6 = i60.f;
                                    double dB = j6 > 0 ? j6 : i60.b();
                                    if (j5 >= dB) {
                                        d63A = i60.a(dB, j5);
                                    }
                                }
                            }
                        } else if (z5) {
                            i60.d = j4;
                        } else {
                            i60.b = 3;
                        }
                        d63A = F60.k;
                    } else if (z5) {
                        i60.b = 2;
                        i60.c = j4 - AbstractC9316yf3.c(jC2, 0L);
                        i60.d = j4;
                        d63A = G60.k;
                    } else {
                        d63A = F60.k;
                    }
                    if (this.s != null) {
                        if (jC2 > j) {
                            synchronized (this.K) {
                                z2 = this.b0.length() > 0;
                            }
                            if (z2) {
                                this.c0 += jC2;
                                if (this.c0 >= 200) {
                                    z();
                                }
                            }
                        } else {
                            x(jLongValue);
                        }
                    }
                    if (d63A instanceof G60) {
                        this.T = jLongValue;
                        this.U = z4;
                        if (!z3) {
                            long j7 = this.o0;
                            if (j7 != 0) {
                                this.o0 = 0L;
                                long j8 = (jLongValue - j7) + this.p0;
                                long jF = AbstractC9316yf3.f((long) (j8 * 1.5d), Math.max(this.u.c().d, ((Number) this.m.a()).longValue()));
                                synchronized (this.k0) {
                                    this.q0 = Math.max(this.q0, jF);
                                    jMax = Math.max(this.n0, this.q0);
                                    this.n0 = jMax;
                                    this.P.c(jMax);
                                }
                                InterfaceC0139Bi0 interfaceC0139Bi0 = this.g;
                                StringBuilder sbA = AbstractC2868ab2.a(j8, "EARS resumed broke_ms=", " hold_ms=");
                                sbA.append(jMax);
                                interfaceC0139Bi0.k(sbA.toString());
                            }
                        }
                    }
                    if (d63A instanceof H60) {
                        if (!this.U && this.V < this.T) {
                            InterfaceC0139Bi0 interfaceC0139Bi1 = this.g;
                            H60 h60 = (H60) d63A;
                            long j9 = h60.l;
                            long j10 = h60.m;
                            long j11 = h60.k;
                            StringBuilder sbA2 = AbstractC2868ab2.a(j9, "EARS endpoint silence_ms=", " base=");
                            sbA2.append(j10);
                            sbA2.append(" speech_ms=");
                            sbA2.append(j11);
                            sbA2.append(" - heard only while she spoke, no words: not flushed");
                            interfaceC0139Bi1.k(sbA2.toString());
                            return;
                        }
                        InterfaceC0139Bi0 interfaceC0139Bi2 = this.g;
                        H60 h61 = (H60) d63A;
                        long j12 = h61.l;
                        long j13 = h61.m;
                        int iC2 = AbstractC0094Ax.C(h61.o);
                        if (iC2 == 0) {
                            str = "complete";
                        } else if (iC2 == 1) {
                            str = "incomplete";
                        } else {
                            if (iC2 != 2) {
                                throw new C6288nN();
                            }
                            str = "neutral";
                        }
                        long j14 = h61.n;
                        long j15 = h61.p;
                        String str2 = this.m0;
                        long j16 = h61.k;
                        StringBuilder sbA3 = AbstractC2868ab2.a(j12, "EARS endpoint silence_ms=", " base=");
                        sbA3.append(j13);
                        sbA3.append(" hint=");
                        sbA3.append(str);
                        PU1.h(sbA3, " limit_ms=", j14, " model_ms=");
                        sbA3.append(j15);
                        sbA3.append(" ");
                        sbA3.append(str2);
                        sbA3.append(" speech_ms=");
                        sbA3.append(j16);
                        interfaceC0139Bi2.k(sbA3.toString());
                        this.o0 = jLongValue;
                        this.p0 = h61.l;
                        this.W = jLongValue;
                        boolean zFlush = interfaceC8130uE2.flush();
                        this.g.k("EARS flush sent=" + zFlush);
                        if (zFlush) {
                            this.q.a();
                        }
                        if (zFlush) {
                            return;
                        }
                        this.W = 0L;
                        this.X = true;
                    }
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0067  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069 A[Catch: all -> 0x00aa, TryCatch #1 {, blocks: (B:19:0x002a, B:21:0x003f, B:24:0x0048, B:33:0x0061, B:40:0x0084, B:36:0x0069, B:39:0x0070, B:29:0x0055, B:45:0x0096, B:48:0x009f), top: B:64:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:38:0x006f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070 A[Catch: all -> 0x00aa, TryCatch #1 {, blocks: (B:19:0x002a, B:21:0x003f, B:24:0x0048, B:33:0x0061, B:40:0x0084, B:36:0x0069, B:39:0x0070, B:29:0x0055, B:45:0x0096, B:48:0x009f), top: B:64:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0092  */
    /* JADX WARN: Code duplicated, block: B:43:0x0093  */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x0070, please report this as an issue */
    public final void x(long j) {
        int i;
        String string;
        C7131qW2 c7131qW2 = this.s;
        if (c7131qW2 == null || !s() || ((Boolean) this.c.a()).booleanValue()) {
            return;
        }
        I60 i60 = this.P;
        synchronized (i60) {
            i = i60.b;
        }
        if (i == 2) {
            return;
        }
        synchronized (this.K) {
            long j2 = this.R;
            String string2 = this.K.toString();
            String str = this.Y;
            long j3 = this.Z;
            long j4 = this.L;
            String str2 = null;
            if (j2 > 0 && j - j2 >= 250) {
                if (!AbstractC8011tn2.o(str)) {
                    if (j3 >= j2) {
                        if (AbstractC8011tn2.o(string2)) {
                            string2 = str;
                        } else if (AbstractC8011tn2.o(str)) {
                            string2 = string2 + " " + str;
                        }
                        string = AbstractC5868ln2.s0(string2).toString();
                        if (string.length() == 0) {
                            str2 = string;
                        }
                    }
                } else if ((!AbstractC8011tn2.o(string2)) && j4 >= j2) {
                    if (AbstractC8011tn2.o(string2)) {
                        string2 = str;
                    } else if (AbstractC8011tn2.o(str)) {
                        string2 = string2 + " " + str;
                    }
                    string = AbstractC5868ln2.s0(string2).toString();
                    if (string.length() == 0) {
                        str2 = string;
                    }
                }
            }
            if (str2 != null && !str2.equals(this.b0)) {
                this.b0 = str2;
                this.c0 = 0L;
                c7131qW2.s(this.a0, str2);
            }
        }
    }

    public final void y() {
        C6255nE2 c6255nE2 = (C6255nE2) AbstractC6552oM.L(this.E, this.i);
        if (c6255nE2 == null) {
            t("no transcriber left");
            return;
        }
        this.H = ((Number) this.h.a()).longValue();
        this.I = 0;
        this.X = false;
        InterfaceC8130uE2 interfaceC8130uE2 = (InterfaceC8130uE2) c6255nE2.d.k(this.f0);
        interfaceC8130uE2.c();
        this.C = interfaceC8130uE2;
    }

    public final void z() {
        boolean z;
        C7131qW2 c7131qW2;
        synchronized (this.K) {
            z = this.b0.length() > 0;
            this.b0 = "";
        }
        this.c0 = 0L;
        if (!z || (c7131qW2 = this.s) == null) {
            return;
        }
        c7131qW2.t("resumed");
    }
}
