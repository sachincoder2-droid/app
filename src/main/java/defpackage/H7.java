package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class H7 implements GM2 {
    public final List A;
    public volatile boolean A0;
    public final C3639dU B;
    public volatile String B0;
    public final Object C;
    public volatile boolean C0;
    public final I7 D;
    public volatile InterfaceC0035Ai0 D0;
    public final C8890x5 E;
    public volatile long E0;
    public final String F;
    public C9431z6 F0;
    public final ArrayDeque G;
    public volatile C8895x6 G0;
    public final ArrayDeque H;
    public final C4636hB1 I;
    public C5911ly1 J;
    public volatile long K;
    public volatile long L;
    public final C7131qW2 M;
    public volatile long N;
    public int O;
    public boolean P;
    public long Q;
    public final MC2 R;
    public final LinkedHashSet S;
    public final AtomicBoolean T;
    public volatile String U;
    public final LinkedHashSet V;
    public final Set W;
    public volatile F6 X;
    public C8359v6 Y;
    public int Z;
    public final C4815hs a;
    public int a0;
    public final C3816e8 b;
    public final ArrayDeque b0;
    public final InterfaceC0035Ai0 c;
    public final StringBuilder c0;
    public final InterfaceC0035Ai0 d;
    public final C2053Tt d0;
    public final AW2 e;
    public final ConcurrentHashMap e0;
    public final List f;
    public final ConcurrentHashMap f0;
    public final List g;
    public final Set g0;
    public final InterfaceC0139Bi0 h;
    public boolean h0;
    public final String i;
    public volatile boolean i0;
    public final InterfaceC0139Bi0 j;
    public volatile boolean j0;
    public final FM2 k;
    public volatile String k0;
    public final InterfaceC0659Gi0 l;
    public volatile YJ1 l0;
    public final boolean m;
    public volatile boolean m0;
    public final OH0 n;
    public int n0;
    public final boolean o;
    public final ArrayList o0;
    public final InterfaceC0139Bi0 p;
    public C9163y6 p0;
    public final InterfaceC0555Fi0 q;
    public volatile String q0;
    public final InterfaceC0139Bi0 r;
    public volatile byte[] r0;
    public final long s;
    public volatile long s0;
    public final InterfaceC0035Ai0 t;
    public volatile boolean t0;
    public final InterfaceC0035Ai0 u;
    public volatile String u0;
    public final InterfaceC0555Fi0 v;
    public int v0;
    public final boolean w;
    public int w0;
    public final InterfaceC0035Ai0 x;
    public boolean x0;
    public final boolean y;
    public final ArrayList y0;
    public final C8711wQ z;
    public final C5763lP2 z0;

    public H7(C4815hs c4815hs, C3816e8 c3816e8, W91 w91, C6727p1 c6727p1, JSONArray jSONArray, AW2 aw2, ArrayList arrayList, ArrayList arrayList2, C2862aa1 c2862aa1, String str, C2862aa1 c2862aa2, C9021xa1 c9021xa1, C8217ua1 c8217ua1, X91 x91, boolean z, YJ1 yj1, boolean z2, OH0 oh0, boolean z3, C2862aa1 c2862aa3, Y91 y91, C8890x5 c8890x5, Z91 z91, C7146qa1 c7146qa1, boolean z4, boolean z5, C8711wQ c8711wQ, List list) {
        List listM0;
        C6724p01 c6724p01 = C6724p01.p0;
        EZ0 ez0 = EZ0.Y;
        C7792t c7792t = C7792t.X;
        this.a = c4815hs;
        this.b = c3816e8;
        this.c = w91;
        this.d = c6727p1;
        this.e = aw2;
        this.f = arrayList;
        this.g = arrayList2;
        this.h = c2862aa1;
        this.i = str;
        this.j = c2862aa2;
        this.k = c9021xa1;
        this.l = x91;
        this.m = z2;
        this.n = oh0;
        this.o = z3;
        this.p = c2862aa3;
        this.q = y91;
        this.r = c6724p01;
        this.s = 5000L;
        this.t = ez0;
        this.u = z91;
        this.v = c7146qa1;
        this.w = z4;
        this.x = c7792t;
        this.y = z5;
        this.z = c8711wQ;
        this.A = list;
        C3639dU c3639dUD = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
        this.B = c3639dUD;
        this.C = new Object();
        boolean z6 = false;
        I7 i7 = new I7(new C7398rW2(c3816e8), 0, 0, 14);
        this.D = i7;
        C8890x5 c8890x6 = (c8890x5 == null || !c3816e8.f) ? null : c8890x5;
        this.E = c8890x6;
        this.F = c8890x6 != null ? c3816e8.b("attendSilent") : "";
        this.G = new ArrayDeque();
        if ((c8890x6 != null ? (InterfaceC2721a3) c8890x6.d : null) != null) {
            i7.g = new C8091u6(this, 0);
        }
        this.H = new ArrayDeque();
        this.I = new C4636hB1(1, false);
        this.M = new C7131qW2(18);
        MC2 mc2 = new MC2(jSONArray, new C8091u6(this, 4));
        mc2.a(arrayList, true);
        synchronized (mc2) {
            int iC = 120 - mc2.c();
            listM0 = iC <= 0 ? Q50.O : AbstractC6552oM.m0(iC, mc2.b(arrayList2));
        }
        mc2.a(AbstractC6552oM.m0(15, listM0), false);
        synchronized (mc2) {
            if (!mc2.k) {
                mc2.k = true;
            }
        }
        this.R = mc2;
        this.S = new LinkedHashSet();
        this.T = new AtomicBoolean(false);
        this.V = new LinkedHashSet();
        this.W = Collections.newSetFromMap(new ConcurrentHashMap());
        this.Z = -1;
        this.b0 = new ArrayDeque();
        this.c0 = new StringBuilder();
        this.d0 = Og3.a(-1, 0, 6);
        this.e0 = new ConcurrentHashMap();
        this.f0 = new ConcurrentHashMap();
        this.g0 = Collections.newSetFromMap(new ConcurrentHashMap());
        Boolean bool = c4815hs.k;
        this.i0 = bool != null ? bool.booleanValue() : z;
        this.k0 = "";
        this.l0 = yj1;
        if (yj1 != null && c3816e8.d) {
            z6 = true;
        }
        this.m0 = z6;
        this.o0 = new ArrayList();
        this.q0 = "";
        this.y0 = new ArrayList();
        Object objJ = c8217ua1.j(c3639dUD, new C8091u6(this, 1));
        C5763lP2 c5763lP2 = new C5763lP2();
        c5763lP2.a = objJ;
        c5763lP2.c = Boolean.valueOf(((C5495kP2) objJ).f).booleanValue();
        this.z0 = c5763lP2;
        this.A0 = ((C5495kP2) c5763lP2.a).h;
        this.B0 = k0().a;
        AbstractC7186qi1.a.c = s0();
    }

    public static final void D(H7 h7, String str, String str2, int i) {
        h7.getClass();
        String strA = AbstractC8698wM2.a(str);
        if (strA == null) {
            return;
        }
        h7.r.k(AbstractC3708dj.l(AbstractC0094Ax.n("AGENTIC image swallowed silently (marker=", strA, " model=", str2, " round="), i, "): the request was accepted and the reply quotes the provider's placeholder; vision off"));
        h7.h0();
    }

    public static final void E(H7 h7, C8711wQ c8711wQ, String str) {
        Boolean boolL;
        if (h7.t0) {
            return;
        }
        try {
            synchronized (c8711wQ) {
                boolL = c8711wQ.l(str);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            h7.r.k("AGENTIC plan sight failed: ".concat(e2.getClass().getSimpleName()));
            boolL = null;
        }
        if (boolL != null) {
            boolean zBooleanValue = boolL.booleanValue();
            if (AbstractC8011tn2.o(str)) {
                str = c8711wQ.h();
            }
            if (h7.t0 || zBooleanValue == h7.i0) {
                return;
            }
            if (zBooleanValue && h7.j0) {
                PU1.g("AGENTIC plan sight model=", str, " sees=true - kept off: a picture was refused in this session", h7.r);
                return;
            }
            h7.r.k("AGENTIC plan sight model=" + str + " sees=" + zBooleanValue + " - taken on");
            h7.J0(zBooleanValue, h7.l0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004b  */
    /* JADX WARN: Code duplicated, block: B:24:0x004d A[Catch: all -> 0x00ac, TRY_LEAVE, TryCatch #2 {, blocks: (B:21:0x0043, B:24:0x004d), top: B:64:0x0043 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x005b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0069 A[LOOP:0: B:19:0x0040->B:30:0x0069, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x0043 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0083 -> B:68:0x0086). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object F(defpackage.H7 r11, defpackage.InterfaceC4174fU r12) {
        /*
            r11.getClass()
            boolean r0 = r12 instanceof defpackage.C3544d7
            if (r0 == 0) goto L16
            r0 = r12
            d7 r0 = (defpackage.C3544d7) r0
            int r1 = r0.V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.V = r1
            goto L1b
        L16:
            d7 r0 = new d7
            r0.<init>(r11, r12)
        L1b:
            java.lang.Object r12 = r0.T
            XU r1 = defpackage.XU.O
            int r2 = r0.V
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L3d
            if (r2 != r5) goto L35
            y6 r11 = r0.S
            H7 r2 = r0.R
            defpackage.Gg3.i(r12)     // Catch: java.util.concurrent.CancellationException -> L33
            r10 = r2
            r2 = r11
            r11 = r10
            goto L86
        L33:
            r12 = move-exception
            goto L99
        L35:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3d:
            defpackage.Gg3.i(r12)
        L40:
            java.lang.Object r12 = r11.C
            monitor-enter(r12)
            java.util.ArrayList r2 = r11.o0     // Catch: java.lang.Throwable -> Lac
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> Lac
            if (r2 == 0) goto L4d
            r2 = r3
            goto L55
        L4d:
            java.util.ArrayList r2 = r11.o0     // Catch: java.lang.Throwable -> Lac
            java.lang.Object r2 = r2.remove(r4)     // Catch: java.lang.Throwable -> Lac
            y6 r2 = (defpackage.C9163y6) r2     // Catch: java.lang.Throwable -> Lac
        L55:
            monitor-exit(r12)
            if (r2 != 0) goto L5b
            UG2 r1 = defpackage.UG2.a
            goto L85
        L5b:
            long r6 = java.lang.System.currentTimeMillis()
            long r8 = r2.d
            long r6 = r6 - r8
            r8 = 60000(0xea60, double:2.9644E-319)
            int r12 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r12 <= 0) goto L79
            Bi0 r12 = r11.r
            int r2 = r2.c
            java.lang.String r2 = defpackage.AbstractC7896tN0.d(r2)
            java.lang.String r6 = "AGENTIC eyes: a "
            java.lang.String r7 = " picture waited too long to be looked at - dropped unseen"
            defpackage.PU1.g(r6, r2, r7, r12)
            goto L40
        L79:
            r0.R = r11     // Catch: java.util.concurrent.CancellationException -> L95
            r0.S = r2     // Catch: java.util.concurrent.CancellationException -> L95
            r0.V = r5     // Catch: java.util.concurrent.CancellationException -> L95
            java.lang.String r12 = r11.q0(r2, r0)     // Catch: java.util.concurrent.CancellationException -> L95
            if (r12 != r1) goto L86
        L85:
            return r1
        L86:
            java.lang.String r12 = (java.lang.String) r12     // Catch: java.util.concurrent.CancellationException -> L95
            java.lang.Object r2 = r11.C
            monitor-enter(r2)
            I7 r6 = r11.D     // Catch: java.lang.Throwable -> L92
            r6.m(r12, r3)     // Catch: java.lang.Throwable -> L92
            monitor-exit(r2)
            goto L40
        L92:
            r11 = move-exception
            monitor-exit(r2)
            throw r11
        L95:
            r12 = move-exception
            r10 = r2
            r2 = r11
            r11 = r10
        L99:
            java.lang.Object r0 = r2.C
            monitor-enter(r0)
            boolean r1 = r2.m0     // Catch: java.lang.Throwable -> La6
            if (r1 == 0) goto La8
            java.util.ArrayList r1 = r2.o0     // Catch: java.lang.Throwable -> La6
            r1.add(r4, r11)     // Catch: java.lang.Throwable -> La6
            goto La8
        La6:
            r11 = move-exception
            goto Laa
        La8:
            monitor-exit(r0)
            throw r12
        Laa:
            monitor-exit(r0)
            throw r11
        Lac:
            r11 = move-exception
            monitor-exit(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.H7.F(H7, fU):java.lang.Object");
    }

    public static void F0(F6 f6, String str) {
        C7398rW2 c7398rW2 = f6.E;
        synchronized (c7398rW2) {
            if (str.length() == 0) {
                str = "";
            } else if (((StringBuilder) c7398rW2.P).length() != 0 || AbstractC5868ln2.K(str, '[', 0, false, 6) >= 0) {
                ((StringBuilder) c7398rW2.P).append(str);
                str = c7398rW2.q(false);
            } else {
                c7398rW2.R = Character.valueOf(AbstractC5868ln2.N(str));
            }
        }
        if (str.length() == 0) {
            return;
        }
        String strA = f6.D.a(str);
        if (strA.length() == 0) {
            return;
        }
        C0766Hj c0766Hj = f6.B;
        if (c0766Hj != null) {
            strA = c0766Hj.a(strA);
        }
        if (strA.length() > 0) {
            f6.d.c(strA);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public static final C2881ae0 G(H7 h7, F6 f6, int i) {
        boolean z;
        int i2 = 0;
        if (h7.n == null) {
            Set set = C8658wC2.a;
            String str = f6.q;
            if (C8658wC2.b(str, C8658wC2.d(str))) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        return new C2881ae0(new C9431z6(z), new C3811e7(h7, i, i2));
    }

    public static void G0(F6 f6) {
        String strQ;
        C7398rW2 c7398rW2 = f6.E;
        synchronized (c7398rW2) {
            try {
                strQ = ((StringBuilder) c7398rW2.P).length() == 0 ? "" : c7398rW2.q(true);
            } catch (Throwable th) {
                throw th;
            }
        }
        String strA = strQ.length() == 0 ? "" : f6.D.a(strQ);
        C0766Hj c0766Hj = f6.D;
        c0766Hj.getClass();
        LQ1 lq1 = GL0.a;
        StringBuilder sb = c0766Hj.b;
        String strA2 = GL0.a(sb.toString());
        sb.setLength(0);
        c0766Hj.c = false;
        String strConcat = strA.concat(strA2);
        if (strConcat.length() == 0) {
            strConcat = "";
        } else {
            C0766Hj c0766Hj2 = f6.B;
            if (c0766Hj2 != null) {
                strConcat = c0766Hj2.a(strConcat);
            }
        }
        C0766Hj c0766Hj3 = f6.B;
        String strB = c0766Hj3 != null ? c0766Hj3.b() : null;
        if (strB == null) {
            strB = "";
        }
        String strConcat2 = strConcat.concat(strB);
        if (strConcat2.length() > 0) {
            f6.d.c(strConcat2);
        }
    }

    public static final void H(H7 h7, F6 f6, String str, String str2) {
        boolean zJ;
        h7.getClass();
        f6.t.setLength(0);
        synchronized (h7.C) {
            try {
                Object obj = f6.f;
                zJ = obj != null ? h7.D.j((JSONObject) obj) : false;
                h7.W(str, f6.q);
                if (str.equals("attendAside")) {
                    h7.P = true;
                    h7.Q = System.currentTimeMillis();
                } else if (f6.j > 0) {
                    h7.O--;
                    h7.P = f6.k;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        InterfaceC0139Bi0 interfaceC0139Bi0 = h7.r;
        StringBuilder sbL = AbstractC1329Mu.l("ATTEND ", f6.q.length(), str.equals("attendAside") ? "silent by=llm" : "overheard", " chars=", " via=");
        sbL.append(str2);
        sbL.append(" taken_back=");
        sbL.append(zJ);
        interfaceC0139Bi0.k(sbL.toString());
    }

    public static final void I(H7 h7, C8711wQ c8711wQ, String str) {
        h7.getClass();
        if (AbstractC8011tn2.o(str) || str.equalsIgnoreCase(h7.k0)) {
            return;
        }
        h7.k0 = str;
        if (!AbstractC8011tn2.o(str) && !str.equals(c8711wQ.h())) {
            try {
                ((InterfaceC0139Bi0) c8711wQ.e).k(str);
            } catch (Throwable unused) {
            }
        }
        AbstractC5030if3.f(h7.B, null, 0, new C4079f7(h7, c8711wQ, str, null), 3);
    }

    public static final void J(H7 h7, byte[] bArr) {
        F6 f6;
        boolean z;
        if (h7.t0) {
            return;
        }
        C8895x6 c8895x6 = h7.G0;
        if (c8895x6 != null) {
            TJ1 tj1 = c8895x6.a;
            synchronized (tj1) {
                if (tj1.c == 4) {
                    tj1.d++;
                    TJ1 tj2 = c8895x6.a;
                    synchronized (tj2) {
                        z = tj2.d == 1;
                    }
                    if (z) {
                        c8895x6.b.a();
                        return;
                    }
                    return;
                }
                tj1.c = 3;
            }
        }
        C4636hB1 c4636hB1 = h7.I;
        int length = bArr.length;
        long jLongValue = ((Number) h7.x.a()).longValue();
        synchronized (c4636hB1) {
            if (length > 0) {
                try {
                    long j = (((long) length) * 1000000) / 48000;
                    long jMax = Math.max(c4636hB1.P, (jLongValue + 150) * 1000);
                    c4636hB1.P = jMax + j;
                    C5510kT1 c5510kT1 = (C5510kT1) AbstractC6552oM.S((ArrayList) c4636hB1.S);
                    if (c5510kT1 != null) {
                        if (!(!c5510kT1.d)) {
                            c5510kT1 = null;
                        }
                        if (c5510kT1 != null) {
                            long[] jArr = (long[]) AbstractC6552oM.S(c5510kT1.b);
                            if (jArr == null || jArr[1] != jMax) {
                                c5510kT1.b.add(new long[]{jMax, c4636hB1.P});
                            } else {
                                jArr[1] = c4636hB1.P;
                            }
                            c5510kT1.c += j;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        synchronized (h7.C) {
            f6 = h7.X;
        }
        if (f6 != null && !f6.u) {
            f6.u = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            h7.r.k("AGENTIC first-audio ms=" + (jCurrentTimeMillis - f6.b));
            if (f6.x > 0) {
                long j2 = f6.v > 0 ? f6.v : 0L;
                InterfaceC0139Bi0 interfaceC0139Bi0 = h7.r;
                long j3 = jCurrentTimeMillis - f6.x;
                long j4 = f6.b - f6.x;
                long j5 = j2 > 0 ? j2 - f6.b : -1L;
                long j6 = j2 > 0 ? jCurrentTimeMillis - j2 : -1L;
                boolean z2 = f6.y;
                StringBuilder sbA = AbstractC2868ab2.a(j3, "AGENTIC lag from_last_word_ms=", " ears_ms=");
                sbA.append(j4);
                PU1.h(sbA, " brain_ms=", j5, " voice_ms=");
                sbA.append(j6);
                sbA.append(" spec=");
                sbA.append(z2);
                interfaceC0139Bi0.k(sbA.toString());
            }
            if (f6.w > 0) {
                long j7 = jCurrentTimeMillis - f6.w;
                long j8 = f6.v > 0 ? jCurrentTimeMillis - f6.v : -1L;
                InterfaceC0139Bi0 interfaceC0139Bi1 = h7.r;
                StringBuilder sbM = AbstractC0094Ax.m("AGENTIC voice-lag voice=", h7.B0, " tts_ms=", j7);
                sbM.append(" from_text_ms=");
                sbM.append(j8);
                interfaceC0139Bi1.k(sbM.toString());
                try {
                    h7.l.i(h7.B0, Long.valueOf(j7), Long.valueOf(j8));
                } catch (Throwable unused) {
                }
            }
        }
        h7.k.c(bArr);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Enum K(H7 h7, F6 f6, int i, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C4347g7 c4347g7;
        C8890x5 c8890x5;
        Object nu1;
        EnumC4511gj enumC4511gj;
        Object objA;
        boolean zA;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        EnumC4243fj enumC4243fj;
        EnumC4243fj enumC4243fj2;
        h7.getClass();
        if (interfaceC4174fU instanceof C4347g7) {
            c4347g7 = (C4347g7) interfaceC4174fU;
            int i3 = c4347g7.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c4347g7.X = i3 - Integer.MIN_VALUE;
            } else {
                c4347g7 = new C4347g7(h7, interfaceC4174fU);
            }
        } else {
            c4347g7 = new C4347g7(h7, interfaceC4174fU);
        }
        Object obj = c4347g7.V;
        XU xu = XU.O;
        int i4 = c4347g7.X;
        EnumC4511gj enumC4511gj2 = EnumC4511gj.S;
        if (i4 == 0) {
            Gg3.i(obj);
            c8890x5 = h7.E;
            if (c8890x5 != null && f6.g) {
                G6 g6 = f6.h;
                C4682hN c4682hN = g6 != null ? g6.d : null;
                try {
                    C9238yN2 c9238yN2 = C9238yN2.a;
                    nu1 = Boolean.valueOf(C9238yN2.F() && C9238yN2.y());
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                Object obj2 = Boolean.TRUE;
                if (nu1 instanceof NU1) {
                    nu1 = obj2;
                }
                if (!((Boolean) nu1).booleanValue()) {
                    enumC4511gj = enumC4511gj2;
                } else if (c4682hN == null || !c4682hN.h0()) {
                    enumC4511gj = EnumC4511gj.R;
                } else {
                    c4347g7.R = h7;
                    c4347g7.S = f6;
                    c4347g7.T = c8890x5;
                    c4347g7.U = i;
                    c4347g7.X = 1;
                    objA = c4682hN.A(c4347g7);
                    if (objA == xu) {
                        return xu;
                    }
                }
                Set set = AbstractC4779hj.a;
                zA = AbstractC4779hj.a(f6.q, (List) c8890x5.b);
                i2 = f6.j;
                z = f6.k;
                z2 = f6.n != null;
                z3 = f6.l;
                z4 = f6.m;
                if (z2) {
                    enumC4243fj2 = null;
                } else {
                    if (zA) {
                        enumC4243fj = EnumC4243fj.NAMED;
                    } else {
                        if (enumC4511gj != EnumC4511gj.P && enumC4511gj != EnumC4511gj.Q) {
                            enumC4243fj = EnumC4243fj.SESSION_START;
                            if (enumC4511gj == enumC4511gj2) {
                                if (!z4 || 1 > i2 || i2 >= 3) {
                                }
                            } else if (z3) {
                                enumC4243fj = EnumC4243fj.MODEL;
                            } else if (!z4) {
                                if (1 <= i2 || i2 >= 3) {
                                    if (z) {
                                        enumC4243fj = EnumC4243fj.REPEAT;
                                    }
                                }
                            }
                        }
                        enumC4243fj2 = null;
                    }
                    enumC4243fj2 = enumC4243fj;
                }
                if (enumC4243fj2 != null) {
                    InterfaceC0139Bi0 interfaceC0139Bi0 = h7.r;
                    String str = enumC4243fj2.O;
                    int length = f6.q.length();
                    int i5 = f6.j;
                    String lowerCase = enumC4511gj.name().toLowerCase(Locale.ROOT);
                    boolean z5 = f6.k;
                    StringBuilder sbL = AbstractC1329Mu.l("ATTEND silent overruled why=", length, str, " chars=", " line=");
                    AbstractC0094Ax.s(i5, " who=", lowerCase, " silent_before=", sbL);
                    sbL.append(z5);
                    sbL.append(" round=");
                    sbL.append(i);
                    sbL.append(" - asked again");
                    interfaceC0139Bi0.k(sbL.toString());
                    return enumC4243fj2;
                }
            }
            return null;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i = c4347g7.U;
        C8890x5 c8890x6 = c4347g7.T;
        f6 = c4347g7.S;
        H7 h8 = c4347g7.R;
        Gg3.i(obj);
        c8890x5 = c8890x6;
        h7 = h8;
        objA = obj;
        enumC4511gj = (EnumC4511gj) objA;
        Set set2 = AbstractC4779hj.a;
        zA = AbstractC4779hj.a(f6.q, (List) c8890x5.b);
        i2 = f6.j;
        z = f6.k;
        if (f6.n != null) {
        }
        z3 = f6.l;
        z4 = f6.m;
        if (z2) {
            if (zA) {
                enumC4243fj = EnumC4243fj.NAMED;
            } else {
                if (enumC4511gj != EnumC4511gj.P) {
                    enumC4243fj = EnumC4243fj.SESSION_START;
                    if (enumC4511gj == enumC4511gj2) {
                        if (!z4) {
                        }
                    } else if (z3) {
                        enumC4243fj = EnumC4243fj.MODEL;
                    } else if (!z4) {
                        if (1 <= i2) {
                            if (z) {
                                enumC4243fj = EnumC4243fj.REPEAT;
                            }
                        } else if (z) {
                            enumC4243fj = EnumC4243fj.REPEAT;
                        }
                    }
                }
                enumC4243fj2 = null;
            }
            enumC4243fj2 = enumC4243fj;
        } else {
            enumC4243fj2 = null;
        }
        if (enumC4243fj2 != null) {
            InterfaceC0139Bi0 interfaceC0139Bi1 = h7.r;
            String str2 = enumC4243fj2.O;
            int length2 = f6.q.length();
            int i6 = f6.j;
            String lowerCase2 = enumC4511gj.name().toLowerCase(Locale.ROOT);
            boolean z6 = f6.k;
            StringBuilder sbL2 = AbstractC1329Mu.l("ATTEND silent overruled why=", length2, str2, " chars=", " line=");
            AbstractC0094Ax.s(i6, " who=", lowerCase2, " silent_before=", sbL2);
            sbL2.append(z6);
            sbL2.append(" round=");
            sbL2.append(i);
            sbL2.append(" - asked again");
            interfaceC0139Bi1.k(sbL2.toString());
            return enumC4243fj2;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ae A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:4:0x0009, B:5:0x0012, B:7:0x0018, B:9:0x0024, B:12:0x0034, B:14:0x004c, B:15:0x0053, B:17:0x0060, B:18:0x0063, B:20:0x006a, B:24:0x0073, B:26:0x0079, B:28:0x0080, B:37:0x009e, B:39:0x00a2, B:41:0x00a8, B:42:0x00aa, B:44:0x00ae, B:45:0x00b2, B:46:0x00bd, B:48:0x00c3, B:50:0x00d0, B:51:0x00d4, B:31:0x0087, B:32:0x008b, B:34:0x0091), top: B:97:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00c3 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:4:0x0009, B:5:0x0012, B:7:0x0018, B:9:0x0024, B:12:0x0034, B:14:0x004c, B:15:0x0053, B:17:0x0060, B:18:0x0063, B:20:0x006a, B:24:0x0073, B:26:0x0079, B:28:0x0080, B:37:0x009e, B:39:0x00a2, B:41:0x00a8, B:42:0x00aa, B:44:0x00ae, B:45:0x00b2, B:46:0x00bd, B:48:0x00c3, B:50:0x00d0, B:51:0x00d4, B:31:0x0087, B:32:0x008b, B:34:0x0091), top: B:97:0x0009 }] */
    public static final String L(H7 h7, F6 f6, int i, String str) {
        int length;
        int i2;
        int iA;
        ArrayList arrayList;
        String strQ;
        String lowerCase;
        String str2;
        String strX0 = h7.x0(f6);
        E6 e6 = f6.a;
        synchronized (e6) {
            try {
                Iterator it = e6.b.iterator();
                length = 0;
                i2 = 0;
                while (it.hasNext()) {
                    C6 c6 = (C6) it.next();
                    if (c6.b == e6.e) {
                        length += c6.a.length();
                        i2++;
                        it.remove();
                    }
                }
                String string = AbstractC5868ln2.s0(((StringBuilder) e6.a.d).toString()).toString();
                if (string.length() > 0) {
                    length += string.length();
                    i2++;
                }
                ((StringBuilder) e6.a.d).setLength(0);
                C5410k52 c5410k52 = e6.k;
                if (c5410k52 != null) {
                    c5410k52.g();
                }
                e6.k = null;
                TJ1 tj1 = e6.f;
                if (tj1 == null) {
                    iA = 0;
                } else {
                    TJ1 tj2 = tj1.b == e6.e ? tj1 : null;
                    if (tj2 != null) {
                        iA = tj2.a();
                    } else {
                        iA = 0;
                    }
                }
                ArrayList arrayList2 = e6.g;
                if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                    Iterator it2 = arrayList2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((TJ1) it2.next()).c()) {
                            }
                        }
                        e6.h = true;
                        if (!e6.h) {
                            e6.a.c = true;
                        }
                        ArrayList arrayList3 = e6.g;
                        arrayList = new ArrayList();
                        for (Object obj : arrayList3) {
                            if (((TJ1) obj).c()) {
                                arrayList.add(obj);
                            }
                        }
                        strQ = AbstractC6552oM.Q(arrayList, " ", null, null, G1.a0, 30);
                    }
                }
                TJ1 tj3 = e6.f;
                if (tj3 != null && tj3.c()) {
                    e6.h = true;
                }
                if (!e6.h) {
                    e6.a.c = true;
                }
                ArrayList arrayList4 = e6.g;
                arrayList = new ArrayList();
                while (r7.hasNext()) {
                    if (((TJ1) obj).c()) {
                        arrayList.add(obj);
                    }
                }
                strQ = AbstractC6552oM.Q(arrayList, " ", null, null, G1.a0, 30);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iA == 2) {
            f6.c.a();
        }
        boolean z = iA == 2 || iA == 1;
        InterfaceC0139Bi0 interfaceC0139Bi0 = h7.r;
        int length2 = AbstractC5868ln2.s0(strX0).toString().length();
        int length3 = strX0.length();
        int i3 = 0;
        int i4 = 0;
        boolean z2 = false;
        while (i3 < length3) {
            char cCharAt = strX0.charAt(i3);
            boolean z3 = Character.isLetterOrDigit(cCharAt) || Character.getType(cCharAt) == 6 || Character.getType(cCharAt) == 8;
            if (z3 && !z2) {
                i4++;
            }
            i3++;
            z2 = z3;
        }
        if (iA != 0) {
            if (iA == 1) {
                str2 = "BEFORE_VOICE";
            } else if (iA == 2) {
                str2 = "IN_VOICE";
            } else if (iA == 3) {
                str2 = "SOUNDING";
            } else {
                if (iA != 4) {
                    throw null;
                }
                str2 = "ALREADY";
            }
            lowerCase = str2.toLowerCase(Locale.ROOT);
        } else {
            lowerCase = "none";
        }
        int length4 = strQ.length();
        StringBuilder sbK = AbstractC1329Mu.k(length2, i4, "AGENTIC pre-tool text dropped chars=", " words=", " waiting=");
        AbstractC0094Ax.x(sbK, length, " waiting_pieces=", i2, " cancelled_in_flight=");
        sbK.append(z);
        sbK.append(" in_flight=");
        sbK.append(lowerCase);
        sbK.append(" heard_chars=");
        AbstractC0094Ax.s(length4, " at=", str, " round=", sbK);
        sbK.append(i);
        interfaceC0139Bi0.k(sbK.toString());
        return strQ;
    }

    public static final void M(H7 h7, F6 f6, int i, boolean z) {
        h7.getClass();
        SJ1 sj1 = f6.G;
        synchronized (sj1) {
            if (sj1.c) {
                return;
            }
            if (sj1.a && z && Boolean.valueOf(N(h7, f6, i, "end")).booleanValue()) {
                sj1.c = true;
                sj1.d.setLength(0);
                sj1.e = L(h7, f6, i, "end");
            } else {
                sj1.b = false;
                if (sj1.d.length() > 0) {
                    String string = sj1.d.toString();
                    sj1.d.setLength(0);
                    if (!f6.s) {
                        f6.a.c(string);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005f A[EDGE_INSN: B:26:0x005f->B:29:0x0065 BREAK  A[LOOP:0: B:3:0x0008->B:27:0x0061]] */
    public static final boolean N(H7 h7, F6 f6, int i, String str) {
        char c;
        String strX0 = h7.x0(f6);
        int i2 = 0;
        while (true) {
            if (i2 >= strX0.length()) {
                c = 2;
                break;
            }
            if (Character.isLetterOrDigit(strX0.charAt(i2))) {
                String string = AbstractC5868ln2.s0(strX0).toString();
                if (string.length() > 60) {
                    c = 4;
                    break;
                }
                int length = string.length();
                int i3 = 0;
                int i4 = 0;
                boolean z = false;
                while (i3 < length) {
                    char cCharAt = string.charAt(i3);
                    boolean z2 = Character.isLetterOrDigit(cCharAt) || Character.getType(cCharAt) == 6 || Character.getType(cCharAt) == 8;
                    if (z2 && !z) {
                        i4++;
                    }
                    i3++;
                    z = z2;
                }
                if (i4 > 8) {
                    c = 4;
                    break;
                }
                c = 3;
                break;
            }
            i2++;
        }
        if (c == 3 && str.equals("end")) {
            int length2 = AbstractC5868ln2.s0(strX0).toString().length();
            int length3 = strX0.length();
            int i5 = 0;
            int i6 = 0;
            boolean z3 = false;
            while (i5 < length3) {
                char cCharAt2 = strX0.charAt(i5);
                boolean z4 = Character.isLetterOrDigit(cCharAt2) || Character.getType(cCharAt2) == 6 || Character.getType(cCharAt2) == 8;
                if (z4 && !z3) {
                    i6++;
                }
                i5++;
                z3 = z4;
            }
            StringBuilder sbK = AbstractC1329Mu.k(length2, i6, "AGENTIC pre-tool text kept why=work_line chars=", " words=", " at=");
            sbK.append(str);
            sbK.append(" round=");
            sbK.append(i);
            h7.r.k(sbK.toString());
        }
        return c == 4;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0308  */
    /* JADX WARN: Code duplicated, block: B:102:0x030d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0310  */
    /* JADX WARN: Code duplicated, block: B:105:0x0313  */
    /* JADX WARN: Code duplicated, block: B:106:0x0316  */
    /* JADX WARN: Code duplicated, block: B:108:0x0319  */
    /* JADX WARN: Code duplicated, block: B:111:0x032e  */
    /* JADX WARN: Code duplicated, block: B:113:0x033b  */
    /* JADX WARN: Code duplicated, block: B:116:0x034c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0353  */
    /* JADX WARN: Code duplicated, block: B:120:0x0359  */
    /* JADX WARN: Code duplicated, block: B:122:0x0368  */
    /* JADX WARN: Code duplicated, block: B:130:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:141:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:142:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:145:0x00cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x0108 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x03ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x00f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x03dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x013e A[EDGE_INSN: B:160:0x013e->B:56:0x013e BREAK  A[LOOP:1: B:17:0x008f->B:48:0x0134], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x013e A[EDGE_INSN: B:161:0x013e->B:56:0x013e BREAK  A[LOOP:1: B:17:0x008f->B:48:0x0134], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x0095  */
    /* JADX WARN: Code duplicated, block: B:24:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:58:0x0161  */
    /* JADX WARN: Code duplicated, block: B:63:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:64:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:69:0x020f  */
    /* JADX WARN: Code duplicated, block: B:71:0x023c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0254  */
    /* JADX WARN: Code duplicated, block: B:76:0x025a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x023a -> B:72:0x023f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x025f -> B:73:0x0246). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object O(defpackage.H7 r23, java.util.List r24, boolean r25, defpackage.InterfaceC4174fU r26) {
        /*
            Method dump skipped, instruction units count: 1000
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.H7.O(H7, java.util.List, boolean, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0281  */
    /* JADX WARN: Code duplicated, block: B:133:0x0298  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    public static final Object P(H7 h7, F6 f6, TJ1 tj1, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C8632w7 c8632w7;
        String str;
        TJ1 tj2;
        F6 f7;
        H7 h8;
        String str2;
        Object nu1;
        H7 h9;
        C8895x6 c8895x6;
        boolean z;
        Set setT0;
        Object next;
        h7.getClass();
        if (interfaceC4174fU instanceof C8632w7) {
            c8632w7 = (C8632w7) interfaceC4174fU;
            int i = c8632w7.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8632w7.X = i - Integer.MIN_VALUE;
            } else {
                c8632w7 = new C8632w7(h7, interfaceC4174fU);
            }
        } else {
            c8632w7 = new C8632w7(h7, interfaceC4174fU);
        }
        C8632w7 c8632w8 = c8632w7;
        Object obj = c8632w8.V;
        XU xu = XU.O;
        int i2 = c8632w8.X;
        if (i2 == 0) {
            Gg3.i(obj);
            String str3 = tj1.a;
            E6 e6 = f6.a;
            synchronized (e6) {
                str = e6.j;
                e6.j = null;
            }
            if (str != null) {
                long jCurrentTimeMillis = f6.v > 0 ? System.currentTimeMillis() - f6.v : -1L;
                InterfaceC0139Bi0 interfaceC0139Bi0 = h7.r;
                int length = str3.length();
                StringBuilder sbL = AbstractC0094Ax.l("AGENTIC first-piece wait_ms=", jCurrentTimeMillis, " via=", str);
                sbL.append(" chars=");
                sbL.append(length);
                interfaceC0139Bi0.k(sbL.toString());
            }
            c8632w8.R = h7;
            c8632w8.S = f6;
            c8632w8.T = tj1;
            c8632w8.U = str3;
            c8632w8.X = 1;
            Object objB0 = b0(f6, false, c8632w8);
            if (objB0 == xu) {
                return xu;
            }
            tj2 = tj1;
            f7 = f6;
            h8 = h7;
            str2 = str3;
            obj = objB0;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c8895x6 = (C8895x6) c8632w8.T;
                f7 = c8632w8.S;
                h9 = c8632w8.R;
                try {
                    Gg3.i(obj);
                    if (h9.G0 == c8895x6) {
                        h9.G0 = null;
                    }
                    h9.I.d(f7);
                    try {
                        h9.k.i();
                    } catch (Throwable unused) {
                    }
                    return UG2.a;
                } catch (Throwable th) {
                    th = th;
                    if (h9.G0 == c8895x6) {
                        h9.G0 = null;
                    }
                    h9.I.d(f7);
                    try {
                        h9.k.i();
                    } catch (Throwable unused2) {
                    }
                    throw th;
                }
            }
            str2 = c8632w8.U;
            TJ1 tj3 = (TJ1) c8632w8.T;
            f7 = c8632w8.S;
            H7 h10 = c8632w8.R;
            Gg3.i(obj);
            tj2 = tj3;
            h8 = h10;
        }
        if (((Boolean) obj).booleanValue() && !tj2.b()) {
            C5495kP2 c5495kP2 = f7.c;
            String strL0 = h8.L0(c5495kP2.h ? AbstractC0974Jj.a(str2) : str2);
            if (strL0.length() == 0) {
                return UG2.a;
            }
            String strT0 = h8.T0(c5495kP2, strL0);
            if (strT0.length() == 0) {
                return UG2.a;
            }
            C4636hB1 c4636hB1 = h8.I;
            synchronized (c4636hB1) {
                try {
                    if (f7 != c4636hB1.O) {
                        c4636hB1.O = f7;
                        ((ArrayList) c4636hB1.S).clear();
                    }
                    ((ArrayList) c4636hB1.S).add(new C5510kT1(strT0));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            try {
                AW2 aw2D = AbstractC2018Tk0.d(str2);
                ArrayList arrayList = new ArrayList();
                for (Iterator it = ((List) aw2D.Q).iterator(); it.hasNext(); it = it) {
                    C1914Sk0 c1914Sk0 = (C1914Sk0) it.next();
                    H53 h53 = EnumC4259fn.Q;
                    String str4 = c1914Sk0.a;
                    h53.getClass();
                    Iterator it2 = EnumC4259fn.p0.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!AbstractC2894ag3.b(((EnumC4259fn) next).O, str4));
                    EnumC4259fn enumC4259fn = (EnumC4259fn) next;
                    if (enumC4259fn == null || !h8.A.contains(c1914Sk0.a)) {
                        h8.r.k("AVATAR tag unknown name=" + AbstractC5868ln2.p0(24, c1914Sk0.a));
                    } else {
                        arrayList.add(new HV(new C5329jn(enumC4259fn, c1914Sk0.a, 0), 1, c0(h8, c5495kP2, aw2D, strT0, c1914Sk0.b)));
                    }
                }
                if (!arrayList.isEmpty()) {
                    z = true;
                } else {
                    C7398rW2 c7398rW2 = f7.E;
                    synchronized (c7398rW2) {
                        setT0 = AbstractC6552oM.t0((LinkedHashSet) c7398rW2.Q);
                    }
                    Set set = setT0;
                    if (!(set instanceof Collection) || !set.isEmpty()) {
                        Iterator it3 = set.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                if (h8.A.contains((String) it3.next())) {
                                    z = true;
                                }
                            }
                        }
                    }
                    z = false;
                }
                if (!z) {
                    Set set2 = AbstractC6133mn.a;
                    for (C5329jn c5329jn : AbstractC6133mn.f((String) aw2D.P)) {
                        arrayList.add(new HV(c5329jn, 2, c0(h8, c5495kP2, aw2D, strT0, c5329jn.c)));
                    }
                }
                nu1 = new C5911ly1(arrayList, Boolean.valueOf(z));
            } catch (Throwable th3) {
                nu1 = new NU1(th3);
            }
            Throwable thA = OU1.a(nu1);
            if (thA != null) {
                PU1.g("AVATAR line cues failed (", thA.getClass().getSimpleName(), ")", h8.r);
                nu1 = new C5911ly1(Q50.O, Boolean.FALSE);
            }
            C5911ly1 c5911ly1 = (C5911ly1) nu1;
            try {
                h8.k.n(strT0, (List) c5911ly1.O, ((Boolean) c5911ly1.P).booleanValue());
            } catch (Throwable unused3) {
            }
            C8895x6 c8895x7 = new C8895x6(tj2, c5495kP2);
            h8.G0 = c8895x7;
            try {
                c8632w8.R = h8;
                c8632w8.S = f7;
                c8632w8.T = c8895x7;
                c8632w8.U = null;
                c8632w8.X = 2;
                if (h8.U0(f7, c5495kP2, strL0, strT0, tj2, c8632w8) == xu) {
                    return xu;
                }
                h9 = h8;
                c8895x6 = c8895x7;
                if (h9.G0 == c8895x6) {
                    h9.G0 = null;
                }
                h9.I.d(f7);
                h9.k.i();
                return UG2.a;
            } catch (Throwable th4) {
                th = th4;
                h9 = h8;
                c8895x6 = c8895x7;
                if (h9.G0 == c8895x6) {
                    h9.G0 = null;
                }
                h9.I.d(f7);
                h9.k.i();
                throw th;
            }
        }
        return UG2.a;
    }

    public static void P0(H7 h7, String str, boolean z, byte[] bArr, boolean z2, G6 g6, boolean z3, boolean z4, String str2, int i) {
        int i2;
        SD0 sd0N0;
        byte[] bArr2 = (i & 4) != 0 ? null : bArr;
        boolean z5 = false;
        boolean z6 = (i & 8) != 0 ? false : z2;
        G6 g7 = (i & 16) != 0 ? null : g6;
        boolean z7 = (i & 32) != 0 ? false : z3;
        boolean z8 = (i & 64) != 0 ? false : z4;
        String str3 = (i & 128) != 0 ? null : str2;
        if (h7.t0 || AbstractC8011tn2.o(str)) {
            return;
        }
        synchronized (h7.C) {
            if (z) {
                try {
                    if (AbstractC7711sg1.a(str)) {
                        h7.X();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            F6 f6 = h7.X;
            if (f6 == null) {
                sd0N0 = h7.N0(str, z, bArr2, z6, g7, z7, z8, str3);
            } else {
                if (z) {
                    if (bArr2 == null || f6.J == 2) {
                        Set set = AbstractC7711sg1.a;
                        int i3 = f6.J;
                        if (AbstractC7711sg1.b(i3, f6.p)) {
                            i2 = (i3 != 2 && AbstractC7711sg1.c(str)) ? 1 : 2;
                        } else {
                            i2 = 3;
                        }
                    } else {
                        i2 = 3;
                    }
                    int iC = AbstractC0094Ax.C(i2);
                    if (iC == 0) {
                        InterfaceC0139Bi0 interfaceC0139Bi0 = h7.r;
                        int i4 = f6.J;
                        interfaceC0139Bi0.k("AGENTIC stop said mid-job - cut at once (phase=" + AbstractC6079mb1.q(i4) + " rounds=" + f6.p + ")");
                        h7.d0("stop word");
                        sd0N0 = h7.N0(str, z, bArr2, z6, g7, z7, z8, str3);
                    } else if (iC == 1) {
                        if (bArr2 != null && h7.H0() == 2) {
                            h7.v0(new C9163y6(1, str, bArr2));
                        }
                        h7.y0(f6, str);
                    } else if (iC == 2) {
                        h7.d0("new input");
                        sd0N0 = h7.N0(str, z, bArr2, z6, g7, z7, z8, str3);
                    }
                    z5 = true;
                } else {
                    h7.b0.addLast(str);
                    while (h7.b0.size() > 4) {
                        h7.b0.removeFirst();
                    }
                }
                sd0N0 = null;
            }
        }
        if (z5) {
            h7.k.k();
            h7.k.m();
        }
        if (sd0N0 != null) {
            sd0N0.d();
        }
    }

    public static final void Q(H7 h7, F6 f6, String str) {
        h7.getClass();
        C8627w6 c8627w6 = f6.d;
        c8627w6.a(true);
        c8627w6.c("\n" + str);
        f6.a.c("\n" + str + " ");
    }

    public static final void R(H7 h7, F6 f6, String str) {
        h7.getClass();
        C8627w6 c8627w6 = f6.d;
        c8627w6.a(true);
        c8627w6.c(str);
        f6.a.c(str.concat(" "));
    }

    public static String R0(String str, JSONObject jSONObject) {
        if (!AbstractC2894ag3.b(str, "run_tool")) {
            return str;
        }
        String strOptString = jSONObject.optString("tool");
        if (AbstractC8011tn2.o(strOptString)) {
            strOptString = jSONObject.optString("name");
        }
        return AbstractC8011tn2.o(strOptString) ? str : strOptString;
    }

    public static final /* synthetic */ void T(H7 h7, F6 f6) {
        h7.getClass();
        G0(f6);
    }

    public static final String U(H7 h7) {
        C5911ly1 c5911ly1;
        String str;
        List<String> listQ0;
        String str2 = h7.u0;
        if (str2 != null) {
            return str2;
        }
        StringBuilder sb = new StringBuilder();
        String str3 = h7.U;
        if (str3 == null) {
            str3 = (String) h7.c.a();
            h7.U = str3;
        }
        int iL = AbstractC5868ln2.L(str3, "\n\n## === BADALNE WALA HISSA ===", 0, false, 6);
        if (iL < 0) {
            c5911ly1 = new C5911ly1(str3, "");
        } else {
            int i = iL + 31;
            c5911ly1 = (i >= str3.length() || str3.charAt(i) == '\n') ? new C5911ly1(str3.substring(0, iL), str3.substring(iL + 2)) : new C5911ly1(str3, "");
        }
        String str4 = (String) c5911ly1.O;
        String str5 = (String) c5911ly1.P;
        sb.append(str4);
        sb.append("\n\n");
        sb.append(h7.b.b("addendum"));
        sb.append('\n');
        C3816e8 c3816e8 = h7.b;
        int iC = AbstractC0094Ax.C(h7.H0());
        if (iC == 0) {
            str = "eyesOn";
        } else if (iC == 1) {
            str = "eyesBorrowed";
        } else {
            if (iC != 2) {
                throw new C6288nN();
            }
            str = "eyesOff";
        }
        sb.append(c3816e8.b(str));
        if (!AbstractC8011tn2.o(h7.i)) {
            sb.append('\n');
            sb.append(h7.i);
        }
        if (!h7.A.isEmpty()) {
            C3302cC2 c3302cC2 = C3302cC2.a;
            String strC = C3302cC2.c("avatarGestures", new C5911ly1("gestures", AbstractC6552oM.Q(h7.A, ", ", null, null, null, 62)));
            if (strC != null) {
                sb.append("\n\n");
                sb.append(strC);
            }
        }
        if (h7.E != null) {
            sb.append("\n\n");
            sb.append(h7.b.b("attendRule"));
        }
        if (!AbstractC8011tn2.o(h7.k0().e)) {
            sb.append("\n\n");
            sb.append(h7.k0().e);
        }
        if (h7.w && h7.n == null && !h7.k0().g && !h7.k0().i) {
            sb.append("\n\n## SCRIPT — Hinglish (final)\nWrite every reply in Roman (Latin) letters: Hinglish is Hindi and English written in the Latin alphabet (\"haan, ho gaya\", \"kya hua yaar?\"). The user's words often reach you in Devanagari only because that is how the speech-to-text writes Hindi; it is not a request for Hindi script, so still answer in Roman letters. Use Devanagari only when the user explicitly asks for Hindi script.");
        }
        OH0 oh0 = h7.n;
        if (oh0 != null) {
            sb.append("\n\n");
            Set set = PH0.a;
            sb.append("## LANGUAGE LOCK — " + oh0.a + " (final)\n" + AbstractC6079mb1.e("Reply only in ", oh0.a(), ". Everything here written in Hinglish (tool results, notes, examples, rules) is internal: translate what you tell the user, and never switch to Hindi or Hinglish unless the user speaks a whole turn in it."));
        }
        synchronized (h7.V) {
            listQ0 = AbstractC6552oM.q0(h7.V);
        }
        if (str5.length() > 0 || (!listQ0.isEmpty())) {
            sb.append("\n\n");
            if (str5.length() == 0) {
                str5 = "## === BADALNE WALA HISSA ===";
            }
            sb.append(str5);
            for (String str6 : listQ0) {
                sb.append("\n\n");
                sb.append(str6);
            }
        }
        String string = sb.toString();
        h7.u0 = string;
        return string;
    }

    public static final void V(H7 h7, F6 f6, String str, List list, int i) throws Throwable {
        Object obj;
        boolean z;
        String str2;
        C4453gW2 c4453gW2;
        String str3;
        Object nu1;
        h7.getClass();
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C5984mE c5984mE = (C5984mE) it.next();
            try {
                nu1 = new JSONObject(c5984mE.c);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            JSONObject jSONObject = (JSONObject) nu1;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            arrayList.add(AbstractC5868ln2.t0(AbstractC5868ln2.s0(R0(c5984mE.b, jSONObject)).toString(), '\"', '`', '\'').toLowerCase(Locale.ROOT));
        }
        C5495kP2 c5495kP2 = f6.c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object obj2 = h7.C;
        synchronized (obj2) {
            try {
                Map map = AbstractC4989iW2.a;
                String strM0 = h7.m0(c5495kP2, h7.S0(f6, str));
                int i2 = 0;
                while (true) {
                    if (i2 >= strM0.length()) {
                        z = false;
                        break;
                    } else {
                        if (Character.isLetter(strM0.charAt(i2))) {
                            z = true;
                            break;
                        }
                        i2++;
                    }
                }
                boolean z2 = !AbstractC8011tn2.o(f6.q);
                boolean z3 = f6.s;
                boolean z4 = h7.c0.length() > 0;
                long j = -1;
                long jLongValue = h7.L == 0 ? -1L : ((Number) h7.x.a()).longValue() - h7.L;
                boolean z5 = f6.z == i + (-1);
                long j2 = f6.A;
                long j3 = j2 == 0 ? -1L : jCurrentTimeMillis - j2;
                if (h7.N != 0) {
                    j = jCurrentTimeMillis - h7.N;
                }
                obj = obj2;
                try {
                    C0991Jn0 c0991Jn0A = AbstractC4989iW2.a(new C4721hW2(arrayList, z, z2, z3, z4, jLongValue, z5, j3, j, (h7.n == null && h7.D0 == null) ? false : true));
                    int i3 = c0991Jn0A.P;
                    if (i3 != 1) {
                        if (((String) c0991Jn0A.R) != null) {
                            InterfaceC0139Bi0 interfaceC0139Bi0 = h7.r;
                            switch (i3) {
                                case 1:
                                    str2 = "SAY";
                                    break;
                                case 2:
                                    str2 = "NO_SLOW_TOOL";
                                    break;
                                case 3:
                                    str2 = "OFF";
                                    break;
                                case 4:
                                    str2 = "NOT_HIS_TURN";
                                    break;
                                case 5:
                                    str2 = "BRAIN_SPOKE";
                                    break;
                                case 6:
                                    str2 = "HE_SPOKE";
                                    break;
                                case 7:
                                    str2 = "WORDS_WAITING";
                                    break;
                                case 8:
                                    str2 = "HE_IS_SPEAKING";
                                    break;
                                case 9:
                                    str2 = "LAST_ROUND_HAD_ONE";
                                    break;
                                case 10:
                                    str2 = "ONE_THIS_TURN";
                                    break;
                                case 11:
                                    str2 = "TOO_SOON";
                                    break;
                                default:
                                    throw null;
                            }
                            interfaceC0139Bi0.k("AGENTIC work line skipped why=" + str2.toLowerCase(Locale.ROOT) + " tool=" + ((String) c0991Jn0A.R));
                            return;
                        }
                        return;
                    }
                    EnumC4185fW2 enumC4185fW2 = (EnumC4185fW2) c0991Jn0A.Q;
                    if (enumC4185fW2 == null) {
                        return;
                    }
                    char c = c5495kP2.g ? (char) 3 : (c5495kP2.i || !h7.w) ? (char) 2 : (char) 1;
                    C7131qW2 c7131qW2 = h7.M;
                    synchronized (c7131qW2) {
                        try {
                            List list2 = (List) PU0.d(enumC4185fW2, AbstractC4989iW2.c);
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj3 : list2) {
                                if (!((C8791wi) c7131qW2.Q).contains(((C4453gW2) obj3).a)) {
                                    arrayList2.add(obj3);
                                }
                            }
                            boolean zIsEmpty = arrayList2.isEmpty();
                            List list3 = arrayList2;
                            if (zIsEmpty) {
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj4 : list2) {
                                    if (!AbstractC2894ag3.b(((C4453gW2) obj4).a, ((C8791wi) c7131qW2.Q).m())) {
                                        arrayList3.add(obj4);
                                    }
                                }
                                if (!arrayList3.isEmpty()) {
                                    list2 = arrayList3;
                                }
                                list3 = list2;
                            }
                            c4453gW2 = (C4453gW2) list3.get(((Random) c7131qW2.P).nextInt(list3.size()));
                            ((C8791wi) c7131qW2.Q).h(c4453gW2.a);
                            while (true) {
                                C8791wi c8791wi = (C8791wi) c7131qW2.Q;
                                if (c8791wi.Q <= 3) {
                                    break;
                                } else {
                                    c8791wi.o();
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    boolean z6 = h7.y;
                    String strH = c == 1 ? c4453gW2.a : c4453gW2.b;
                    if (z6) {
                        strH = AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(strH, "rahi hu", "raha hu", false), "ti hu", "ta hu", false), "रही हूँ", "रहा हूँ", false), "ती हूँ", "ता हूँ", false);
                    }
                    if (c == 3) {
                        strH = AbstractC1329Mu.h("[neutral] ", strH);
                    }
                    f6.z = i;
                    f6.A = jCurrentTimeMillis;
                    h7.N = jCurrentTimeMillis;
                    InterfaceC0139Bi0 interfaceC0139Bi1 = h7.r;
                    String strName = enumC4185fW2.name();
                    Locale locale = Locale.ROOT;
                    String lowerCase = strName.toLowerCase(locale);
                    String str4 = (String) c0991Jn0A.R;
                    if (c == 1) {
                        str3 = "ROMAN";
                    } else if (c == 2) {
                        str3 = "DEVANAGARI";
                    } else {
                        if (c != 3) {
                            throw null;
                        }
                        str3 = "HUNTER";
                    }
                    String lowerCase2 = str3.toLowerCase(locale);
                    StringBuilder sbN = AbstractC0094Ax.n("AGENTIC work line kind=", lowerCase, " tool=", str4, " round=");
                    sbN.append(i);
                    sbN.append(" script=");
                    sbN.append(lowerCase2);
                    interfaceC0139Bi1.k(sbN.toString());
                    F0(f6, strH + " ");
                    G0(f6);
                    f6.a.c(strH + " ");
                    f6.a.b();
                } catch (Throwable th3) {
                    th = th3;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                obj = obj2;
            }
        }
    }

    public static Object b0(F6 f6, boolean z, InterfaceC4174fU interfaceC4174fU) {
        G6 g6;
        if (!f6.d.f.h0() && (g6 = f6.h) != null) {
            if (z) {
                g6.f = true;
            } else if (g6.e == 0) {
                g6.e = System.currentTimeMillis();
            }
        }
        return f6.d.f.A(interfaceC4174fU);
    }

    public static final int c0(H7 h7, C5495kP2 c5495kP2, AW2 aw2, String str, int i) {
        String str2 = (String) aw2.P;
        String strM0 = h7.m0(c5495kP2, str2.substring(0, AbstractC9316yf3.i(i, 0, str2.length())));
        int length = strM0.length() != 0 ? strM0.length() + 1 : 0;
        int length2 = str.length();
        return length > length2 ? length2 : length;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object n(H7 h7, String str, InterfaceC4174fU interfaceC4174fU) {
        L6 l6;
        String str2;
        Object objA;
        C2020Tk2 c2020Tk2;
        CancellationException cancellationException;
        Object nu1;
        C8997xU1 c8997xU1;
        String strJ;
        H7 h8 = h7;
        h7.getClass();
        if (interfaceC4174fU instanceof L6) {
            l6 = (L6) interfaceC4174fU;
            int i = l6.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                l6.V = i - Integer.MIN_VALUE;
            } else {
                l6 = new L6(h8, interfaceC4174fU);
            }
        } else {
            l6 = new L6(h8, interfaceC4174fU);
        }
        Object obj = l6.T;
        XU xu = XU.O;
        int i2 = l6.V;
        if (i2 == 0) {
            Gg3.i(obj);
            l6.R = h8;
            str2 = str;
            l6.S = str2;
            l6.V = 1;
            objA = h8.a.a(l6);
            if (objA == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str3 = l6.S;
            H7 h9 = l6.R;
            Gg3.i(obj);
            objA = obj;
            str2 = str3;
            h8 = h9;
        }
        X7 x7 = (X7) objA;
        if (x7 == null) {
            c8997xU1 = new C8997xU1("", "no_model", false);
        } else {
            JSONArray jSONArrayPut = new JSONArray().put(AbstractC0094Ax.p("role", "system").put("content", h8.b.b("hunterRespell"))).put(new JSONObject().put("role", "user").put("content", str2));
            Rg3 rg3 = Rg3.X;
            PU pu = l6.P;
            XD0 xd0 = new XD0((SD0) pu.N(rg3));
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            C2020Tk2 c2020Tk2F = AbstractC5030if3.f(h8.B, null, 0, new M6(atomicBoolean, xd0, null), 3);
            try {
                c2020Tk2 = c2020Tk2F;
                cancellationException = null;
                try {
                    nu1 = X7.j(x7, jSONArrayPut, null, xd0, 700, false, null, G1.b0, 48);
                } catch (Throwable th) {
                    th = th;
                    try {
                        nu1 = new NU1(th);
                    } catch (Throwable th2) {
                        c2020Tk2.g(cancellationException);
                        xd0.g(cancellationException);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                c2020Tk2 = c2020Tk2F;
                cancellationException = null;
            }
            c2020Tk2.g(cancellationException);
            xd0.g(cancellationException);
            AbstractC7981tg3.g(pu);
            S7 s7 = (S7) (nu1 instanceof NU1 ? cancellationException : nu1);
            if (s7 instanceof R7) {
                LQ1 lq1 = AbstractC5053ik2.a;
                R7 r7 = (R7) s7;
                String strA = AbstractC5053ik2.a(r7.a);
                if (AbstractC8011tn2.o(strA)) {
                    strJ = "empty";
                } else if (AbstractC1226Lu0.b(strA)) {
                    strJ = AbstractC1226Lu0.c(strA) ? AbstractC6494o8.j("still_roman:", AbstractC1226Lu0.e(strA).size()) : "";
                } else {
                    strJ = "no_devanagari";
                }
                if (AbstractC2894ag3.b(r7.c, "length")) {
                    c8997xU1 = new C8997xU1("", strJ.length() == 0 ? "cut" : strJ.concat("+cut"), true);
                } else {
                    c8997xU1 = new C8997xU1(strA, strJ, true);
                }
            } else {
                String strH = "timeout";
                if (s7 instanceof Q7) {
                    if (!atomicBoolean.get()) {
                        Q7 q7 = (Q7) s7;
                        String str4 = "failed:" + q7.a;
                        EnumC6297nP0 enumC6297nP0 = q7.a;
                        return new C8997xU1("", str4, (enumC6297nP0.c() || enumC6297nP0 == EnumC6297nP0.U || enumC6297nP0 == EnumC6297nP0.W || enumC6297nP0 == EnumC6297nP0.V || enumC6297nP0.b()) ? false : true);
                    }
                    c8997xU1 = new C8997xU1("", "timeout", false);
                } else if (s7 instanceof P7) {
                    c8997xU1 = new C8997xU1("", "aborted", true);
                } else {
                    if (s7 != null) {
                        throw new C6288nN();
                    }
                    if (!atomicBoolean.get()) {
                        Throwable thA = OU1.a(nu1);
                        strH = AbstractC1329Mu.h("exception:", thA != null ? thA.getClass().getSimpleName() : cancellationException);
                    }
                    c8997xU1 = new C8997xU1("", strH, !atomicBoolean.get());
                }
            }
        }
        return c8997xU1;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    /* JADX WARN: Code duplicated, block: B:24:0x0065 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r1v1, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r1v2, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0060 -> B:23:0x0063). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:17:0x0049
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.io.Serializable o(defpackage.H7 r12, long r13, defpackage.InterfaceC4174fU r15) {
        /*
            r12.getClass()
            boolean r0 = r15 instanceof defpackage.N6
            if (r0 == 0) goto L16
            r0 = r15
            N6 r0 = (defpackage.N6) r0
            int r1 = r0.W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.W = r1
            goto L1b
        L16:
            N6 r0 = new N6
            r0.<init>(r12, r15)
        L1b:
            java.lang.Object r15 = r0.U
            XU r1 = defpackage.XU.O
            int r2 = r0.W
            r3 = 100
            r5 = 1
            if (r2 == 0) goto L3a
            if (r2 != r5) goto L32
            long r12 = r0.T
            long r6 = r0.S
            H7 r14 = r0.R
            defpackage.Gg3.i(r15)
            goto L63
        L32:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L3a:
            defpackage.Gg3.i(r15)
            r6 = 0
            r10 = r13
            r14 = r12
            r12 = r6
            r6 = r10
        L43:
            r8 = 2500(0x9c4, double:1.235E-320)
            int r15 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r15 >= 0) goto L65
            long r8 = r14.s0
            int r15 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r15 <= 0) goto L54
            byte[] r1 = r14.j0()
            goto L69
        L54:
            r0.R = r14
            r0.S = r6
            r0.T = r12
            r0.W = r5
            java.lang.Object r15 = defpackage.R03.b(r3, r0)
            if (r15 != r1) goto L63
            goto L69
        L63:
            long r12 = r12 + r3
            goto L43
        L65:
            byte[] r1 = r14.j0()
        L69:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.H7.o(H7, long, fU):java.io.Serializable");
    }

    public static final /* synthetic */ Object p(F6 f6, H7 h7, InterfaceC4174fU interfaceC4174fU) {
        h7.getClass();
        return b0(f6, true, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x019d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x019d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0196 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x0196 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x013c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0143  */
    /* JADX WARN: Code duplicated, block: B:78:0x0158  */
    /* JADX WARN: Code duplicated, block: B:80:0x0165  */
    /* JADX WARN: Code duplicated, block: B:82:0x0171  */
    /* JADX WARN: Code duplicated, block: B:88:0x017e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0183  */
    /* JADX WARN: Code duplicated, block: B:91:0x0186  */
    /* JADX WARN: Code duplicated, block: B:92:0x018b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v13 */
    public static final C8359v6 q(H7 h7, F6 f6, X7 x7, JSONArray jSONArray) {
        JSONArray jSONArray2;
        String string;
        String string2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Object objOpt;
        Object objOpt2;
        ?? r8;
        String str;
        String strSubstring;
        h7.getClass();
        C8359v6 c8359v6 = f6.I;
        if (c8359v6 == null) {
            return null;
        }
        f6.I = null;
        JSONArray jSONArray3 = c8359v6.o;
        String strQ = AbstractC6552oM.Q(AbstractC0450Ei.A(new String[]{c8359v6.j, c8359v6.k, c8359v6.i}), "\n\n", null, null, null, 62);
        String strConcat = strQ.length() == 0 ? "" : "\n\n".concat(strQ);
        if (jSONArray3 != null && AbstractC2894ag3.b(c8359v6.g, x7.b)) {
            String str2 = c8359v6.a;
            String str3 = f6.q;
            if (jSONArray3.length() == jSONArray.length()) {
                int length = jSONArray3.length();
                int i = 0;
                while (i < length) {
                    Object objOpt3 = jSONArray3.opt(i);
                    Object objOpt4 = jSONArray.opt(i);
                    if (objOpt3 == objOpt4) {
                        jSONArray2 = jSONArray3;
                    } else if (i == jSONArray3.length() - 1 && (objOpt3 instanceof JSONObject) && (objOpt4 instanceof JSONObject)) {
                        JSONObject jSONObject3 = (JSONObject) objOpt3;
                        JSONObject jSONObject4 = (JSONObject) objOpt4;
                        if (str2.length() == 0 || str3.length() == 0) {
                            jSONArray2 = jSONArray3;
                        } else {
                            jSONArray2 = jSONArray3;
                            if (AbstractC2894ag3.b(jSONObject3.optString("role"), "user") && AbstractC2894ag3.b(jSONObject4.optString("role"), "user") && jSONObject3.length() == 2 && jSONObject4.length() == 2) {
                                Object objOpt5 = jSONObject3.opt("content");
                                String str4 = objOpt5 instanceof String ? (String) objOpt5 : null;
                                if (str4 != null) {
                                    Object objOpt6 = jSONObject4.opt("content");
                                    String str5 = objOpt6 instanceof String ? (String) objOpt6 : null;
                                    if (str5 != null) {
                                        if (strConcat.length() > 0) {
                                            r8 = 0;
                                            if (AbstractC8011tn2.l(str4, strConcat, false) && AbstractC8011tn2.l(str5, strConcat, false)) {
                                                String strSubstring2 = str4.substring(0, str4.length() - strConcat.length());
                                                strSubstring = str5.substring(0, str5.length() - strConcat.length());
                                                str = strSubstring2;
                                            }
                                        } else {
                                            r8 = 0;
                                            strSubstring = str5;
                                            str = str4;
                                        }
                                        if (!AbstractC8011tn2.l(str, str2, r8) || !AbstractC8011tn2.l(strSubstring, str3, r8) || !str.substring(r8, str.length() - str2.length()).equals(strSubstring.substring(r8, strSubstring.length() - str3.length()))) {
                                        }
                                    }
                                    if (objOpt3 instanceof JSONObject) {
                                        jSONObject = (JSONObject) objOpt3;
                                        if (AbstractC2894ag3.b(jSONObject.optString("role"), "system")) {
                                            jSONObject2 = (JSONObject) objOpt4;
                                            if (AbstractC2894ag3.b(jSONObject2.optString("role"), "system")) {
                                                objOpt = jSONObject.opt("content");
                                                objOpt2 = jSONObject2.opt("content");
                                                if (objOpt instanceof String) {
                                                    if (!AbstractC2894ag3.b(objOpt, objOpt2)) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (objOpt3 != null) {
                                        string = objOpt3.toString();
                                    } else {
                                        string = null;
                                    }
                                    if (objOpt4 != null) {
                                        string2 = objOpt4.toString();
                                    } else {
                                        string2 = null;
                                    }
                                    if (!AbstractC2894ag3.b(string, string2)) {
                                    }
                                }
                            }
                        }
                        if (objOpt3 instanceof JSONObject) {
                            jSONObject = (JSONObject) objOpt3;
                            if (AbstractC2894ag3.b(jSONObject.optString("role"), "system")) {
                                jSONObject2 = (JSONObject) objOpt4;
                                if (AbstractC2894ag3.b(jSONObject2.optString("role"), "system")) {
                                    objOpt = jSONObject.opt("content");
                                    objOpt2 = jSONObject2.opt("content");
                                    if (objOpt instanceof String) {
                                        if (!AbstractC2894ag3.b(objOpt, objOpt2)) {
                                        }
                                    }
                                }
                            }
                        }
                        if (objOpt3 != null) {
                            string = objOpt3.toString();
                        } else {
                            string = null;
                        }
                        if (objOpt4 != null) {
                            string2 = objOpt4.toString();
                        } else {
                            string2 = null;
                        }
                        if (!AbstractC2894ag3.b(string, string2)) {
                        }
                    } else {
                        jSONArray2 = jSONArray3;
                        if ((objOpt3 instanceof JSONObject) && (objOpt4 instanceof JSONObject) && i == 0) {
                            jSONObject = (JSONObject) objOpt3;
                            if (AbstractC2894ag3.b(jSONObject.optString("role"), "system")) {
                                jSONObject2 = (JSONObject) objOpt4;
                                if (AbstractC2894ag3.b(jSONObject2.optString("role"), "system")) {
                                    objOpt = jSONObject.opt("content");
                                    objOpt2 = jSONObject2.opt("content");
                                    if ((objOpt instanceof String) && (objOpt2 instanceof String)) {
                                        if (!AbstractC2894ag3.b(objOpt, objOpt2)) {
                                        }
                                    }
                                }
                            }
                        }
                        if (objOpt3 != null) {
                            string = objOpt3.toString();
                        } else {
                            string = null;
                        }
                        if (objOpt4 != null) {
                            string2 = objOpt4.toString();
                        } else {
                            string2 = null;
                        }
                        if (!AbstractC2894ag3.b(string, string2)) {
                        }
                    }
                    i++;
                    jSONArray3 = jSONArray2;
                }
                return c8359v6;
            }
        }
        h7.f0(c8359v6, "stale", "");
        return null;
    }

    public static final void t(H7 h7, F6 f6) {
        boolean z;
        h7.getClass();
        C8359v6 c8359v6 = f6.I;
        SD0 sd0N0 = null;
        if (c8359v6 != null) {
            f6.I = null;
            h7.f0(c8359v6, "cut", "");
        }
        synchronized (h7.C) {
            if (h7.X == f6) {
                h7.X = null;
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            h7.j.k(Boolean.FALSE);
        }
        if (!z || h7.t0) {
            return;
        }
        h7.r.k("AGENTIC turn done ms=" + (System.currentTimeMillis() - f6.b));
        h7.k.m();
        C5911ly1 c5911ly1 = f6.H;
        if (c5911ly1 != null) {
            h7.q.j((J7) c5911ly1.O, (String) c5911ly1.P);
        }
        synchronized (h7.C) {
            try {
                h7.o0();
                String string = h7.X == null ? AbstractC5868ln2.s0(h7.c0.toString()).toString() : "";
                if (string.length() > 0) {
                    h7.c0.setLength(0);
                    h7.r.k("AGENTIC words said mid-job outlived the turn - answered as a turn of their own");
                    sd0N0 = h7.N0(string, true, null, false, null, false, false, null);
                } else if (h7.X == null && (!h7.b0.isEmpty())) {
                    sd0N0 = h7.N0((String) h7.b0.removeFirst(), false, null, false, null, false, false, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (sd0N0 != null) {
            sd0N0.d();
        }
    }

    public static final void u(H7 h7) {
        Object nu1;
        List listQ0;
        LinkedHashSet linkedHashSetG;
        if (h7.T.compareAndSet(false, true)) {
            try {
                nu1 = (String) h7.d.a();
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Throwable thA = OU1.a(nu1);
            if (thA != null) {
                PU1.g("AGENTIC session note could not be built (", thA.getClass().getSimpleName(), ") - the session goes without it", h7.r);
                nu1 = "";
            }
            String str = (String) nu1;
            synchronized (h7.C) {
                h7.D.h(str);
            }
            try {
                AW2 aw2 = h7.e;
                MC2 mc2 = h7.R;
                synchronized (mc2) {
                    linkedHashSetG = B52.g(mc2.d, mc2.e);
                }
                C6783pC2 c6783pC2 = ((C3937eb1) aw2.Q).b;
                c6783pC2.i = B52.g(c6783pC2.i, linkedHashSetG);
            } catch (Throwable unused) {
            }
            InterfaceC0139Bi0 interfaceC0139Bi0 = h7.r;
            int iC = h7.R.c();
            MC2 mc3 = h7.R;
            synchronized (mc3) {
                listQ0 = AbstractC6552oM.q0(mc3.e);
            }
            int size = listQ0.size();
            int length = str.length();
            StringBuilder sbK = AbstractC1329Mu.k(iC, size, "AGENTIC tools frozen now=", " learned=", " note_chars=");
            sbK.append(length);
            interfaceC0139Bi0.k(sbK.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x010a  */
    /* JADX WARN: Code duplicated, block: B:48:0x010c A[Catch: all -> 0x0083, CancellationException -> 0x0087, TryCatch #1 {all -> 0x0083, blocks: (B:45:0x0105, B:48:0x010c, B:50:0x0110, B:52:0x0116, B:55:0x0139, B:56:0x013e, B:21:0x0061, B:25:0x0079, B:27:0x007f, B:32:0x008a, B:34:0x0094, B:35:0x009c, B:37:0x00d5, B:39:0x00e7, B:41:0x00fa), top: B:59:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0110 A[Catch: all -> 0x0083, CancellationException -> 0x0087, TryCatch #1 {all -> 0x0083, blocks: (B:45:0x0105, B:48:0x010c, B:50:0x0110, B:52:0x0116, B:55:0x0139, B:56:0x013e, B:21:0x0061, B:25:0x0079, B:27:0x007f, B:32:0x008a, B:34:0x0094, B:35:0x009c, B:37:0x00d5, B:39:0x00e7, B:41:0x00fa), top: B:59:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0116 A[Catch: all -> 0x0083, CancellationException -> 0x0087, TRY_LEAVE, TryCatch #1 {all -> 0x0083, blocks: (B:45:0x0105, B:48:0x010c, B:50:0x0110, B:52:0x0116, B:55:0x0139, B:56:0x013e, B:21:0x0061, B:25:0x0079, B:27:0x007f, B:32:0x008a, B:34:0x0094, B:35:0x009c, B:37:0x00d5, B:39:0x00e7, B:41:0x00fa), top: B:59:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x0116, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [u00] */
    /* JADX WARN: Type inference failed for: r1v7, types: [u00] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v3, types: [u00] */
    /* JADX WARN: Type inference failed for: r2v4, types: [u00] */
    /* JADX WARN: Type inference failed for: r2v5, types: [u00] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public static final Object v(H7 h7, C8359v6 c8359v6, XD0 xd0, B7 b7, C7 c7, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        W6 w6;
        ?? r1;
        ?? U;
        Object objA;
        Object p7;
        ?? r2;
        ?? r3;
        H7 h8 = h7;
        C8359v6 c8359v7 = c8359v6;
        h7.getClass();
        if (interfaceC4174fU instanceof W6) {
            w6 = (W6) interfaceC4174fU;
            int i = w6.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                w6.W = i - Integer.MIN_VALUE;
            } else {
                w6 = new W6(h8, interfaceC4174fU);
            }
        } else {
            w6 = new W6(h8, interfaceC4174fU);
        }
        Object obj = w6.U;
        XU xu = XU.O;
        int i2 = w6.W;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r1 = w6.T;
                C8359v6 c8359v8 = w6.S;
                h8 = w6.R;
                try {
                    Gg3.i(obj);
                    U = r1;
                    c8359v7 = c8359v8;
                    objA = obj;
                    p7 = (S7) objA;
                    if (p7 != null) {
                        r2 = U;
                        if (p7 instanceof Q7) {
                            r2 = U;
                            if (c8359v7.f.f == 0) {
                                h8.r.k("AGENTIC spec failed before its first word (" + AbstractC5868ln2.p0(100, ((Q7) p7).b) + ") - the turn sends its own request");
                                r3 = U;
                            }
                        }
                        r2.a();
                        return p7;
                    }
                    r3 = U;
                    r3.a();
                    return null;
                } catch (CancellationException e) {
                    e = e;
                    c8359v7 = c8359v8;
                    c8359v7.d.g(null);
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    r1.a();
                    throw th;
                }
            }
            Gg3.i(obj);
            U = xd0.U(new X6(c8359v7, 0));
            try {
                AbstractC8070u13 abstractC8070u13A = c8359v7.f.a(b7);
                r3 = U;
                if (!abstractC8070u13A.equals(C2120Uj2.d)) {
                    c8359v7.m = c7;
                    if (c8359v7.l) {
                        c7.a();
                    }
                    InterfaceC0139Bi0 interfaceC0139Bi0 = h8.r;
                    long jCurrentTimeMillis = c8359v7.h > 0 ? System.currentTimeMillis() - c8359v7.h : 0L;
                    interfaceC0139Bi0.k("AGENTIC spec adopted saved_ms=" + jCurrentTimeMillis + " n=" + c8359v7.c + " kept_chars=" + c8359v7.f.g + " ended=" + c8359v7.f.e.h0());
                    if (abstractC8070u13A instanceof C2224Vj2) {
                        c8359v7.d.g(null);
                        p7 = new P7(((C2224Vj2) abstractC8070u13A).d);
                        r2 = U;
                    } else {
                        C2328Wj2 c2328Wj2 = c8359v7.f;
                        w6.R = h8;
                        w6.S = c8359v7;
                        w6.T = U;
                        w6.W = 1;
                        objA = c2328Wj2.a.get() == 1 ? c2328Wj2.e.A(w6) : null;
                        if (objA == xu) {
                            return xu;
                        }
                        p7 = (S7) objA;
                        if (p7 != null) {
                            r3 = U;
                        } else {
                            r2 = U;
                            if (p7 instanceof Q7) {
                                r2 = U;
                                if (c8359v7.f.f == 0) {
                                    h8.r.k("AGENTIC spec failed before its first word (" + AbstractC5868ln2.p0(100, ((Q7) p7).b) + ") - the turn sends its own request");
                                    r3 = U;
                                }
                            }
                        }
                    }
                    r2.a();
                    return p7;
                }
                r3.a();
                return null;
            } catch (CancellationException e2) {
                e = e2;
                c8359v7.d.g(null);
                throw e;
            }
        } catch (Throwable th2) {
            th = th2;
            r1 = obj;
        }
    }

    public static final void w(H7 h7, X7 x7) {
        boolean zBooleanValue;
        h7.getClass();
        if (AbstractC2894ag3.b(x7.b, h7.q0)) {
            return;
        }
        boolean z = h7.q0.length() == 0;
        h7.q0 = x7.b;
        Boolean bool = h7.a.k;
        if (bool == null || (zBooleanValue = bool.booleanValue()) == h7.i0) {
            return;
        }
        h7.i0 = zBooleanValue;
        if (!zBooleanValue) {
            if (!h7.m0) {
                h7.r0 = null;
            }
            synchronized (h7.C) {
                I7 i7 = h7.D;
                synchronized (i7) {
                    i7.d();
                }
            }
        }
        h7.u0 = null;
        if (z) {
            return;
        }
        h7.r.k("AGENTIC brain model is now " + x7.b + " - vision=" + zBooleanValue);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object A0(InterfaceC4174fU interfaceC4174fU, String str, boolean z) {
        C4615h7 c4615h7;
        H7 h7;
        boolean z2;
        long j;
        if (interfaceC4174fU instanceof C4615h7) {
            c4615h7 = (C4615h7) interfaceC4174fU;
            int i = c4615h7.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4615h7.W = i - Integer.MIN_VALUE;
            } else {
                c4615h7 = new C4615h7(this, interfaceC4174fU);
            }
        } else {
            c4615h7 = new C4615h7(this, interfaceC4174fU);
        }
        Object objA = c4615h7.U;
        XU xu = XU.O;
        int i2 = c4615h7.W;
        if (i2 == 0) {
            Gg3.i(objA);
            long jCurrentTimeMillis = System.currentTimeMillis();
            C8289uq0 c8289uq0 = C8289uq0.m0;
            C4883i7 c4883i7 = new C4883i7(this, str, null, 0);
            c4615h7.R = this;
            c4615h7.S = z;
            c4615h7.T = jCurrentTimeMillis;
            c4615h7.W = 1;
            objA = c8289uq0.A(str, 2, c4883i7, c4615h7);
            if (objA == xu) {
                return xu;
            }
            h7 = this;
            z2 = z;
            j = jCurrentTimeMillis;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c4615h7.T;
            z2 = c4615h7.S;
            h7 = c4615h7.R;
            Gg3.i(objA);
        }
        C9265yU1 c9265yU1 = (C9265yU1) objA;
        AbstractC7981tg3.g(c4615h7.P);
        InterfaceC0139Bi0 interfaceC0139Bi0 = h7.r;
        StringBuilder sbM = AbstractC0094Ax.m("AGENTIC respelt a line with Roman words for the voice ", c9265yU1.b, " ms=", System.currentTimeMillis() - j);
        sbM.append(" ahead=");
        sbM.append(z2);
        interfaceC0139Bi0.k(sbM.toString());
        return c9265yU1.a;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B0(F6 f6, String str, InterfaceC4174fU interfaceC4174fU) {
        C5953m7 c5953m7;
        C5410k52 c5410k52;
        H7 h7;
        Throwable th;
        C5410k52 c5410k53;
        boolean z;
        if (interfaceC4174fU instanceof C5953m7) {
            c5953m7 = (C5953m7) interfaceC4174fU;
            int i = c5953m7.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5953m7.W = i - Integer.MIN_VALUE;
            } else {
                c5953m7 = new C5953m7(this, interfaceC4174fU);
            }
        } else {
            c5953m7 = new C5953m7(this, interfaceC4174fU);
        }
        Object nu1 = c5953m7.U;
        XU xu = XU.O;
        int i2 = c5953m7.W;
        if (i2 == 0) {
            Gg3.i(nu1);
            E6 e6 = f6.a;
            synchronized (e6) {
                c5410k52 = e6.k;
                e6.k = null;
            }
            if (c5410k52 != null) {
                if (AbstractC2894ag3.b((String) c5410k52.O, str)) {
                    try {
                        InterfaceC4414gN interfaceC4414gN = (InterfaceC4414gN) c5410k52.P;
                        c5953m7.R = this;
                        c5953m7.S = str;
                        c5953m7.T = c5410k52;
                        c5953m7.W = 1;
                        Object objA = ((C4682hN) interfaceC4414gN).A(c5953m7);
                        if (objA == xu) {
                            return xu;
                        }
                        h7 = this;
                        nu1 = objA;
                        c5410k53 = c5410k52;
                        ((InterfaceC8062u00) c5410k53.R).a();
                        z = nu1 instanceof NU1;
                        if (!z) {
                            if (z) {
                                return null;
                            }
                            return nu1;
                        }
                        c5953m7.R = null;
                        c5953m7.S = null;
                        c5953m7.T = null;
                        c5953m7.W = 2;
                        nu1 = h7.A0(c5953m7, str, false);
                        if (nu1 == xu) {
                            return xu;
                        }
                    } catch (Throwable th2) {
                        h7 = this;
                        th = th2;
                        c5410k53 = c5410k52;
                        AbstractC7981tg3.g(c5953m7.P);
                        nu1 = new NU1(th);
                    }
                } else {
                    c5410k52.g();
                }
            }
            h7 = this;
            c5953m7.R = null;
            c5953m7.S = null;
            c5953m7.T = null;
            c5953m7.W = 2;
            nu1 = h7.A0(c5953m7, str, false);
            if (nu1 == xu) {
                return xu;
            }
        } else if (i2 == 1) {
            c5410k53 = c5953m7.T;
            str = c5953m7.S;
            h7 = c5953m7.R;
            try {
                Gg3.i(nu1);
            } catch (Throwable th3) {
                th = th3;
                AbstractC7981tg3.g(c5953m7.P);
                nu1 = new NU1(th);
            }
            ((InterfaceC8062u00) c5410k53.R).a();
            z = nu1 instanceof NU1;
            if (!z) {
                if (z) {
                    return null;
                }
                return nu1;
            }
            c5953m7.R = null;
            c5953m7.S = null;
            c5953m7.T = null;
            c5953m7.W = 2;
            nu1 = h7.A0(c5953m7, str, false);
            if (nu1 == xu) {
                return xu;
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(nu1);
        }
        return nu1;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0150  */
    /* JADX WARN: Code duplicated, block: B:106:0x0161 A[Catch: all -> 0x0172, TryCatch #0 {, blocks: (B:104:0x0153, B:106:0x0161, B:111:0x016d), top: B:146:0x0153 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0169  */
    /* JADX WARN: Code duplicated, block: B:109:0x016a  */
    /* JADX WARN: Code duplicated, block: B:111:0x016d A[Catch: all -> 0x0172, TRY_LEAVE, TryCatch #0 {, blocks: (B:104:0x0153, B:106:0x0161, B:111:0x016d), top: B:146:0x0153 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0174  */
    /* JADX WARN: Code duplicated, block: B:118:0x0178  */
    /* JADX WARN: Code duplicated, block: B:121:0x0183  */
    /* JADX WARN: Code duplicated, block: B:122:0x0188  */
    /* JADX WARN: Code duplicated, block: B:127:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:129:0x01cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:131:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:133:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:136:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:138:0x020b  */
    /* JADX WARN: Code duplicated, block: B:146:0x0153 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x010b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x008a  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x009b  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:71:0x0100  */
    /* JADX WARN: Code duplicated, block: B:73:0x0107  */
    /* JADX WARN: Code duplicated, block: B:84:0x0129  */
    /* JADX WARN: Code duplicated, block: B:88:0x0132  */
    /* JADX WARN: Code duplicated, block: B:93:0x0142  */
    /* JADX WARN: Code duplicated, block: B:94:0x0144  */
    /* JADX WARN: Code duplicated, block: B:95:0x0146  */
    /* JADX WARN: Code duplicated, block: B:98:0x014a  */
    public final void C0(C8890x5 c8890x5, String str, long j, long j2, boolean z, Float f) {
        Object nu1;
        boolean z2;
        char c;
        int i;
        String str2;
        Locale locale;
        String strB;
        boolean z3;
        char c2;
        boolean z4;
        long jCurrentTimeMillis;
        long j3;
        boolean z5;
        int iIntValue;
        boolean z6;
        G6 g6;
        long j4;
        long j5;
        C8359v6 c8359v6;
        C8359v6 c8359v7;
        float fFloatValue;
        Y2 y2;
        try {
            c8890x5.getClass();
            nu1 = (Boolean) EZ0.X.a();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        boolean zBooleanValue = ((Boolean) nu1).booleanValue();
        synchronized (this.C) {
            z2 = this.X != null;
        }
        boolean zO0 = O0(str);
        Set set = AbstractC4779hj.a;
        if (z || (z2 && zO0)) {
            c = 1;
        } else {
            c = (z2 || zBooleanValue) ? (char) 2 : (char) 3;
        }
        if (f != null) {
            float fFloatValue2 = f.floatValue();
            if (((InterfaceC2721a3) c8890x5.d) != null) {
                C3791e3 c3791e3 = C4059f3.b;
                if (c3791e3 == null || (y2 = (Y2) c3791e3.d) == null) {
                    y2 = new Y2();
                }
                if (fFloatValue2 < y2.a) {
                    i = 2;
                } else {
                    i = fFloatValue2 >= y2.b ? 1 : 3;
                }
            }
            InterfaceC0139Bi0 interfaceC0139Bi0 = this.r;
            int length = str.length();
            if (c != 1) {
                str2 = "NOW";
            } else if (c != 2) {
                str2 = "VERIFY";
            } else {
                if (c == 3) {
                    throw null;
                }
                str2 = "SPECULATE";
            }
            locale = Locale.ROOT;
            String lowerCase = str2.toLowerCase(locale);
            if (i != 0) {
                strB = AbstractC0094Ax.b(i);
            } else {
                strB = "none";
            }
            String str3 = strB;
            StringBuilder sbK = AbstractC0094Ax.k("ATTEND line chars=", length, " path=", lowerCase, " named=");
            sbK.append(z);
            sbK.append(" busy=");
            sbK.append(zBooleanValue);
            sbK.append(" running=");
            sbK.append(z2);
            sbK.append(" model=");
            sbK.append(str3);
            interfaceC0139Bi0.k(sbK.toString());
            if (i == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i != 0 || f == null || f.floatValue() >= 0.75f) {
                c2 = 1;
                z4 = false;
            } else {
                c2 = 1;
                z4 = true;
            }
            if (c == c2) {
                P0(this, str, true, null, true, null, z3, z4, null, 148);
                return;
            }
            jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (this.C) {
                if (z3) {
                    try {
                        this.Q = 0L;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                Integer numValueOf = Integer.valueOf(this.O + 1);
                j3 = this.Q;
                if (j3 > 0 || jCurrentTimeMillis - j3 > 20000) {
                    z5 = false;
                } else {
                    z5 = true;
                }
            }
            iIntValue = numValueOf.intValue();
            if (iIntValue <= 1) {
                if (i == 2 || f == null || f.floatValue() >= 0.05f) {
                    z6 = false;
                } else {
                    z6 = true;
                }
            } else if (i == 2) {
                z6 = true;
            } else if (i == 3) {
                z6 = z5;
            } else {
                z6 = false;
            }
            if (z6) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (c == 2) {
                    if (zBooleanValue) {
                        j5 = 4500;
                    } else {
                        j5 = 1500;
                    }
                    j4 = j5;
                } else {
                    j4 = 0;
                }
                g6 = new G6(jCurrentTimeMillis2, j4, z3);
                AbstractC5030if3.f(this.B, null, 0, new C6221n7(g6, c8890x5, j, j2, null), 3);
                if (c == 3) {
                    P0(this, str, true, null, true, g6, z3, z4, null, 132);
                    return;
                } else {
                    AbstractC5030if3.f(this.B, null, 0, new C6489o7(g6, this, str, z3, z4, null), 3);
                    return;
                }
            }
            synchronized (this.C) {
                W("attendAside", str);
                this.P = true;
                this.Q = jCurrentTimeMillis;
                c8359v6 = this.Y;
                if (c8359v6 == null) {
                    c8359v7 = null;
                } else {
                    if (AbstractC8606w13.d(c8359v6.a, str)) {
                        c8359v6 = null;
                    }
                    if (c8359v6 != null) {
                        this.Y = null;
                        c8359v7 = c8359v6;
                    } else {
                        c8359v7 = null;
                    }
                }
            }
            if (c8359v7 != null) {
                f0(c8359v7, "aside", "");
            }
            InterfaceC0139Bi0 interfaceC0139Bi1 = this.r;
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            StringBuilder sbL = AbstractC1329Mu.l("ATTEND silent by=model p=", str.length(), String.format(locale, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue)}, 1)), " chars=", " line=");
            sbL.append(iIntValue);
            sbL.append(" side_talk=");
            sbL.append(z5);
            sbL.append(" - no request");
            interfaceC0139Bi1.k(sbL.toString());
        }
        i = 0;
        InterfaceC0139Bi0 interfaceC0139Bi2 = this.r;
        int length2 = str.length();
        if (c != 1) {
            str2 = "NOW";
        } else if (c != 2) {
            str2 = "VERIFY";
        } else {
            if (c == 3) {
                throw null;
            }
            str2 = "SPECULATE";
        }
        locale = Locale.ROOT;
        String lowerCase2 = str2.toLowerCase(locale);
        if (i != 0) {
            strB = AbstractC0094Ax.b(i);
        } else {
            strB = "none";
        }
        String str4 = strB;
        StringBuilder sbK2 = AbstractC0094Ax.k("ATTEND line chars=", length2, " path=", lowerCase2, " named=");
        sbK2.append(z);
        sbK2.append(" busy=");
        sbK2.append(zBooleanValue);
        sbK2.append(" running=");
        sbK2.append(z2);
        sbK2.append(" model=");
        sbK2.append(str4);
        interfaceC0139Bi2.k(sbK2.toString());
        if (i == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i != 0) {
            c2 = 1;
            z4 = false;
        } else {
            c2 = 1;
            z4 = false;
        }
        if (c == c2) {
            P0(this, str, true, null, true, null, z3, z4, null, 148);
            return;
        }
        jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.C) {
            if (z3) {
                this.Q = 0L;
            }
            Integer numValueOf2 = Integer.valueOf(this.O + 1);
            j3 = this.Q;
            if (j3 > 0) {
                z5 = false;
            } else {
                z5 = false;
            }
            iIntValue = numValueOf2.intValue();
            if (iIntValue <= 1) {
                if (i == 2) {
                }
                z6 = false;
            } else if (i == 2) {
                z6 = true;
            } else if (i == 3) {
                z6 = z5;
            } else {
                z6 = false;
            }
            if (z6) {
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                if (c == 2) {
                    if (zBooleanValue) {
                        j5 = 4500;
                    } else {
                        j5 = 1500;
                    }
                    j4 = j5;
                } else {
                    j4 = 0;
                }
                g6 = new G6(jCurrentTimeMillis3, j4, z3);
                AbstractC5030if3.f(this.B, null, 0, new C6221n7(g6, c8890x5, j, j2, null), 3);
                if (c == 3) {
                    P0(this, str, true, null, true, g6, z3, z4, null, 132);
                    return;
                } else {
                    AbstractC5030if3.f(this.B, null, 0, new C6489o7(g6, this, str, z3, z4, null), 3);
                    return;
                }
            }
            synchronized (this.C) {
                W("attendAside", str);
                this.P = true;
                this.Q = jCurrentTimeMillis;
                c8359v6 = this.Y;
                if (c8359v6 == null) {
                    c8359v7 = null;
                } else {
                    if (AbstractC8606w13.d(c8359v6.a, str)) {
                        c8359v6 = null;
                    }
                    if (c8359v6 != null) {
                        this.Y = null;
                        c8359v7 = c8359v6;
                    } else {
                        c8359v7 = null;
                    }
                }
                if (c8359v7 != null) {
                    f0(c8359v7, "aside", "");
                }
                InterfaceC0139Bi0 interfaceC0139Bi3 = this.r;
                if (f != null) {
                    fFloatValue = f.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                StringBuilder sbL2 = AbstractC1329Mu.l("ATTEND silent by=model p=", str.length(), String.format(locale, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue)}, 1)), " chars=", " line=");
                sbL2.append(iIntValue);
                sbL2.append(" side_talk=");
                sbL2.append(z5);
                sbL2.append(" - no request");
                interfaceC0139Bi3.k(sbL2.toString());
            }
        }
    }

    public final void D0(C7131qW2 c7131qW2) {
        String str;
        C5495kP2 c5495kP2 = (C5495kP2) c7131qW2.P;
        if (c5495kP2 != null) {
            if (c5495kP2.h) {
                this.A0 = true;
            }
            this.u0 = null;
            this.w0 = 0;
            this.x0 = false;
            InterfaceC0139Bi0 interfaceC0139Bi0 = this.r;
            C5495kP2 c5495kP3 = (C5495kP2) AbstractC6552oM.K((List) c7131qW2.Q);
            if (c5495kP3 == null || (str = c5495kP3.a) == null) {
                str = "-";
            }
            String str2 = c5495kP2.a;
            String str3 = c5495kP2.d;
            if (str3.length() == 0) {
                str3 = "none";
            }
            boolean z = c5495kP2.f;
            StringBuilder sbN = AbstractC0094Ax.n("AGENTIC voice swap ", str, " -> ", str2, " backup=");
            sbN.append((Object) str3);
            sbN.append(" tags=");
            sbN.append(z);
            interfaceC0139Bi0.k(sbN.toString());
        }
        if (c5495kP2 == null && ((List) c7131qW2.Q).isEmpty()) {
            return;
        }
        AbstractC5030if3.f(this.B, null, 0, new C8900x7(c7131qW2, c5495kP2, this, null), 3);
    }

    public final boolean E0() {
        return H0() != 3;
    }

    public final int H0() {
        boolean z = this.i0;
        boolean z2 = this.m0;
        if (z) {
            return 1;
        }
        return z2 ? 2 : 3;
    }

    public final void I0(C9431z6 c9431z6) {
        YJ1 yj1 = (YJ1) c9431z6.b;
        String str = null;
        String str2 = yj1 != null ? ((X7) yj1.P).b : null;
        YJ1 yj2 = this.l0;
        if (!AbstractC2894ag3.b(str2, yj2 != null ? ((X7) yj2.P).b : null)) {
            this.l0 = (YJ1) c9431z6.b;
            this.m0 = ((YJ1) c9431z6.b) != null && this.b.d;
            this.n0 = 0;
        }
        Boolean bool = this.a.k;
        this.i0 = bool != null ? bool.booleanValue() : c9431z6.a;
        int iC = AbstractC0094Ax.C(H0());
        if (iC == 1) {
            I7 i7 = this.D;
            synchronized (i7) {
                i7.d();
            }
        } else if (iC == 2) {
            I7 i8 = this.D;
            synchronized (i8) {
                i8.d();
            }
            this.r0 = null;
            this.o0.clear();
            this.p0 = null;
            synchronized (this.y0) {
                this.y0.clear();
            }
        }
        this.u0 = null;
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.r;
        boolean z = this.i0;
        if (this.m0) {
            YJ1 yj3 = this.l0;
            if (yj3 != null) {
                str = ((X7) yj3.P).b;
            }
        } else {
            str = "none";
        }
        interfaceC0139Bi0.k("AGENTIC vision swap vision=" + z + " eyes=" + str + " sight=" + NK.l(H0()).toLowerCase(Locale.ROOT));
    }

    public final boolean J0(boolean z, YJ1 yj1) {
        if (this.t0) {
            return false;
        }
        synchronized (this.C) {
            try {
                if (this.t0) {
                    return false;
                }
                C9431z6 c9431z6 = new C9431z6(z, yj1);
                if (this.X != null) {
                    this.F0 = c9431z6;
                    this.r.k("AGENTIC vision swap vision=" + z + ": after this reply");
                } else {
                    this.F0 = null;
                    I0(c9431z6);
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String K0(String str, boolean z) {
        String strC;
        String strN = AbstractC7753sq0.e.n(System.currentTimeMillis(), str, z);
        if (strN != null) {
            C3302cC2 c3302cC2 = C3302cC2.a;
            strC = C3302cC2.c("heardSoundsNote", new C5911ly1("sounds", strN));
        } else {
            strC = null;
        }
        if (z && strN != null) {
            InterfaceC0139Bi0 interfaceC0139Bi0 = this.r;
            int i = 0;
            for (int i2 = 0; i2 < strN.length(); i2++) {
                if (strN.charAt(i2) == '[') {
                    i++;
                }
            }
            interfaceC0139Bi0.k("AGENTIC sound note tags=" + i + " bundle=" + (strC != null));
        }
        C6918pi1 c6918pi1 = AbstractC7186qi1.a;
        c6918pi1.c = s0();
        String strA = c6918pi1.a(strN, str, z, this.r);
        C3449cl0 c3449cl0A = C2538Yk0.a(AbstractC3717dl0.b, strN, str, z, s0(), this.r);
        if (c3449cl0A != null && c3449cl0A.b) {
            strA = null;
        }
        String strQ = AbstractC6552oM.Q(AbstractC0450Ei.A(new String[]{strC, strA, c3449cl0A != null ? c3449cl0A.a : null}), "\n\n", null, null, null, 62);
        if (strQ.length() == 0) {
            return null;
        }
        return strQ;
    }

    public final String L0(String str) {
        boolean z;
        List list = AbstractC8656wC0.a;
        LQ1 lq1 = AbstractC5053ik2.a;
        String strF = AbstractC2018Tk0.f(str);
        int iCharCount = 0;
        int i = 0;
        while (true) {
            int length = strF.length();
            z = this.m;
            if (iCharCount >= length) {
                break;
            }
            int iCodePointAt = strF.codePointAt(iCharCount);
            iCharCount += Character.charCount(iCodePointAt);
            if (AbstractC7986th3.b(iCodePointAt, z)) {
                i++;
            }
        }
        if (i != 0) {
            StringBuilder sb = new StringBuilder(strF.length());
            int iCharCount2 = 0;
            while (iCharCount2 < strF.length()) {
                int iCodePointAt2 = strF.codePointAt(iCharCount2);
                iCharCount2 += Character.charCount(iCodePointAt2);
                if (!AbstractC7986th3.b(iCodePointAt2, z)) {
                    sb.appendCodePoint(iCodePointAt2);
                }
            }
            strF = sb.toString();
        }
        Set set = BC2.a;
        List list2 = AbstractC8656wC0.a;
        return AbstractC5868ln2.s0(AbstractC8656wC0.c(AbstractC5053ik2.a(BC2.k(AbstractC8656wC0.c(GL0.a(strF), false), 6, false)), false)).toString();
    }

    public final String M0(String str) {
        Set set = PH0.a;
        OH0 oh0 = this.n;
        if (oh0 == null || AbstractC8011tn2.o(str)) {
            return str;
        }
        return AbstractC7055qD2.k(str, " [reply_language: ", AbstractC1329Mu.i(oh0.a, " — the message above is internal and written in Hinglish; tell the user in ", oh0.a(), new StringBuilder()), "]");
    }

    public final SD0 N0(String str, boolean z, byte[] bArr, boolean z2, G6 g6, boolean z3, boolean z4, String str2) {
        byte[] bArrJ0;
        JSONObject jSONObjectM;
        C9431z6 c9431z6 = this.F0;
        if (c9431z6 != null && this.X == null) {
            this.F0 = null;
            I0(c9431z6);
        }
        this.h0 = false;
        C8359v6 c8359v6 = this.Y;
        if (c8359v6 != null) {
            this.Y = null;
        } else {
            c8359v6 = null;
        }
        String strQ = AbstractC6552oM.Q(AbstractC0450Ei.A(new String[]{str2, e0(str, z, true), null, z ? K0(str, true) : null}), "\n\n", null, null, null, 62);
        if (strQ.length() == 0) {
            strQ = null;
        }
        C8359v6 c8359v7 = (c8359v6 != null && z && bArr == null && AbstractC2894ag3.b(strQ, c8359v6.j) && AbstractC8606w13.d(c8359v6.a, str)) ? c8359v6 : null;
        if (c8359v6 != null && c8359v7 == null) {
            f0(c8359v6, "changed", "");
        }
        while (!this.H.isEmpty()) {
            this.D.m((String) this.H.removeFirst(), null);
        }
        l0();
        if (bArr == null) {
            bArrJ0 = z ? j0() : null;
        } else {
            bArrJ0 = bArr;
        }
        int i = bArr != null ? 1 : 2;
        if (bArrJ0 == null || H0() != 2) {
            jSONObjectM = this.D.m(str, bArrJ0 != null ? Base64.getEncoder().encodeToString(bArrJ0) : null);
            if (bArrJ0 != null) {
                this.p0 = new C9163y6(i, str, bArrJ0);
            }
        } else {
            jSONObjectM = this.D.m(str, null);
            v0(new C9163y6(i, str, bArrJ0));
        }
        o0();
        E6 e6 = new E6();
        long jCurrentTimeMillis = System.currentTimeMillis();
        F6 f6 = new F6(e6, jCurrentTimeMillis, k0(), new C8627w6(g6 != null, this.E != null, new C8091u6(this, 2)));
        f6.f = jSONObjectM;
        f6.g = z2;
        f6.h = g6;
        f6.o = strQ;
        f6.I = c8359v7;
        long j = this.E0;
        this.E0 = 0L;
        if (z2 && j > 0) {
            long j2 = jCurrentTimeMillis - j;
            if (0 <= j2 && j2 < 15001) {
                f6.x = j;
            }
        }
        if (z) {
            f6.q = str;
            int i2 = this.O + 1;
            this.O = i2;
            f6.j = i2;
            f6.k = this.P;
            f6.l = z3;
            f6.m = z4;
        }
        if (k0().f || this.z0.c) {
            f6.B = (k0().h || this.A0) ? new C0766Hj(0) : new C0766Hj(1);
        }
        synchronized (this.y0) {
            this.y0.clear();
        }
        f6.e = AbstractC5030if3.f(this.B, null, 2, new A7(f6, this, null), 1);
        this.X = f6;
        this.j.k(Boolean.TRUE);
        SD0 sd0 = f6.e;
        if (sd0 != null) {
            return sd0;
        }
        return null;
    }

    public final boolean O0(String str) {
        boolean z;
        synchronized (this.C) {
            z = this.X != null;
        }
        if (z) {
            return AbstractC7711sg1.c(str) || (((this.W.isEmpty() ^ true) || (this.f0.isEmpty() ^ true)) && AbstractC7711sg1.a(str));
        }
        return false;
    }

    public final boolean Q0(InterfaceC0555Fi0 interfaceC0555Fi0) {
        Object nu1;
        C7131qW2 c7131qW2;
        C7131qW2 c7131qW3;
        if (this.t0) {
            return false;
        }
        try {
            nu1 = (C5495kP2) interfaceC0555Fi0.j(this.B, new C8091u6(this, 3));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Throwable thA = OU1.a(nu1);
        if (thA != null) {
            PU1.g("AGENTIC voice swap refused: the new voice could not be built (", thA.getClass().getSimpleName(), ")", this.r);
            return false;
        }
        C5495kP2 c5495kP2 = (C5495kP2) nu1;
        String str = k0().a;
        synchronized (this.C) {
            c7131qW2 = null;
            if (!this.t0) {
                C5763lP2 c5763lP2 = this.z0;
                boolean z = this.X != null;
                Object obj = c5763lP2.b;
                c5763lP2.b = null;
                ArrayList arrayList = new ArrayList(2);
                if (obj != null && obj != c5495kP2) {
                    arrayList.add(obj);
                }
                if (z) {
                    c5763lP2.b = c5495kP2;
                    c7131qW3 = new C7131qW2(17, c7131qW2, arrayList);
                } else {
                    Object obj2 = c5763lP2.a;
                    c5763lP2.a = c5495kP2;
                    if (c5495kP2.f) {
                        c5763lP2.c = true;
                    }
                    arrayList.add(0, obj2);
                    c7131qW3 = new C7131qW2(17, c5495kP2, arrayList);
                }
                c7131qW2 = c7131qW3;
                D0(c7131qW2);
            }
        }
        if (c7131qW2 != null) {
            if (c7131qW2.P == null) {
                this.r.k(AbstractC6079mb1.f("AGENTIC voice swap ", str, " -> ", c5495kP2.a, ": after this reply"));
            }
            return true;
        }
        try {
            c5495kP2.b.close();
            InterfaceC0145Bj2 interfaceC0145Bj2 = c5495kP2.c;
            if (interfaceC0145Bj2 != null) {
                interfaceC0145Bj2.close();
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final String S0(F6 f6, String str) {
        boolean z;
        String string;
        Set set = C8658wC2.a;
        if (this.n == null) {
            String str2 = f6.q;
            if (C8658wC2.b(str2, C8658wC2.d(str2))) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        C2881ae0 c2881ae0 = new C2881ae0(new C9431z6(z), C2288Vz2.d0);
        if (str.length() == 0) {
            string = "";
        } else {
            StringBuilder sb = (StringBuilder) c2881ae0.d;
            sb.append(str);
            try {
                string = c2881ae0.a();
            } catch (Exception e) {
                Set set2 = BC2.a;
                BC2.f(e);
                string = sb.toString();
                sb.setLength(0);
                c2881ae0.a = false;
            }
        }
        return string.concat(c2881ae0.b());
    }

    public final String T0(C5495kP2 c5495kP2, String str) {
        if (!c5495kP2.f && !this.z0.c) {
            return str;
        }
        if (!c5495kP2.h && !this.A0) {
            return AbstractC1226Lu0.f(str);
        }
        List list = AbstractC0974Jj.a;
        return AbstractC5868ln2.s0(AbstractC0974Jj.f(AbstractC0974Jj.e(C3673dc.f0, str))).toString();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01c5 A[LOOP:2: B:97:0x01ae->B:102:0x01c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:107:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:111:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:113:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:114:0x0200  */
    /* JADX WARN: Code duplicated, block: B:116:0x0218 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:117:0x0219  */
    /* JADX WARN: Code duplicated, block: B:119:0x0222  */
    /* JADX WARN: Code duplicated, block: B:121:0x023b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:122:0x023c  */
    /* JADX WARN: Code duplicated, block: B:126:0x024a  */
    /* JADX WARN: Code duplicated, block: B:127:0x024c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0257  */
    /* JADX WARN: Code duplicated, block: B:134:0x025f  */
    /* JADX WARN: Code duplicated, block: B:135:0x0263  */
    /* JADX WARN: Code duplicated, block: B:137:0x026b  */
    /* JADX WARN: Code duplicated, block: B:139:0x0273  */
    /* JADX WARN: Code duplicated, block: B:141:0x0294 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:144:0x0298  */
    /* JADX WARN: Code duplicated, block: B:146:0x029c  */
    /* JADX WARN: Code duplicated, block: B:148:0x02bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:155:0x00f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x01cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x01cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x01c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x01c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:33:0x00dc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f6 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:45:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00fc A[Catch: all -> 0x00ff, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:39:0x00f1, B:46:0x00fc), top: B:155:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x010a  */
    /* JADX WARN: Code duplicated, block: B:54:0x010c  */
    /* JADX WARN: Code duplicated, block: B:56:0x010f  */
    /* JADX WARN: Code duplicated, block: B:59:0x011d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0120  */
    /* JADX WARN: Code duplicated, block: B:62:0x0124  */
    /* JADX WARN: Code duplicated, block: B:79:0x0169  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:88:0x018d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0197  */
    /* JADX WARN: Code duplicated, block: B:96:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b4  */
    public final Object U0(F6 f6, C5495kP2 c5495kP2, String str, String str2, TJ1 tj1, InterfaceC4174fU interfaceC4174fU) {
        G7 g7;
        String str3;
        TJ1 tj2;
        String string;
        F6 f7;
        H7 h7;
        H7 h8;
        Object obj;
        TJ1 tj3;
        int i;
        G7 g8;
        int i2;
        String str4;
        ListIterator listIterator;
        Object objPrevious;
        String str5;
        ArrayList arrayListH;
        String str6;
        Iterator it;
        String str7;
        List list;
        Iterator it2;
        ZB0 zb0;
        G7 g9;
        Object objC;
        H7 h9;
        int i3;
        F6 f8;
        TJ1 tj4;
        String str8;
        C4883i7 c4883i7;
        SD0 sd0;
        Object objH;
        AbstractC0660Gi1 abstractC0660Gi1;
        String str9;
        C5495kP2 c5495kP3 = c5495kP2;
        if (interfaceC4174fU instanceof G7) {
            g7 = (G7) interfaceC4174fU;
            int i4 = g7.Z;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                g7.Z = i4 - Integer.MIN_VALUE;
            } else {
                g7 = new G7(this, interfaceC4174fU);
            }
        } else {
            g7 = new G7(this, interfaceC4174fU);
        }
        Object obj2 = g7.X;
        XU xu = XU.O;
        switch (g7.Z) {
            case 0:
                Gg3.i(obj2);
                if (c5495kP3.g && AbstractC1226Lu0.c(str)) {
                    g7.R = this;
                    g7.S = f6;
                    g7.T = c5495kP3;
                    str3 = str2;
                    g7.U = str3;
                    g7.V = tj1;
                    g7.Z = 1;
                    Object objB0 = B0(f6, str, g7);
                    if (objB0 == xu) {
                        return xu;
                    }
                    h8 = this;
                    obj = objB0;
                    f7 = f6;
                    tj3 = tj1;
                    string = (String) obj;
                    if (string == null) {
                        if (!tj3.b()) {
                            g7.R = null;
                            g7.S = null;
                            g7.T = null;
                            g7.U = null;
                            g7.V = null;
                            g7.Z = 2;
                            if (h8.Z(f7, str3, false, "roman words the respelling did not clear", g7) == xu) {
                                return xu;
                            }
                        }
                        return UG2.a;
                    }
                    H7 h10 = h8;
                    tj2 = tj3;
                    h7 = h10;
                } else {
                    str3 = str2;
                    tj2 = tj1;
                    string = str;
                    f7 = f6;
                    h7 = this;
                }
                synchronized (tj2) {
                    i = tj2.c;
                    if (i == 4) {
                        return UG2.a;
                    }
                    if (i == 1) {
                        tj2.c = 2;
                        break;
                    }
                    g8 = g7;
                    if (f7.w == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    if (i2 != 0) {
                        f7.w = System.currentTimeMillis();
                    }
                    h7.B0 = c5495kP3.a;
                    if (!c5495kP3.f) {
                        string = str3;
                    } else if (c5495kP3.h) {
                        List list2 = AbstractC0974Jj.a;
                        str4 = f7.C;
                        string = AbstractC5868ln2.s0(string).toString();
                        if (str4 != null && str4.length() != 0 && string.length() != 0 && ((zb0 = (ZB0) AbstractC6552oM.K(AbstractC0974Jj.b(string))) == null || zb0.O != 0)) {
                            string = NK.g(str4, " ", string);
                        }
                        ArrayList arrayListG = AbstractC0974Jj.g(string);
                        listIterator = arrayListG.listIterator(arrayListG.size());
                        while (true) {
                            if (listIterator.hasPrevious()) {
                                objPrevious = listIterator.previous();
                                arrayListH = AbstractC0974Jj.h((String) objPrevious);
                                str6 = (String) AbstractC6552oM.K(arrayListH);
                                if (str6 != null && !AbstractC0974Jj.b.contains(str6)) {
                                    if (arrayListH.isEmpty()) {
                                        it = arrayListH.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                str7 = (String) it.next();
                                                list = AbstractC0974Jj.a;
                                                if ((list instanceof Collection) || !list.isEmpty()) {
                                                    it2 = list.iterator();
                                                    while (true) {
                                                        if (!it2.hasNext()) {
                                                            continue;
                                                        } else if (AbstractC8011tn2.u(str7, (String) it2.next(), false)) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                objPrevious = null;
                            }
                        }
                        str5 = (String) objPrevious;
                        if (str5 == null) {
                            str5 = f7.C;
                        }
                        f7.C = str5;
                    }
                    if (c5495kP3.g) {
                        g9 = g8;
                        InterfaceC0145Bj2 interfaceC0145Bj2 = c5495kP3.b;
                        g9.R = h7;
                        g9.S = f7;
                        g9.T = str3;
                        g9.U = tj2;
                        g9.V = null;
                        g9.W = i2;
                        g9.Z = 4;
                        objC = interfaceC0145Bj2.c(string, g9);
                        if (objC == xu) {
                            return xu;
                        }
                        h9 = h7;
                        i3 = i2;
                        f8 = f7;
                        tj4 = tj2;
                        str8 = str3;
                        obj2 = objC;
                        abstractC0660Gi1 = (AbstractC0660Gi1) obj2;
                        if (tj4.b()) {
                            if (i3 != 0) {
                                f8.w = 0L;
                            }
                            return UG2.a;
                        }
                        if (AbstractC2894ag3.b(abstractC0660Gi1, C0452Ei1.c)) {
                            h9.w0 = 0;
                        } else if (!AbstractC2894ag3.b(abstractC0660Gi1, C0452Ei1.a)) {
                            if (AbstractC2894ag3.b(abstractC0660Gi1, C0452Ei1.b)) {
                                g9.R = null;
                                g9.S = null;
                                g9.T = null;
                                g9.U = null;
                                g9.Z = 5;
                                if (h9.Z(f8, str8, false, "no audio for this line", g9) == xu) {
                                    return xu;
                                }
                                return UG2.a;
                            }
                            if (abstractC0660Gi1 instanceof C0556Fi1) {
                                str9 = ((C0556Fi1) abstractC0660Gi1).a;
                                g9.R = null;
                                g9.S = null;
                                g9.T = null;
                                g9.U = null;
                                g9.Z = 6;
                                if (h9.Z(f8, str8, true, str9, g9) == xu) {
                                    return xu;
                                }
                                return UG2.a;
                            }
                        }
                        return UG2.a;
                    }
                    c4883i7 = new C4883i7(c5495kP3, string, null, 1);
                    g9 = g8;
                    g9.R = h7;
                    g9.S = f7;
                    g9.T = str3;
                    g9.U = tj2;
                    g9.V = null;
                    g9.W = i2;
                    g9.Z = 3;
                    sd0 = (SD0) g9.P.N(Rg3.X);
                    if (sd0 == null) {
                        objH = c4883i7.k(g9);
                    } else {
                        objH = AbstractC8746wY2.h(new C5685l7(c4883i7, f7, h7, sd0, null), g9);
                    }
                    if (objH == xu) {
                        return xu;
                    }
                    h9 = h7;
                    i3 = i2;
                    f8 = f7;
                    tj4 = tj2;
                    str8 = str3;
                    obj2 = objH;
                    abstractC0660Gi1 = (AbstractC0660Gi1) obj2;
                    if (tj4.b()) {
                        if (i3 != 0 && !f8.u) {
                            f8.w = 0L;
                        }
                        return UG2.a;
                    }
                    if (AbstractC2894ag3.b(abstractC0660Gi1, C0452Ei1.c)) {
                        h9.w0 = 0;
                    } else if (!AbstractC2894ag3.b(abstractC0660Gi1, C0452Ei1.a)) {
                        if (AbstractC2894ag3.b(abstractC0660Gi1, C0452Ei1.b)) {
                            g9.R = null;
                            g9.S = null;
                            g9.T = null;
                            g9.U = null;
                            g9.Z = 5;
                            if (h9.Z(f8, str8, false, "no audio for this line", g9) == xu) {
                                return xu;
                            }
                            return UG2.a;
                        }
                        if (abstractC0660Gi1 instanceof C0556Fi1) {
                            str9 = ((C0556Fi1) abstractC0660Gi1).a;
                            g9.R = null;
                            g9.S = null;
                            g9.T = null;
                            g9.U = null;
                            g9.Z = 6;
                            if (h9.Z(f8, str8, true, str9, g9) == xu) {
                                return xu;
                            }
                            return UG2.a;
                        }
                    }
                    return UG2.a;
                }
            case 1:
                tj3 = g7.V;
                String str10 = (String) g7.U;
                C5495kP2 c5495kP4 = (C5495kP2) g7.T;
                f7 = g7.S;
                h8 = g7.R;
                Gg3.i(obj2);
                obj = obj2;
                str3 = str10;
                c5495kP3 = c5495kP4;
                string = (String) obj;
                if (string == null) {
                    if (!tj3.b()) {
                        g7.R = null;
                        g7.S = null;
                        g7.T = null;
                        g7.U = null;
                        g7.V = null;
                        g7.Z = 2;
                        if (h8.Z(f7, str3, false, "roman words the respelling did not clear", g7) == xu) {
                            return xu;
                        }
                    }
                    return UG2.a;
                }
                H7 h11 = h8;
                tj2 = tj3;
                h7 = h11;
                synchronized (tj2) {
                    i = tj2.c;
                    if (i == 4) {
                        return UG2.a;
                    }
                    if (i == 1) {
                        tj2.c = 2;
                        break;
                    }
                    g8 = g7;
                    if (f7.w == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    if (i2 != 0) {
                        f7.w = System.currentTimeMillis();
                    }
                    h7.B0 = c5495kP3.a;
                    if (!c5495kP3.f) {
                        string = str3;
                    } else if (c5495kP3.h) {
                        List list3 = AbstractC0974Jj.a;
                        str4 = f7.C;
                        string = AbstractC5868ln2.s0(string).toString();
                        if (str4 != null) {
                            string = NK.g(str4, " ", string);
                        }
                        ArrayList arrayListG2 = AbstractC0974Jj.g(string);
                        listIterator = arrayListG2.listIterator(arrayListG2.size());
                        while (true) {
                            if (listIterator.hasPrevious()) {
                                objPrevious = listIterator.previous();
                                arrayListH = AbstractC0974Jj.h((String) objPrevious);
                                str6 = (String) AbstractC6552oM.K(arrayListH);
                                if (str6 != null) {
                                    if (arrayListH.isEmpty()) {
                                        it = arrayListH.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                str7 = (String) it.next();
                                                list = AbstractC0974Jj.a;
                                                if (list instanceof Collection) {
                                                    it2 = list.iterator();
                                                    while (true) {
                                                        if (!it2.hasNext()) {
                                                            continue;
                                                        } else if (AbstractC8011tn2.u(str7, (String) it2.next(), false)) {
                                                        }
                                                    }
                                                } else {
                                                    it2 = list.iterator();
                                                    while (true) {
                                                        if (!it2.hasNext()) {
                                                            continue;
                                                        } else if (AbstractC8011tn2.u(str7, (String) it2.next(), false)) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                objPrevious = null;
                            }
                        }
                        str5 = (String) objPrevious;
                        if (str5 == null) {
                            str5 = f7.C;
                        }
                        f7.C = str5;
                    }
                    if (c5495kP3.g) {
                        g9 = g8;
                        InterfaceC0145Bj2 interfaceC0145Bj3 = c5495kP3.b;
                        g9.R = h7;
                        g9.S = f7;
                        g9.T = str3;
                        g9.U = tj2;
                        g9.V = null;
                        g9.W = i2;
                        g9.Z = 4;
                        objC = interfaceC0145Bj3.c(string, g9);
                        if (objC == xu) {
                            return xu;
                        }
                        h9 = h7;
                        i3 = i2;
                        f8 = f7;
                        tj4 = tj2;
                        str8 = str3;
                        obj2 = objC;
                        abstractC0660Gi1 = (AbstractC0660Gi1) obj2;
                        if (tj4.b()) {
                            if (i3 != 0) {
                                f8.w = 0L;
                            }
                            return UG2.a;
                        }
                        if (AbstractC2894ag3.b(abstractC0660Gi1, C0452Ei1.c)) {
                            h9.w0 = 0;
                        } else if (!AbstractC2894ag3.b(abstractC0660Gi1, C0452Ei1.a)) {
                            if (AbstractC2894ag3.b(abstractC0660Gi1, C0452Ei1.b)) {
                                g9.R = null;
                                g9.S = null;
                                g9.T = null;
                                g9.U = null;
                                g9.Z = 5;
                                if (h9.Z(f8, str8, false, "no audio for this line", g9) == xu) {
                                    return xu;
                                }
                                return UG2.a;
                            }
                            if (abstractC0660Gi1 instanceof C0556Fi1) {
                                str9 = ((C0556Fi1) abstractC0660Gi1).a;
                                g9.R = null;
                                g9.S = null;
                                g9.T = null;
                                g9.U = null;
                                g9.Z = 6;
                                if (h9.Z(f8, str8, true, str9, g9) == xu) {
                                    return xu;
                                }
                                return UG2.a;
                            }
                        }
                        return UG2.a;
                    }
                    c4883i7 = new C4883i7(c5495kP3, string, null, 1);
                    g9 = g8;
                    g9.R = h7;
                    g9.S = f7;
                    g9.T = str3;
                    g9.U = tj2;
                    g9.V = null;
                    g9.W = i2;
                    g9.Z = 3;
                    sd0 = (SD0) g9.P.N(Rg3.X);
                    if (sd0 == null) {
                        objH = c4883i7.k(g9);
                    } else {
                        objH = AbstractC8746wY2.h(new C5685l7(c4883i7, f7, h7, sd0, null), g9);
                    }
                    if (objH == xu) {
                        return xu;
                    }
                    h9 = h7;
                    i3 = i2;
                    f8 = f7;
                    tj4 = tj2;
                    str8 = str3;
                    obj2 = objH;
                    abstractC0660Gi1 = (AbstractC0660Gi1) obj2;
                    if (tj4.b()) {
                        if (i3 != 0) {
                            f8.w = 0L;
                        }
                        return UG2.a;
                    }
                    if (AbstractC2894ag3.b(abstractC0660Gi1, C0452Ei1.c)) {
                        h9.w0 = 0;
                    } else if (!AbstractC2894ag3.b(abstractC0660Gi1, C0452Ei1.a)) {
                        if (AbstractC2894ag3.b(abstractC0660Gi1, C0452Ei1.b)) {
                            g9.R = null;
                            g9.S = null;
                            g9.T = null;
                            g9.U = null;
                            g9.Z = 5;
                            if (h9.Z(f8, str8, false, "no audio for this line", g9) == xu) {
                                return xu;
                            }
                            return UG2.a;
                        }
                        if (abstractC0660Gi1 instanceof C0556Fi1) {
                            str9 = ((C0556Fi1) abstractC0660Gi1).a;
                            g9.R = null;
                            g9.S = null;
                            g9.T = null;
                            g9.U = null;
                            g9.Z = 6;
                            if (h9.Z(f8, str8, true, str9, g9) == xu) {
                                return xu;
                            }
                            return UG2.a;
                        }
                    }
                    return UG2.a;
                }
            case 2:
                Gg3.i(obj2);
                return UG2.a;
            case 3:
                i3 = g7.W;
                tj4 = (TJ1) g7.U;
                str8 = (String) g7.T;
                f8 = g7.S;
                h9 = g7.R;
                Gg3.i(obj2);
                g9 = g7;
                abstractC0660Gi1 = (AbstractC0660Gi1) obj2;
                if (tj4.b()) {
                    if (i3 != 0) {
                        f8.w = 0L;
                    }
                    return UG2.a;
                }
                if (AbstractC2894ag3.b(abstractC0660Gi1, C0452Ei1.c)) {
                    h9.w0 = 0;
                } else if (!AbstractC2894ag3.b(abstractC0660Gi1, C0452Ei1.a)) {
                    if (AbstractC2894ag3.b(abstractC0660Gi1, C0452Ei1.b)) {
                        g9.R = null;
                        g9.S = null;
                        g9.T = null;
                        g9.U = null;
                        g9.Z = 5;
                        if (h9.Z(f8, str8, false, "no audio for this line", g9) == xu) {
                            return xu;
                        }
                        return UG2.a;
                    }
                    if (abstractC0660Gi1 instanceof C0556Fi1) {
                        str9 = ((C0556Fi1) abstractC0660Gi1).a;
                        g9.R = null;
                        g9.S = null;
                        g9.T = null;
                        g9.U = null;
                        g9.Z = 6;
                        if (h9.Z(f8, str8, true, str9, g9) == xu) {
                            return xu;
                        }
                        return UG2.a;
                    }
                }
                return UG2.a;
            case 4:
                i3 = g7.W;
                tj4 = (TJ1) g7.U;
                str8 = (String) g7.T;
                f8 = g7.S;
                h9 = g7.R;
                Gg3.i(obj2);
                g9 = g7;
                abstractC0660Gi1 = (AbstractC0660Gi1) obj2;
                if (tj4.b()) {
                    if (i3 != 0) {
                        f8.w = 0L;
                    }
                    return UG2.a;
                }
                if (AbstractC2894ag3.b(abstractC0660Gi1, C0452Ei1.c)) {
                    h9.w0 = 0;
                } else if (!AbstractC2894ag3.b(abstractC0660Gi1, C0452Ei1.a)) {
                    if (AbstractC2894ag3.b(abstractC0660Gi1, C0452Ei1.b)) {
                        g9.R = null;
                        g9.S = null;
                        g9.T = null;
                        g9.U = null;
                        g9.Z = 5;
                        if (h9.Z(f8, str8, false, "no audio for this line", g9) == xu) {
                            return xu;
                        }
                        return UG2.a;
                    }
                    if (abstractC0660Gi1 instanceof C0556Fi1) {
                        str9 = ((C0556Fi1) abstractC0660Gi1).a;
                        g9.R = null;
                        g9.S = null;
                        g9.T = null;
                        g9.U = null;
                        g9.Z = 6;
                        if (h9.Z(f8, str8, true, str9, g9) == xu) {
                            return xu;
                        }
                        return UG2.a;
                    }
                }
                return UG2.a;
            case 5:
                Gg3.i(obj2);
                return UG2.a;
            case 6:
                Gg3.i(obj2);
                return UG2.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void V0() {
        InterfaceC0145Bj2 interfaceC0145Bj2 = k0().b;
        if (interfaceC0145Bj2 instanceof C2323Wi1) {
            try {
                ((C2323Wi1) interfaceC0145Bj2).a();
            } catch (Throwable unused) {
            }
        }
        if (interfaceC0145Bj2 instanceof C7762ss1) {
            try {
                C7762ss1 c7762ss1 = (C7762ss1) interfaceC0145Bj2;
                if (!c7762ss1.g0 && c7762ss1.d().length() <= 0) {
                    AbstractC5030if3.f(c7762ss1.O, AbstractC5651l00.b, 0, new C6155ms1(c7762ss1, null), 2);
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void W(String str, String str2) {
        ArrayDeque arrayDeque = this.H;
        arrayDeque.addLast(this.b.a(str, new C5911ly1("said", AbstractC5868ln2.p0(300, str2))));
        while (arrayDeque.size() > 8) {
            arrayDeque.removeFirst();
        }
    }

    public final void X() {
        F6 f6 = this.X;
        if ((f6 != null ? f6.J : 0) == 2) {
            this.h0 = true;
        }
        for (String str : AbstractC6552oM.C(AbstractC6552oM.c0(AbstractC6552oM.q0(this.f0.keySet()), AbstractC6552oM.q0(this.W)))) {
            P42 p42 = P42.a;
            M42 m42B = P42.b(System.currentTimeMillis(), str, "user_stop");
            if (m42B.a != 1) {
                this.g0.add(str);
                this.r.k("AGENTIC tool " + m42B.b + " cancel requested by=user_stop - " + (m42B.a == 3 ? "too late, already sent at ".concat(P42.c(m42B.c)) : "will not press Send"));
            }
        }
        if (!this.g0.isEmpty()) {
            this.d0.s(UG2.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006c  */
    /* JADX WARN: Code duplicated, block: B:21:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0085  */
    /* JADX WARN: Code duplicated, block: B:28:0x0094  */
    /* JADX WARN: Code duplicated, block: B:29:0x0096  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00db  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:57:0x0100  */
    /* JADX WARN: Code duplicated, block: B:59:0x0106  */
    /* JADX WARN: Code duplicated, block: B:63:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x00fa -> B:55:0x00fc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object Y(defpackage.C4682hN r22, long r23, java.lang.String r25, defpackage.InterfaceC4174fU r26) {
        /*
            Method dump skipped, instruction units count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.H7.Y(hN, long, java.lang.String, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object Z(F6 f6, String str, boolean z, String str2, InterfaceC4174fU interfaceC4174fU) {
        S6 s6;
        H7 h7;
        F6 f7;
        C5495kP2 c5495kP2;
        int i;
        if (interfaceC4174fU instanceof S6) {
            s6 = (S6) interfaceC4174fU;
            int i2 = s6.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                s6.Y = i2 - Integer.MIN_VALUE;
            } else {
                s6 = new S6(this, interfaceC4174fU);
            }
        } else {
            s6 = new S6(this, interfaceC4174fU);
        }
        Object obj = s6.W;
        XU xu = XU.O;
        int i3 = s6.Y;
        UG2 ug2 = UG2.a;
        if (i3 == 0) {
            Gg3.i(obj);
            C5495kP2 c5495kP3 = f6.c;
            InterfaceC0145Bj2 interfaceC0145Bj2 = c5495kP3.c;
            if (interfaceC0145Bj2 != null) {
                if (f6.w == 0) {
                    f6.w = System.currentTimeMillis();
                }
                this.B0 = c5495kP3.d;
                s6.R = this;
                s6.S = f6;
                s6.T = str2;
                s6.U = c5495kP3;
                s6.V = z;
                s6.Y = 1;
                Object objC = interfaceC0145Bj2.c(str, s6);
                if (objC == xu) {
                    return xu;
                }
                h7 = this;
                f7 = f6;
                c5495kP2 = c5495kP3;
                obj = objC;
            } else {
                h7 = this;
            }
            PU1.g("AGENTIC no voice could say a line (", str2, ")", h7.r);
            if (!h7.x0) {
                h7.x0 = true;
                h7.p.k("Awaaz abhi nahi chal pa rahi — jawab yahan chat me likha hai.");
            }
            if (z) {
                i = h7.w0 + 1;
                h7.w0 = i;
                if (i >= 2) {
                    f6.H = new C5911ly1(J7.R, str2);
                }
            }
            return ug2;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        z = s6.V;
        c5495kP2 = s6.U;
        str2 = s6.T;
        f7 = s6.S;
        h7 = s6.R;
        Gg3.i(obj);
        AbstractC0660Gi1 abstractC0660Gi1 = (AbstractC0660Gi1) obj;
        if (AbstractC2894ag3.b(abstractC0660Gi1, C0452Ei1.c) ? true : AbstractC2894ag3.b(abstractC0660Gi1, C0452Ei1.a)) {
            InterfaceC0139Bi0 interfaceC0139Bi0 = h7.r;
            String str3 = c5495kP2.a;
            String str4 = c5495kP2.d;
            StringBuilder sbN = AbstractC0094Ax.n("AGENTIC voice ", str3, " could not say a line (", str2, ") — ");
            sbN.append(str4);
            sbN.append(" said it");
            interfaceC0139Bi0.k(sbN.toString());
            h7.w0 = 0;
            return ug2;
        }
        if (AbstractC2894ag3.b(abstractC0660Gi1, C0452Ei1.b)) {
            PU1.g("AGENTIC backup voice ", c5495kP2.d, " was silent too", h7.r);
        } else if (abstractC0660Gi1 instanceof C0556Fi1) {
            h7.r.k("AGENTIC backup voice " + c5495kP2.d + " failed too: " + ((C0556Fi1) abstractC0660Gi1).a);
        }
        f6 = f7;
        PU1.g("AGENTIC no voice could say a line (", str2, ")", h7.r);
        if (!h7.x0) {
            h7.x0 = true;
            h7.p.k("Awaaz abhi nahi chal pa rahi — jawab yahan chat me likha hai.");
        }
        if (z) {
            i = h7.w0 + 1;
            h7.w0 = i;
            if (i >= 2) {
                f6.H = new C5911ly1(J7.R, str2);
            }
        }
        return ug2;
    }

    @Override // defpackage.GM2
    public final void a(byte[] bArr) {
        if (E0()) {
            if (this.r0 == null) {
                if (bArr == null) {
                    return;
                } else {
                    this.r0 = bArr;
                }
            }
            this.s0 = System.currentTimeMillis();
        }
    }

    public final void a0() {
        boolean z;
        long jLongValue = ((Number) this.x.a()).longValue();
        synchronized (this.C) {
            try {
                F6 f6 = this.X;
                t0(f6, jLongValue);
                z = false;
                if (f6 == null) {
                    k0().a();
                } else {
                    Set set = AbstractC7711sg1.a;
                    if (AbstractC7711sg1.b(f6.J, f6.p)) {
                        f6.s = true;
                        f6.a.d();
                        k0().a();
                    } else {
                        d0("barge-in");
                        z = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z || this.t0) {
            return;
        }
        this.k.m();
    }

    @Override // defpackage.GM2
    public final void b(byte[] bArr) {
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006e  */
    @Override // defpackage.GM2
    public final void c() {
        List listQ0;
        String str;
        String str2;
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.r;
        String strC = this.a.c();
        int iC = this.R.c();
        MC2 mc2 = this.R;
        synchronized (mc2) {
            listQ0 = AbstractC6552oM.q0(mc2.e);
        }
        int size = listQ0.size();
        boolean z = this.i0;
        if (this.m0) {
            YJ1 yj1 = this.l0;
            str = yj1 != null ? ((X7) yj1.P).b : null;
        } else {
            str = "none";
        }
        String str3 = k0().a;
        String str4 = k0().d;
        if (str4.length() == 0) {
            str4 = "none";
        }
        boolean z2 = this.E != null;
        C8711wQ c8711wQ = this.z;
        if (c8711wQ != null) {
            String strH = c8711wQ.h();
            if (AbstractC8011tn2.o(strH)) {
                strH = "-";
            }
            str2 = " plan_last=" + ((Object) strH);
            if (str2 == null) {
                str2 = "";
            }
        } else {
            str2 = "";
        }
        StringBuilder sbL = AbstractC1329Mu.l("AGENTIC connect model=", iC, strC, " tools=", " learned=");
        sbL.append(size);
        sbL.append(" vision=");
        sbL.append(z);
        sbL.append(" eyes=");
        AbstractC0707Gu0.p(sbL, str, " voice=", str3, " backup=");
        sbL.append((Object) str4);
        sbL.append(" attend=");
        sbL.append(z2);
        sbL.append(str2);
        interfaceC0139Bi0.k(sbL.toString());
        k0().b.a();
        C4815hs c4815hs = this.a;
        C3639dU c3639dU = this.B;
        synchronized (c4815hs) {
            c4815hs.m = c3639dU;
        }
        List list = X7.q;
        AbstractC6235n93.g(0L, c4815hs.f, c4815hs.a);
        if (c4815hs.i == 2) {
            c4815hs.i();
        }
        AbstractC5030if3.f(this.B, null, 0, new T6(this, null), 3);
        C8711wQ c8711wQ2 = this.z;
        if (c8711wQ2 != null) {
            AbstractC5030if3.f(this.B, null, 0, new U6(this, c8711wQ2, null), 3);
        }
        AbstractC5030if3.f(this.B, null, 0, new V6(this, null), 3);
    }

    @Override // defpackage.GM2
    public final void close() {
        C8359v6 c8359v6;
        ArrayList<C5495kP2> arrayListA;
        this.t0 = true;
        synchronized (this.C) {
            try {
                F6 f6 = this.X;
                if (f6 != null) {
                    SD0 sd0 = f6.e;
                    if (sd0 == null) {
                        sd0 = null;
                    }
                    sd0.g(null);
                    this.j.k(Boolean.FALSE);
                }
                this.X = null;
                this.b0.clear();
                c8359v6 = this.Y;
                this.Y = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c8359v6 != null) {
            f0(c8359v6, "closed", "");
        }
        this.e0.clear();
        this.f0.clear();
        this.g0.clear();
        synchronized (this.C) {
            C5763lP2 c5763lP2 = this.z0;
            arrayListA = AbstractC0450Ei.A(new Object[]{c5763lP2.a, c5763lP2.b});
        }
        for (C5495kP2 c5495kP2 : arrayListA) {
            try {
                c5495kP2.b.close();
                InterfaceC0145Bj2 interfaceC0145Bj2 = c5495kP2.c;
                if (interfaceC0145Bj2 != null) {
                    interfaceC0145Bj2.close();
                }
            } catch (Throwable unused) {
            }
        }
        AbstractC8746wY2.f(this.B, null);
    }

    @Override // defpackage.GM2
    public final void d(String str, String str2, String str3, JSONObject jSONObject) {
        boolean zK;
        boolean zK2;
        String strConcat;
        if (this.g0.remove(str)) {
            String strOptString = jSONObject.optString("sent_at");
            if (jSONObject.optBoolean("cancelled")) {
                strConcat = "cancelled before send";
            } else if (jSONObject.optBoolean("stop_too_late")) {
                strConcat = strOptString.length() > 0 ? "too late, already sent at ".concat(strOptString) : "too late, it ran to its end";
            } else {
                strConcat = "not sent - it failed before its Send (success=" + jSONObject.optBoolean("success") + ")";
            }
            this.r.k(AbstractC1258Mc0.j("AGENTIC tool ", str2, " ", strConcat));
        }
        InterfaceC4414gN interfaceC4414gN = (InterfaceC4414gN) this.e0.remove(str);
        if (interfaceC4414gN != null) {
            ((C4682hN) interfaceC4414gN).j0(jSONObject);
            return;
        }
        C5911ly1 c5911ly1 = (C5911ly1) this.f0.remove(str);
        if (c5911ly1 == null) {
            synchronized (this.C) {
                zK = this.D.k(str, jSONObject.toString());
            }
            this.r.k("AGENTIC late tool result " + str2 + " " + (zK ? "recorded" : "dropped (turn trimmed)"));
            return;
        }
        String str4 = (String) c5911ly1.O;
        long jCurrentTimeMillis = System.currentTimeMillis() - ((Number) c5911ly1.P).longValue();
        if (this.t0) {
            return;
        }
        if (!(!str4.equals("wait"))) {
            synchronized (this.C) {
                zK2 = this.D.k(str, jSONObject.toString());
            }
            InterfaceC0139Bi0 interfaceC0139Bi0 = this.r;
            String str5 = zK2 ? "recorded" : "dropped (turn trimmed)";
            StringBuilder sbM = AbstractC0094Ax.m("AGENTIC late tool result ", str4, " after ", jCurrentTimeMillis);
            sbM.append(" ms - ");
            sbM.append(str5);
            sbM.append(", nothing to report");
            interfaceC0139Bi0.k(sbM.toString());
            return;
        }
        InterfaceC0139Bi0 interfaceC0139Bi1 = this.r;
        StringBuilder sbM2 = AbstractC0094Ax.m("AGENTIC late tool result ", str4, " after ", jCurrentTimeMillis);
        sbM2.append(" ms - handed to the model as a note");
        interfaceC0139Bi1.k(sbM2.toString());
        C3816e8 c3816e8 = this.b;
        String string = jSONObject.toString();
        StringBuilder sb = new StringBuilder();
        int length = str4.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str4.charAt(i);
            if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_') {
                sb.append(cCharAt);
            }
        }
        P0(this, M0(c3816e8.a("toolLate", new C5911ly1("tool", AbstractC5868ln2.p0(60, sb.toString())), new C5911ly1("seconds", String.valueOf(AbstractC9316yf3.c(jCurrentTimeMillis / 1000, 1L))), new C5911ly1("result", AbstractC5868ln2.p0(6000, string)))), false, null, false, null, false, false, null, 252);
    }

    public final void d0(String str) {
        int size;
        F6 f6 = this.X;
        if (f6 == null) {
            return;
        }
        this.X = null;
        this.j.k(Boolean.FALSE);
        SD0 sd0 = f6.e;
        if (sd0 == null) {
            sd0 = null;
        }
        sd0.g(null);
        C8359v6 c8359v6 = f6.I;
        if (c8359v6 != null) {
            f6.I = null;
            f0(c8359v6, "cut", "");
        }
        k0().a();
        this.I.b(((Number) this.x.a()).longValue());
        String strA = f6.G.a(f6.t.toString());
        if ((!AbstractC8011tn2.o(strA)) && AbstractC2894ag3.b(f6.d.e, Boolean.TRUE)) {
            Set set = BC2.a;
            List list = AbstractC8656wC0.a;
            String strS0 = S0(f6, BC2.k(AbstractC8656wC0.c(GL0.a(strA), false), 6, false));
            if (!(!AbstractC8011tn2.o(strS0))) {
                strS0 = null;
            }
            if (strS0 != null) {
                this.D.a(strS0);
            }
        }
        C8627w6 c8627w6 = f6.d;
        synchronized (c8627w6) {
            c8627w6.g = true;
            c8627w6.d.setLength(0);
        }
        Set setT0 = AbstractC6552oM.t0(this.W);
        I7 i7 = this.D;
        synchronized (i7) {
            try {
                ArrayList arrayList = i7.f;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (AbstractC2894ag3.b(((JSONObject) obj).optString("role"), "tool")) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((JSONObject) it.next()).optString("tool_call_id"));
                }
                Set setT1 = AbstractC6552oM.t0(arrayList3);
                ArrayList<String> arrayList4 = new ArrayList();
                Iterator it2 = i7.f.iterator();
                while (it2.hasNext()) {
                    JSONArray jSONArrayOptJSONArray = ((JSONObject) it2.next()).optJSONArray("tool_calls");
                    if (jSONArrayOptJSONArray != null) {
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("id") : null;
                            if (strOptString == null) {
                                strOptString = "";
                            }
                            if (strOptString.length() > 0 && !setT1.contains(strOptString)) {
                                arrayList4.add(strOptString);
                            }
                        }
                    }
                }
                for (String str2 : arrayList4) {
                    i7.k(str2, this.b.b(setT0.contains(str2) ? "cutToolNote" : "notRunNote"));
                }
                size = arrayList4.size();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.e0.clear();
        this.W.clear();
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.r;
        int i2 = f6.J;
        StringBuilder sbB = AbstractC2868ab2.b("AGENTIC turn cut (", str, ") phase=");
        sbB.append(AbstractC6079mb1.q(i2));
        sbB.append(" owed_tools=");
        sbB.append(size);
        interfaceC0139Bi0.k(sbB.toString());
    }

    @Override // defpackage.GM2
    public final void e() {
    }

    public final String e0(String str, boolean z, boolean z2) {
        String strA;
        String str2;
        C5911ly1 c5911ly1 = this.J;
        if (c5911ly1 == null) {
            return null;
        }
        C5242jT1 c5242jT1 = (C5242jT1) c5911ly1.O;
        long jLongValue = ((Number) c5911ly1.P).longValue();
        if (z2) {
            this.J = null;
        }
        long jLongValue2 = ((Number) this.x.a()).longValue() - jLongValue;
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.r;
        if (!z || jLongValue2 > 20000) {
            if (z2) {
                interfaceC0139Bi0.k("AGENTIC cut note dropped why=" + (z ? "stale" : "not_his") + " age_ms=" + jLongValue2);
            }
            return null;
        }
        Set set = ZV.a;
        C3816e8 c3816e8 = this.b;
        if (c3816e8.h) {
            String str3 = ZV.a(str) == 2 ? "interruptedStopNote" : "interruptedNote";
            String string = AbstractC5868ln2.s0(c5242jT1.a).toString();
            if (string.length() > 200) {
                int length = string.length() - 200;
                while (length < string.length() && !Qg3.j(string.charAt(length - 1))) {
                    length++;
                }
                if (length >= string.length()) {
                    length = string.length() - 200;
                }
                string = AbstractC1329Mu.h("...", AbstractC5868ln2.w0(string.substring(length)).toString());
            }
            C5911ly1 c5911ly2 = new C5911ly1("said", string);
            String string2 = AbstractC5868ln2.s0(c5242jT1.b).toString();
            if (string2.length() > 300) {
                int i = 300;
                while (i > 0 && !Qg3.j(string2.charAt(i))) {
                    i--;
                }
                string2 = AbstractC3708dj.j(AbstractC5868ln2.u0(string2.substring(0, i != 0 ? i : 300)).toString(), "...");
            }
            strA = c3816e8.a(str3, c5911ly2, new C5911ly1("left", string2));
        } else {
            strA = null;
        }
        if (strA == null) {
            return null;
        }
        if (z2) {
            int iA = ZV.a(str);
            int length2 = c5242jT1.a.length();
            int length3 = c5242jT1.b.length();
            StringBuilder sb = new StringBuilder("AGENTIC cut note kind=");
            if (iA == 1) {
                str2 = "cut";
            } else {
                if (iA != 2) {
                    throw null;
                }
                str2 = "stop";
            }
            sb.append(str2);
            sb.append(" said_chars=");
            sb.append(length2);
            sb.append(" left_chars=");
            sb.append(length3);
            sb.append(" age_ms=");
            sb.append(jLongValue2);
            interfaceC0139Bi0.k(sb.toString());
        }
        return strA;
    }

    @Override // defpackage.GM2
    public final void f(byte[] bArr, boolean z) {
        if (E0()) {
            this.r0 = bArr;
            this.s0 = System.currentTimeMillis();
        }
    }

    public final void f0(C8359v6 c8359v6, String str, String str2) {
        if (c8359v6.f.a.compareAndSet(0, 2)) {
            c8359v6.d.g(null);
            long jCurrentTimeMillis = System.currentTimeMillis() - c8359v6.e;
            String strE = str2.length() > 0 ? AbstractC6079mb1.e(" (", AbstractC5868ln2.p0(100, str2), ")") : "";
            StringBuilder sbB = AbstractC2868ab2.b("AGENTIC spec dropped why=", str, " n=");
            sbB.append(c8359v6.c);
            sbB.append(" age_ms=");
            sbB.append(jCurrentTimeMillis);
            sbB.append(strE);
            this.r.k(sbB.toString());
        }
    }

    @Override // defpackage.GM2
    public final void g(String str) {
        byte[] bArrJ0 = j0();
        this.r.k(AbstractC1258Mc0.j("AGENTIC look nudge frame=", bArrJ0 != null ? AbstractC0094Ax.e(bArrJ0.length / 1024, "kb") : "none", " sight=", NK.l(H0()).toLowerCase(Locale.ROOT)));
        P0(this, str, false, bArrJ0, false, null, false, false, null, 248);
    }

    public final void g0(String str) {
        this.m0 = false;
        this.r0 = null;
        synchronized (this.C) {
            this.o0.clear();
            this.p0 = null;
        }
        synchronized (this.y0) {
            this.y0.clear();
        }
        this.u0 = null;
        this.p.k(str);
    }

    @Override // defpackage.GM2
    public final boolean h(String str, byte[] bArr) {
        if (!E0() || this.t0) {
            return false;
        }
        synchronized (this.y0) {
            this.y0.add(new C5911ly1(str, bArr));
            while (this.y0.size() > 3) {
                this.y0.remove(0);
            }
        }
        return true;
    }

    public final void h0() {
        boolean zE;
        this.i0 = false;
        this.j0 = true;
        synchronized (this.C) {
            zE = this.D.e();
        }
        synchronized (this.C) {
            I7 i7 = this.D;
            synchronized (i7) {
                i7.d();
            }
        }
        this.u0 = null;
        if (!this.m0) {
            this.r0 = null;
            synchronized (this.y0) {
                this.y0.clear();
            }
            InterfaceC0139Bi0 interfaceC0139Bi0 = this.p;
            String strR0 = r0();
            interfaceC0139Bi0.k((AbstractC8011tn2.o(strR0) ? "Ye LLM model" : AbstractC6079mb1.e("\"", strR0, "\" model")) + " image nahi dekh sakta — is session me photo aur screen share us tak nahi jayenge. Dekhne ke liye Settings → Voice engine me image dekhne wala model chuno.");
            return;
        }
        synchronized (this.C) {
            try {
                C9163y6 c9163y6 = this.p0;
                if (c9163y6 != null) {
                    if (!zE) {
                        c9163y6 = null;
                    }
                    if (c9163y6 != null) {
                        v0(new C9163y6(c9163y6.c, c9163y6.b, c9163y6.a));
                    }
                }
                this.p0 = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        InterfaceC0139Bi0 interfaceC0139Bi1 = this.r;
        YJ1 yj1 = this.l0;
        PU1.g("AGENTIC eyes: the brain cannot see - ", yj1 != null ? ((X7) yj1.P).b : null, " describes pictures for it from here on", interfaceC0139Bi1);
        InterfaceC0139Bi0 interfaceC0139Bi2 = this.p;
        YJ1 yj2 = this.l0;
        String str = yj2 != null ? ((X7) yj2.P).b : null;
        if (str == null) {
            str = "";
        }
        PU1.g("Ye LLM model image nahi dekh sakta — ab se photo aur screen ko \"Eyes model\" (", str, ") dekh kar ise batayega. Har tasveer pe ek request zyada lagegi.", interfaceC0139Bi2);
    }

    @Override // defpackage.GM2
    public final void i(String str) {
        boolean z = false;
        if (this.D0 != null && (AbstractC8011tn2.u(str, "[DUET START]", false) || AbstractC8011tn2.u(str, "[DUET END]", false) || AbstractC8011tn2.u(str, "[DUET IDLE]", false))) {
            P0(this, str, true, null, true, null, true, false, null, 212);
            return;
        }
        if (AbstractC8011tn2.u(str, "[", false) && !AbstractC8011tn2.u(str, "[USER]", false)) {
            z = true;
        }
        P0(this, str, !z, null, false, null, false, false, null, 252);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x007c  */
    /* JADX WARN: Code duplicated, block: B:16:0x0080  */
    /* JADX WARN: Code duplicated, block: B:17:0x0084  */
    /* JADX WARN: Code duplicated, block: B:18:0x0088  */
    /* JADX WARN: Code duplicated, block: B:19:0x008c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0090  */
    /* JADX WARN: Code duplicated, block: B:21:0x0094  */
    /* JADX WARN: Code duplicated, block: B:22:0x0096  */
    /* JADX WARN: Code duplicated, block: B:23:0x0098  */
    /* JADX WARN: Code duplicated, block: B:24:0x009a  */
    /* JADX WARN: Code duplicated, block: B:25:0x009c  */
    /* JADX WARN: Code duplicated, block: B:26:0x009e  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ab  */
    public final void i0(F6 f6, Q7 q7, String str, boolean z) {
        String strE;
        String strName;
        this.r.k("AGENTIC llm failed fault=" + q7.a + " " + AbstractC5868ln2.p0(200, q7.b));
        String strE2 = this.a.e();
        if (z) {
            strE2 = null;
        }
        if (strE2 != null) {
            EnumC6297nP0 enumC6297nP0 = q7.a;
            int iOrdinal = enumC6297nP0.ordinal();
            if (iOrdinal != 4) {
                switch (iOrdinal) {
                    case 8:
                        strE = AbstractC6079mb1.e("Your ", strE2, " model is not answering right now. Say it once more.");
                        break;
                    case 9:
                        strE = AbstractC6079mb1.e("Your ", strE2, " model is taking far too long right now. Say it once more, or pick a faster model in Settings, Voice engine.");
                        break;
                    case 10:
                        strE = AbstractC6079mb1.e("Your ", strE2, " model sent back an empty answer. Say it once more.");
                        break;
                    default:
                        switch (enumC6297nP0.ordinal()) {
                            case 0:
                                strE = "The API key of the agentic mode's LLM was rejected. Open Voice engine in Settings and enter the key again.";
                                break;
                            case 1:
                                strE = "The LLM account has run out of credit. Add balance there, or pick another model in Settings, Voice engine.";
                                break;
                            case 2:
                                strE = "The chosen LLM model was not found on this provider. Open Voice engine in Settings and pick a model from the list.";
                                break;
                            case 3:
                                strE = "This LLM model cannot use tools, so it will not work in agentic mode. Pick a model with tool calling in Settings, Voice engine.";
                                break;
                            case 4:
                                strE = "The LLM is rate limiting right now. Say it again in a little while.";
                                break;
                            case 5:
                                strE = "Today's limit for the free model is used up. It works again tomorrow, or add credit on OpenRouter.";
                                break;
                            case 6:
                                strE = "This API key's quota for this model is used up for today. It works again tomorrow, or pick another model in Settings, Voice engine.";
                                break;
                            case 7:
                                strE = "No free model is working right now. Try again in a little while, or pick your own model in Settings, Voice engine.";
                                break;
                            case 8:
                                strE = "The LLM server is not answering right now. Say it once more.";
                                break;
                            case 9:
                                strE = "This LLM model is taking far too long right now. Say it once more, or pick a faster model in Settings, Voice engine.";
                                break;
                            case 10:
                                strE = "The model sent back an empty answer. Say it once more.";
                                break;
                            case 11:
                                strE = "The LLM refused the request. Check the model and the URL in Settings, Voice engine.";
                                break;
                            case 12:
                                strE = "The Agentic plan's limit is used up. Normal mode runs until it opens again.";
                                break;
                            case TYPE_UINT32_VALUE:
                                strE = "This task reached its own limit, so it stopped here. The rest of the conversation goes on.";
                                break;
                            case TYPE_ENUM_VALUE:
                                strE = "The Agentic plan is not active. Renew it on our website's dashboard - until then normal mode runs.";
                                break;
                            case TYPE_SFIXED32_VALUE:
                                strE = "The Agentic plan cannot run on this phone right now. Normal mode runs until then.";
                                break;
                            case 16:
                                strE = "The Agentic plan's server is busy right now. Say it again in a little while.";
                                break;
                            default:
                                throw new C6288nN();
                        }
                        break;
                }
            } else {
                strE = AbstractC6079mb1.e("Your ", strE2, " model is rate limiting right now. Say it again in a little while.");
            }
        } else {
            switch (q7.a.ordinal()) {
                case 0:
                    strE = "The API key of the agentic mode's LLM was rejected. Open Voice engine in Settings and enter the key again.";
                    break;
                case 1:
                    strE = "The LLM account has run out of credit. Add balance there, or pick another model in Settings, Voice engine.";
                    break;
                case 2:
                    strE = "The chosen LLM model was not found on this provider. Open Voice engine in Settings and pick a model from the list.";
                    break;
                case 3:
                    strE = "This LLM model cannot use tools, so it will not work in agentic mode. Pick a model with tool calling in Settings, Voice engine.";
                    break;
                case 4:
                    strE = "The LLM is rate limiting right now. Say it again in a little while.";
                    break;
                case 5:
                    strE = "Today's limit for the free model is used up. It works again tomorrow, or add credit on OpenRouter.";
                    break;
                case 6:
                    strE = "This API key's quota for this model is used up for today. It works again tomorrow, or pick another model in Settings, Voice engine.";
                    break;
                case 7:
                    strE = "No free model is working right now. Try again in a little while, or pick your own model in Settings, Voice engine.";
                    break;
                case 8:
                    strE = "The LLM server is not answering right now. Say it once more.";
                    break;
                case 9:
                    strE = "This LLM model is taking far too long right now. Say it once more, or pick a faster model in Settings, Voice engine.";
                    break;
                case 10:
                    strE = "The model sent back an empty answer. Say it once more.";
                    break;
                case 11:
                    strE = "The LLM refused the request. Check the model and the URL in Settings, Voice engine.";
                    break;
                case 12:
                    strE = "The Agentic plan's limit is used up. Normal mode runs until it opens again.";
                    break;
                case TYPE_UINT32_VALUE:
                    strE = "This task reached its own limit, so it stopped here. The rest of the conversation goes on.";
                    break;
                case TYPE_ENUM_VALUE:
                    strE = "The Agentic plan is not active. Renew it on our website's dashboard - until then normal mode runs.";
                    break;
                case TYPE_SFIXED32_VALUE:
                    strE = "The Agentic plan cannot run on this phone right now. Normal mode runs until then.";
                    break;
                case 16:
                    strE = "The Agentic plan's server is busy right now. Say it again in a little while.";
                    break;
                default:
                    throw new C6288nN();
            }
        }
        if (this.n == null) {
            strE = str;
        }
        C8627w6 c8627w6 = f6.d;
        c8627w6.a(true);
        c8627w6.c(strE);
        f6.a.c(strE.concat(" "));
        if (q7.a.b()) {
            J7 j7 = J7.S;
            Bb3 bb3 = q7.f;
            if (bb3 == null || (strName = bb3.i()) == null) {
                strName = q7.a.name();
            }
            f6.H = new C5911ly1(j7, strName);
            return;
        }
        J7 j8 = J7.P;
        if (z && q7.a.c()) {
            f6.H = new C5911ly1(j8, q7.a.name());
            return;
        }
        if (q7.a.c()) {
            f6.H = new C5911ly1(J7.O, q7.a.name());
            return;
        }
        EnumC6297nP0 enumC6297nP1 = q7.a;
        enumC6297nP1.getClass();
        if (enumC6297nP1 != EnumC6297nP0.U && enumC6297nP1 != EnumC6297nP0.W && enumC6297nP1 != EnumC6297nP0.V) {
            int i = this.v0 + 1;
            this.v0 = i;
            if (i < 3) {
                return;
            }
        }
        f6.H = new C5911ly1(j8, q7.a.name());
    }

    @Override // defpackage.GM2
    public final void j() {
        boolean z;
        synchronized (this.C) {
            try {
                this.J = null;
                this.I.b(((Number) this.x.a()).longValue());
                if (this.X != null) {
                    d0("interrupt");
                    z = true;
                } else {
                    k0().a();
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            AbstractC5030if3.f(this.B, null, 0, new Y6(this, null), 3);
        }
    }

    public final byte[] j0() {
        byte[] bArr = this.r0;
        if (bArr == null || !E0() || System.currentTimeMillis() - this.s0 > 10000) {
            return null;
        }
        return bArr;
    }

    @Override // defpackage.GM2
    public final void k(String str) {
        if (AbstractC8011tn2.o(str)) {
            return;
        }
        synchronized (this.C) {
            this.D.m(str, null);
        }
    }

    public final C5495kP2 k0() {
        return (C5495kP2) this.z0.a;
    }

    @Override // defpackage.GM2
    public final boolean l(String str) {
        return false;
    }

    public final boolean l0() {
        StringBuilder sb = this.c0;
        String string = AbstractC5868ln2.s0(sb.toString()).toString();
        sb.setLength(0);
        if (string.length() == 0) {
            return false;
        }
        this.D.m(this.b.a("meanwhile", new C5911ly1("said", string)), null);
        this.h0 = false;
        return true;
    }

    @Override // defpackage.GM2
    public final void m(String str, byte[] bArr) {
        boolean zO = AbstractC8011tn2.o(str);
        C3816e8 c3816e8 = this.b;
        String strB = zO ? c3816e8.b("photoAsk") : str;
        int iC = AbstractC0094Ax.C(H0());
        if (iC == 0) {
            P0(this, NK.g(c3816e8.b("photoNote"), " ", strB), true, bArr, false, null, false, false, null, 248);
        } else if (iC == 1) {
            P0(this, strB, true, bArr, false, null, false, false, null, 248);
        } else {
            if (iC != 2) {
                return;
            }
            P0(this, AbstractC1258Mc0.k(c3816e8.b("noVisionNote"), " (llm_model: ", r0(), ") ", strB), true, null, false, null, false, false, null, 252);
        }
    }

    public final String m0(C5495kP2 c5495kP2, String str) {
        if (c5495kP2.h) {
            str = AbstractC0974Jj.a(str);
        }
        return T0(c5495kP2, L0(str));
    }

    public final void n0(C9474zF2 c9474zF2) {
        synchronized (this.G) {
            this.G.addLast(c9474zF2);
            while (this.G.size() > 12) {
                this.G.removeFirst();
            }
        }
    }

    public final void o0() {
        C7131qW2 c7131qW2;
        C9431z6 c9431z6 = this.F0;
        Object obj = null;
        if (c9431z6 != null && this.X == null) {
            this.F0 = null;
            I0(c9431z6);
        }
        C5763lP2 c5763lP2 = this.z0;
        if (c5763lP2.b == null) {
            return;
        }
        boolean z = this.X != null;
        Object obj2 = c5763lP2.b;
        if (obj2 == null || z) {
            c7131qW2 = new C7131qW2(17, obj, Q50.O);
        } else {
            c5763lP2.b = null;
            C5495kP2 c5495kP2 = (C5495kP2) obj2;
            Object obj3 = c5763lP2.a;
            c5763lP2.a = c5495kP2;
            if (c5495kP2.f) {
                c5763lP2.c = true;
            }
            c7131qW2 = new C7131qW2(17, c5495kP2, Collections.singletonList(obj3));
        }
        D0(c7131qW2);
    }

    public final void p0(String str, List list) {
        LinkedHashSet linkedHashSetG;
        boolean zContains;
        boolean zAdd;
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC0094Ax.w((String) it.next(), arrayList);
        }
        List listC = AbstractC6552oM.C(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listC) {
            String str2 = (String) obj;
            if (str2.length() > 0 && !this.f.contains(str2)) {
                MC2 mc2 = this.R;
                synchronized (mc2) {
                    zContains = mc2.d.contains(str2);
                }
                if (!zContains && ((JSONObject) ((Map) ((C3208br2) this.e.P).getValue()).get(str2)) != null) {
                    synchronized (this.S) {
                        zAdd = this.S.add(str2);
                    }
                    if (zAdd) {
                        arrayList2.add(obj);
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            String str3 = (String) obj2;
            MC2 mc3 = this.R;
            synchronized (mc3) {
                linkedHashSetG = B52.g(mc3.d, mc3.e);
            }
            if (!linkedHashSetG.contains(str3)) {
                arrayList3.add(obj2);
            }
        }
        if (!arrayList3.isEmpty()) {
            this.r.k(AbstractC6079mb1.f("AGENTIC tools deferred +", AbstractC6552oM.Q(arrayList3, ",", null, null, null, 62), " (", str, ")"));
        }
        try {
            this.h.k(z0());
        } catch (Throwable unused) {
        }
    }

    public final String q0(C9163y6 c9163y6, C3544d7 c3544d7) {
        Object nu1;
        String str;
        YJ1 yj1 = this.l0;
        if (yj1 == null || !this.m0) {
            return this.b.b("eyesMissed");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        XD0 xd0 = new XD0((SD0) c3544d7.P.N(Rg3.X));
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        C2020Tk2 c2020Tk2F = AbstractC5030if3.f(this.B, null, 0, new C3276c7(atomicBoolean, xd0, null), 3);
        try {
            try {
                nu1 = yj1.q(Base64.getEncoder().encodeToString(c9163y6.a), c9163y6.b, xd0);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Throwable thA = OU1.a(nu1);
            if (thA != null) {
                String simpleName = thA.getClass().getSimpleName();
                String message = thA.getMessage();
                nu1 = new C9520zR0(simpleName + ": " + (message != null ? AbstractC5868ln2.p0(80, message) : null));
            }
            DR0 dr0 = (DR0) nu1;
            c2020Tk2F.g(null);
            xd0.g(null);
            AbstractC7981tg3.g(c3544d7.P);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (dr0 instanceof BR0) {
                this.n0 = 0;
                InterfaceC0139Bi0 interfaceC0139Bi0 = this.r;
                String strD = AbstractC7896tN0.d(c9163y6.c);
                String str2 = ((X7) yj1.P).b;
                int length = c9163y6.a.length / 1024;
                BR0 br0 = (BR0) dr0;
                int length2 = br0.a.length();
                StringBuilder sbN = AbstractC0094Ax.n("AGENTIC eyes: ", strD, " described by ", str2, " in ");
                sbN.append(jCurrentTimeMillis2);
                sbN.append(" ms (kb=");
                sbN.append(length);
                sbN.append(" chars=");
                sbN.append(length2);
                sbN.append(")");
                interfaceC0139Bi0.k(sbN.toString());
                C3816e8 c3816e8 = this.b;
                int i = c9163y6.c;
                if (i == 1) {
                    str = "eyesPhoto";
                } else if (i == 2) {
                    str = "eyesScreen";
                } else {
                    if (i != 3) {
                        throw null;
                    }
                    str = "eyesFile";
                }
                return c3816e8.a(str, new C5911ly1("seen", br0.a));
            }
            if (dr0 instanceof AR0) {
                this.r.k(AbstractC6079mb1.f("AGENTIC eyes: ", ((X7) yj1.P).b, " will not look at a picture (", ((AR0) dr0).a, ") - eyes off for the session"));
                g0("\"Eyes model\" (" + ((X7) yj1.P).b + ") ne tasveer nahi li — ye model image nahi dekhta, ya iska naam galat hai. Is session me photo aur screen share band hain. Settings → Voice engine me \"Eyes model\" badlo aur wahin Test dabao.");
                return this.b.b("eyesMissed");
            }
            if (!(dr0 instanceof C9520zR0)) {
                throw new C6288nN();
            }
            this.n0++;
            String str3 = atomicBoolean.get() ? "no answer in 15000 ms" : ((C9520zR0) dr0).a;
            InterfaceC0139Bi0 interfaceC0139Bi1 = this.r;
            String strD2 = AbstractC7896tN0.d(c9163y6.c);
            int i2 = this.n0;
            StringBuilder sbM = AbstractC0094Ax.m("AGENTIC eyes: ", strD2, " not described after ", jCurrentTimeMillis2);
            sbM.append(" ms (");
            sbM.append(str3);
            sbM.append(") misses=");
            sbM.append(i2);
            interfaceC0139Bi1.k(sbM.toString());
            int i3 = this.n0;
            if (i3 >= 2) {
                this.r.k(AbstractC0094Ax.i("AGENTIC eyes: ", ((X7) yj1.P).b, " did not answer ", i3, " times running - eyes off for the session"));
                g0("\"Eyes model\" (" + ((X7) yj1.P).b + ") do baar jawab nahi de paaya, isliye is session me photo aur screen share band hain. Agli baatcheet me ye phir koshish karega.");
            }
            return this.b.b("eyesMissed");
        } catch (Throwable th2) {
            c2020Tk2F.g(null);
            xd0.g(null);
            throw th2;
        }
    }

    public final String r0() {
        String strM0 = this.q0;
        if (AbstractC8011tn2.o(strM0)) {
            strM0 = AbstractC5868ln2.m0(this.a.c(), " (");
        }
        if (!(!strM0.equals("none"))) {
            strM0 = null;
        }
        return strM0 == null ? "" : strM0;
    }

    public final int s0() {
        boolean z = k0().f;
        boolean z2 = k0().h;
        boolean z3 = this.w && !k0().i;
        if (z2) {
            return 4;
        }
        if (z) {
            return 3;
        }
        return z3 ? 1 : 2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x018d A[Catch: all -> 0x012a, TryCatch #0 {all -> 0x012a, blocks: (B:49:0x009b, B:62:0x00c2, B:64:0x00c8, B:66:0x00dd, B:67:0x00f3, B:69:0x00f9, B:70:0x010b, B:72:0x0111, B:75:0x012d, B:77:0x0139, B:79:0x013d, B:86:0x0152, B:91:0x0167, B:101:0x018d, B:103:0x0195, B:107:0x019f, B:109:0x01ac, B:97:0x0175, B:98:0x017d, B:114:0x01bf, B:115:0x01d2, B:117:0x01d8, B:119:0x01e3, B:121:0x01e7, B:127:0x01f6, B:131:0x0201, B:132:0x0215, B:134:0x021d, B:137:0x0241, B:142:0x024b), top: B:160:0x009b }] */
    /* JADX WARN: Code duplicated, block: B:103:0x0195 A[Catch: all -> 0x012a, TryCatch #0 {all -> 0x012a, blocks: (B:49:0x009b, B:62:0x00c2, B:64:0x00c8, B:66:0x00dd, B:67:0x00f3, B:69:0x00f9, B:70:0x010b, B:72:0x0111, B:75:0x012d, B:77:0x0139, B:79:0x013d, B:86:0x0152, B:91:0x0167, B:101:0x018d, B:103:0x0195, B:107:0x019f, B:109:0x01ac, B:97:0x0175, B:98:0x017d, B:114:0x01bf, B:115:0x01d2, B:117:0x01d8, B:119:0x01e3, B:121:0x01e7, B:127:0x01f6, B:131:0x0201, B:132:0x0215, B:134:0x021d, B:137:0x0241, B:142:0x024b), top: B:160:0x009b }] */
    /* JADX WARN: Code duplicated, block: B:104:0x019a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x019c  */
    /* JADX WARN: Code duplicated, block: B:147:0x0266  */
    /* JADX WARN: Code duplicated, block: B:170:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0091  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:86:0x0152 A[Catch: all -> 0x012a, TryCatch #0 {all -> 0x012a, blocks: (B:49:0x009b, B:62:0x00c2, B:64:0x00c8, B:66:0x00dd, B:67:0x00f3, B:69:0x00f9, B:70:0x010b, B:72:0x0111, B:75:0x012d, B:77:0x0139, B:79:0x013d, B:86:0x0152, B:91:0x0167, B:101:0x018d, B:103:0x0195, B:107:0x019f, B:109:0x01ac, B:97:0x0175, B:98:0x017d, B:114:0x01bf, B:115:0x01d2, B:117:0x01d8, B:119:0x01e3, B:121:0x01e7, B:127:0x01f6, B:131:0x0201, B:132:0x0215, B:134:0x021d, B:137:0x0241, B:142:0x024b), top: B:160:0x009b }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0164  */
    public final void t0(F6 f6, long j) {
        String strQ;
        C5242jT1 c5242jT1;
        long j2;
        boolean z;
        int length;
        long j3;
        int iMin;
        String str;
        boolean z2;
        ArrayList arrayListC0;
        char c = 1;
        if (f6 != null) {
            Set set = AbstractC7711sg1.a;
            if (AbstractC7711sg1.b(f6.J, f6.p)) {
                c5242jT1 = null;
            } else if (this.D0 == null || !this.b.h) {
                c5242jT1 = null;
            } else {
                if (f6 != null) {
                    C4636hB1 c4636hB1 = this.I;
                    synchronized (c4636hB1) {
                        z2 = f6 == c4636hB1.O;
                    }
                    F6 f7 = z2 ? f6 : null;
                    if (f7 != null) {
                        E6 e6 = f7.a;
                        synchronized (e6) {
                            try {
                                ArrayDeque arrayDeque = e6.b;
                                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(arrayDeque, 10));
                                Iterator it = arrayDeque.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((C6) it.next()).a);
                                }
                                String string = ((StringBuilder) e6.a.d).toString();
                                if (!(!AbstractC8011tn2.o(string))) {
                                    string = null;
                                }
                                arrayListC0 = AbstractC6552oM.c0(AbstractC6820pM.j(string), arrayList);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        strQ = AbstractC6552oM.Q(arrayListC0, " ", null, null, new C1(2, this, f7), 30);
                    } else {
                        strQ = null;
                    }
                } else {
                    strQ = null;
                }
                if (strQ == null) {
                    strQ = "";
                }
                C4636hB1 c4636hB2 = this.I;
                long j4 = this.K;
                synchronized (c4636hB2) {
                    try {
                        if (!((ArrayList) c4636hB2.S).isEmpty()) {
                            if (j4 <= 0 || j - 6000 > j4 || j4 > j) {
                                j4 = j;
                            }
                            long j5 = (j4 - 700) * 1000;
                            int i = c4636hB2.R;
                            long j6 = (i >= 20 ? AbstractC9316yf3.j((c4636hB2.Q / 1000) / ((long) i), 30L, 150L) : 65L) * 1000;
                            int size = ((ArrayList) c4636hB2.S).size();
                            int length2 = 0;
                            int i2 = 0;
                            long j7 = 0;
                            for (C5510kT1 c5510kT1 : (ArrayList) c4636hB2.S) {
                                int i3 = i2 + 1;
                                long j8 = 0;
                                for (long[] jArr : c5510kT1.b) {
                                    long j9 = jArr[0];
                                    j8 += AbstractC9316yf3.j(j5 - j9, 0L, jArr[c] - j9);
                                }
                                j7 += j8;
                                if (size >= ((ArrayList) c4636hB2.S).size()) {
                                    if (c5510kT1.d) {
                                        j2 = j6;
                                        z = c5510kT1.c <= 0;
                                        if (z) {
                                            length = c5510kT1.a.length();
                                            j3 = c5510kT1.c;
                                            if (j3 <= 0 && j8 > 0) {
                                                boolean z3 = c5510kT1.d;
                                                iMin = (!z3 || j8 < j3) ? z3 ? (int) ((((long) length) * j8) / j3) : Math.min((int) (j8 / j2), length - 1) : length;
                                            }
                                            if (iMin < length) {
                                                str = c5510kT1.a;
                                                if (iMin >= str.length()) {
                                                    length2 = str.length();
                                                } else {
                                                    if (iMin < 0) {
                                                        iMin = 0;
                                                    }
                                                    while (iMin > 0 && !Qg3.j(str.charAt(iMin - 1))) {
                                                        iMin--;
                                                    }
                                                    length2 = iMin;
                                                }
                                                size = i2;
                                            }
                                        }
                                        i2 = i3;
                                        j6 = j2;
                                        j5 = j5;
                                        c = 1;
                                    } else {
                                        j2 = j6;
                                    }
                                    if (z) {
                                        length = c5510kT1.a.length();
                                        j3 = c5510kT1.c;
                                        iMin = j3 <= 0 ? 0 : 0;
                                        if (iMin < length) {
                                            str = c5510kT1.a;
                                            if (iMin >= str.length()) {
                                                length2 = str.length();
                                            } else {
                                                if (iMin < 0) {
                                                    iMin = 0;
                                                }
                                                while (iMin > 0) {
                                                    iMin--;
                                                }
                                                length2 = iMin;
                                            }
                                            size = i2;
                                        }
                                    }
                                    i2 = i3;
                                    j6 = j2;
                                    j5 = j5;
                                    c = 1;
                                } else {
                                    j2 = j6;
                                }
                                j5 = j5;
                                i2 = i3;
                                j6 = j2;
                                j5 = j5;
                                c = 1;
                            }
                            StringBuilder sb = new StringBuilder();
                            StringBuilder sb2 = new StringBuilder();
                            int i4 = 0;
                            for (C5510kT1 c5510kT2 : (ArrayList) c4636hB2.S) {
                                int i5 = i4 + 1;
                                if (i4 < size) {
                                    if (!(c5510kT2.d && c5510kT2.c <= 0)) {
                                        C6718oz0.c(sb, c5510kT2.a);
                                    }
                                } else if (i4 == size) {
                                    C6718oz0.c(sb, c5510kT2.a.substring(0, length2));
                                    C6718oz0.c(sb2, c5510kT2.a.substring(length2));
                                } else {
                                    C6718oz0.c(sb2, c5510kT2.a);
                                }
                                i4 = i5;
                            }
                            C6718oz0.c(sb2, strQ);
                            String string2 = AbstractC5868ln2.s0(sb.toString()).toString();
                            String string3 = AbstractC5868ln2.s0(sb2.toString()).toString();
                            if (string2.length() != 0 && string3.length() >= 12) {
                                c5242jT1 = new C5242jT1(string2, string3, size, ((ArrayList) c4636hB2.S).size(), j7 / 1000);
                            }
                        }
                        c5242jT1 = null;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } else if (this.D0 == null) {
            c5242jT1 = null;
        } else {
            c5242jT1 = null;
        }
        this.I.b(j);
        this.J = c5242jT1 != null ? new C5911ly1(c5242jT1, Long.valueOf(j)) : null;
        if (c5242jT1 != null) {
            InterfaceC0139Bi0 interfaceC0139Bi0 = this.r;
            int length3 = c5242jT1.a.length();
            int length4 = c5242jT1.b.length();
            int i6 = c5242jT1.c + 1;
            int i7 = c5242jT1.d;
            long j10 = c5242jT1.e;
            String str2 = f6 == null ? "audio" : "turn";
            StringBuilder sbK = AbstractC1329Mu.k(length3, length4, "AGENTIC cut heard_chars=", " left_chars=", " line=");
            AbstractC0094Ax.x(sbK, i6, "/", i7, " played_ms=");
            sbK.append(j10);
            sbK.append(" via=");
            sbK.append(str2);
            interfaceC0139Bi0.k(sbK.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:40:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0090  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void u0(String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        String str2;
        String str3;
        Object nu1;
        Object jSONObject3;
        JSONObject jSONObject4;
        String strJ;
        String strA;
        boolean zAdd;
        if (jSONObject2.optBoolean("success")) {
            String strR0 = R0(str, jSONObject);
            int iHashCode = strR0.hashCode();
            if (iHashCode != -1329106259) {
                if (iHashCode != 1628312290) {
                    if (iHashCode != 1878204750 || !strR0.equals("create_skill")) {
                        return;
                    }
                } else if (!strR0.equals("set_user_name")) {
                    return;
                } else {
                    str2 = "nameNow";
                }
                str3 = (String) this.b.c.get(str2);
                if (str3 != null || str3.length() <= 0) {
                    str3 = null;
                }
                if (str3 == null) {
                    return;
                }
                if (AbstractC2894ag3.b(str, "run_tool")) {
                    try {
                        nu1 = new JSONObject(jSONObject.optString("args_json"));
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    jSONObject3 = new JSONObject();
                    if (nu1 instanceof NU1) {
                        nu1 = jSONObject3;
                    }
                    jSONObject4 = (JSONObject) nu1;
                    if (AbstractC2894ag3.b(jSONObject.optString("text_arg"), "name")) {
                        jSONObject4.put("name", jSONObject.optString("text"));
                    }
                    jSONObject = jSONObject4;
                }
                strJ = AbstractC0094Ax.j("name", jSONObject);
                if (strJ.length() == 0) {
                    return;
                }
                strA = this.b.a(str2, new C5911ly1("name", strJ));
                synchronized (this.V) {
                    zAdd = this.V.add(strA);
                }
                if (zAdd) {
                    this.u0 = null;
                    this.r.k(AbstractC0094Ax.i("AGENTIC prompt tail +", strR0, " chars=", strJ.length(), " (the persona is not built again)"));
                }
                return;
            }
            if (!strR0.equals("install_skill")) {
                return;
            }
            str2 = "skillNow";
            str3 = (String) this.b.c.get(str2);
            if (str3 != null) {
                str3 = null;
            } else {
                str3 = null;
            }
            if (str3 == null) {
                return;
            }
            if (AbstractC2894ag3.b(str, "run_tool")) {
                nu1 = new JSONObject(jSONObject.optString("args_json"));
                jSONObject3 = new JSONObject();
                if (nu1 instanceof NU1) {
                    nu1 = jSONObject3;
                }
                jSONObject4 = (JSONObject) nu1;
                if (AbstractC2894ag3.b(jSONObject.optString("text_arg"), "name")) {
                    jSONObject4.put("name", jSONObject.optString("text"));
                }
                jSONObject = jSONObject4;
            }
            strJ = AbstractC0094Ax.j("name", jSONObject);
            if (strJ.length() == 0) {
                return;
            }
            strA = this.b.a(str2, new C5911ly1("name", strJ));
            synchronized (this.V) {
                zAdd = this.V.add(strA);
                if (zAdd) {
                    return;
                }
                this.u0 = null;
                this.r.k(AbstractC0094Ax.i("AGENTIC prompt tail +", strR0, " chars=", strJ.length(), " (the persona is not built again)"));
            }
        }
    }

    public final void v0(C9163y6 c9163y6) {
        ArrayList arrayList = this.o0;
        if (c9163y6.c == 2) {
            AbstractC8159uM.w(arrayList, G1.c0, true);
        }
        arrayList.add(c9163y6);
        while (arrayList.size() > 3) {
            arrayList.remove(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0081  */
    public final boolean w0(long j, String str, boolean z) {
        long j2;
        String string;
        String string2;
        int size;
        int i;
        Iterator it;
        long j3;
        long j4;
        int length;
        int length2;
        C5242jT1 c5242jT1;
        if (this.t0 || this.D0 != null || AbstractC8011tn2.o(str)) {
            return false;
        }
        C4636hB1 c4636hB1 = this.I;
        synchronized (c4636hB1) {
            try {
                StringBuilder sb = new StringBuilder();
                Iterator it2 = ((ArrayList) c4636hB1.S).iterator();
                while (true) {
                    j2 = 0;
                    if (!it2.hasNext()) {
                        break;
                    }
                    C5510kT1 c5510kT1 = (C5510kT1) it2.next();
                    if (c5510kT1.c > 0) {
                        C6718oz0.c(sb, c5510kT1.a);
                    }
                }
                string = sb.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (string.length() == 0) {
            synchronized (this.C) {
                C5911ly1 c5911ly1 = this.J;
                if (c5911ly1 == null) {
                    string = null;
                } else {
                    if (((Number) this.x.a()).longValue() - ((Number) c5911ly1.P).longValue() > 4000) {
                        c5911ly1 = null;
                    }
                    if (c5911ly1 == null || (c5242jT1 = (C5242jT1) c5911ly1.O) == null) {
                        string = null;
                    } else {
                        string = c5242jT1.a;
                    }
                }
            }
            if (string == null) {
                string = "";
            }
        }
        if (string.length() == 0) {
            return false;
        }
        if (z) {
            C4636hB1 c4636hB2 = this.I;
            synchronized (c4636hB2) {
                try {
                    Iterator it3 = ((ArrayList) c4636hB2.S).iterator();
                    long j5 = 0;
                    while (it3.hasNext()) {
                        j5 += ((C5510kT1) it3.next()).c;
                    }
                    if (j5 <= 0) {
                        string2 = "";
                    } else {
                        long j6 = AbstractC9316yf3.j(j5 - (AbstractC9316yf3.c(j, 0L) * 1000), 0L, j5);
                        long j7 = j6 - 4000000;
                        long j8 = 1500000 + j6;
                        int i2 = c4636hB2.R;
                        long j9 = (i2 >= 20 ? AbstractC9316yf3.j((c4636hB2.Q / 1000) / ((long) i2), 30L, 150L) : 65L) * 1000;
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it4 = ((ArrayList) c4636hB2.S).iterator();
                        long j10 = 0;
                        while (it4.hasNext()) {
                            C5510kT1 c5510kT2 = (C5510kT1) it4.next();
                            long j11 = c5510kT2.c;
                            if (j11 > j2) {
                                int length3 = c5510kT2.a.length();
                                long j12 = j7 - j10;
                                long j13 = j8 - j10;
                                j10 += j11;
                                if (j13 <= 0 || j12 >= j11) {
                                    it = it4;
                                    j3 = j7;
                                    j4 = j8;
                                } else {
                                    String str2 = c5510kT2.a;
                                    it = it4;
                                    j3 = j7;
                                    j4 = j8;
                                    long j14 = 100;
                                    int iA = C4636hB1.a(c5510kT2, j12, length3, (((long) 125) * j9) / j14);
                                    if (iA >= str2.length()) {
                                        length = str2.length();
                                    } else {
                                        if (iA < 0) {
                                            iA = 0;
                                        }
                                        while (iA > 0 && !Qg3.j(str2.charAt(iA - 1))) {
                                            iA--;
                                        }
                                        length = iA;
                                    }
                                    String str3 = c5510kT2.a;
                                    int iA2 = C4636hB1.a(c5510kT2, j13, length3, (((long) 75) * j9) / j14);
                                    if (iA2 >= str3.length()) {
                                        length2 = str3.length();
                                    } else {
                                        if (iA2 < 0) {
                                            iA2 = 0;
                                        }
                                        if (iA2 != 0 && !Qg3.j(str3.charAt(iA2 - 1))) {
                                            while (iA2 < str3.length() && !Qg3.j(str3.charAt(iA2))) {
                                                iA2++;
                                            }
                                        }
                                        length2 = iA2;
                                    }
                                    if (length2 > length) {
                                        C6718oz0.c(sb2, c5510kT2.a.substring(length, length2));
                                    }
                                }
                                it4 = it;
                                j2 = 0;
                                j7 = j3;
                                j8 = j4;
                            }
                        }
                        string2 = sb2.toString();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            string2 = null;
        }
        boolean zD = AbstractC5272ja3.d(str, string, string2);
        if (zD) {
            this.r.k("AGENTIC own voice chars=" + str.length() + " weak=" + z + " left_ms=" + j + " hers_chars=" + string.length());
        } else if (string2 != null && 1 <= (size = AbstractC6673oo.g(str).size()) && size < 3) {
            ArrayList<String> arrayListG = AbstractC6673oo.g(str);
            ArrayList arrayListG2 = AbstractC6673oo.g(string2);
            if (arrayListG.isEmpty()) {
                i = 0;
            } else {
                i = 0;
                for (String str4 : arrayListG) {
                    if (!arrayListG2.isEmpty()) {
                        Iterator it5 = arrayListG2.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                String str5 = (String) it5.next();
                                if (AbstractC2894ag3.b(str4, str5) ? true : (str4.length() < 4 || str5.length() < 4) ? false : AbstractC5272ja3.b(str4, str5)) {
                                    i++;
                                    if (i >= 0) {
                                        break;
                                    }
                                    AbstractC6820pM.p();
                                    throw null;
                                }
                            }
                        }
                    }
                }
            }
            int size2 = arrayListG2.size();
            InterfaceC0139Bi0 interfaceC0139Bi0 = this.r;
            StringBuilder sbK = AbstractC1329Mu.k(size, i, "AGENTIC own check miss words=", " found=", " near_words=");
            sbK.append(size2);
            sbK.append(" left_ms=");
            sbK.append(j);
            interfaceC0139Bi0.k(sbK.toString());
        }
        return zD;
    }

    public final String x0(F6 f6) {
        Object nu1;
        StringBuffer stringBuffer = f6.t;
        try {
            nu1 = m0(f6.c, S0(f6, stringBuffer.toString()));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (OU1.a(nu1) != null) {
            nu1 = stringBuffer.toString();
        }
        return (String) nu1;
    }

    public final void y0(F6 f6, String str) {
        StringBuilder sb = this.c0;
        sb.append(AbstractC5868ln2.s0(str).toString());
        sb.append('\n');
        if (f6.J == 2) {
            this.r.k("AGENTIC user spoke while tools were running — kept for the model");
            this.d0.s(UG2.a);
            return;
        }
        this.r.k(AbstractC0094Ax.h("AGENTIC user spoke mid-job (model thinking, round=", f6.p, ") - queued; ", f6.r != null ? "the request in flight is stopped and" : "the next request is", " sent with his words"));
        f6.s = true;
        f6.a.d();
        k0().a();
        SD0 sd0 = f6.r;
        if (sd0 != null) {
            sd0.g(null);
        }
    }

    public final List z0() {
        List listQ0;
        List list = this.g;
        synchronized (this.S) {
            listQ0 = AbstractC6552oM.q0(this.S);
        }
        ArrayList arrayListC0 = AbstractC6552oM.c0(listQ0, list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListC0) {
            if (!this.f.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.C(arrayList);
    }
}
