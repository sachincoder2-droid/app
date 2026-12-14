package defpackage;

import com.getmaya.android.agentic.ondevice.PocketTtsNative;

/* JADX INFO: renamed from: rJ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7345rJ1 implements N60 {
    public static RA0 f;
    public static C5911ly1 g;
    public static Object h;
    public static C2020Tk2 i;
    public static long j;
    public static final C7345rJ1 a = new C7345rJ1();
    public static final C3639dU b = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
    public static final C3208br2 c = new C3208br2(C0828Hy1.d0);
    public static final C0772Hk1 d = AbstractC9162y53.a();
    public static final Object e = new Object();
    public static volatile long k = -1;

    public static AbstractC4621h80 b() {
        return (AbstractC4621h80) c.getValue();
    }

    public static void c(long j2) {
        synchronized (e) {
            j = Math.max(j, System.currentTimeMillis() + j2);
            C2020Tk2 c2020Tk2 = i;
            if (c2020Tk2 != null) {
                c2020Tk2.g(null);
            }
            i = AbstractC5030if3.f(b, null, 0, new C3597dJ1(2, null), 3);
        }
    }

    public static VX d(S60 s60) {
        RA0 ra0 = f;
        if (ra0 != null) {
            if (!AbstractC2894ag3.b((String) ra0.Q, s60.d())) {
                ra0 = null;
            }
            if (ra0 != null) {
                C2794aJ1 c2794aJ1 = C2794aJ1.a;
                C4682hN c4682hN = new C4682hN(null);
                c4682hN.j0(c2794aJ1);
                return c4682hN;
            }
        }
        C5911ly1 c5911ly1 = g;
        if (c5911ly1 != null) {
            if (!AbstractC2894ag3.b(c5911ly1.O, s60.d()) || ((C5181jE0) ((VX) c5911ly1.P)).h0()) {
                c5911ly1 = null;
            }
            if (c5911ly1 != null) {
                return (VX) c5911ly1.P;
            }
        }
        WX wxC = AbstractC5030if3.c(b, null, new C4132fJ1(s60, null), 3);
        g = new C5911ly1(s60.d(), wxC);
        return wxC;
    }

    public static long f(boolean z) {
        Object nu1;
        try {
            nu1 = Long.valueOf(PocketTtsNative.nativeRssKb(z) / 1024);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = -1L;
        }
        return ((Number) nu1).longValue();
    }

    public static void g(String str) {
        try {
            AbstractC3806e6.c(str);
        } catch (Throwable unused) {
        }
    }

    public static void h(String str) {
        boolean z;
        synchronized (e) {
            z = f == null;
        }
        if (z) {
            return;
        }
        if (d.e(null)) {
            AbstractC5030if3.f(b, null, 0, new C4668hJ1(str, null), 3);
            return;
        }
        g("TTS-LOCAL trim " + str + ": kept, a line is being made");
    }

    public static void i(String str) {
        RA0 ra0;
        Object nu1;
        Object nu2;
        synchronized (e) {
            ra0 = f;
            f = null;
            j = 0L;
        }
        if (ra0 == null) {
            return;
        }
        long jF = f(false);
        try {
            C0464El1 c0464El1 = (C0464El1) ra0.P;
            c0464El1.d = true;
            PocketTtsNative.nativeClose(c0464El1.a);
        } catch (Throwable unused) {
        }
        long jF2 = f(false);
        try {
            nu1 = Integer.valueOf(PocketTtsNative.nativePurge());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = -1;
        }
        int iIntValue = ((Number) nu1).intValue();
        String str2 = ((C0464El1) ra0.P).b;
        long jF3 = f(false);
        try {
            nu2 = Integer.valueOf(PocketTtsNative.nativeLiveEngines());
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        if (nu2 instanceof NU1) {
            nu2 = -1;
        }
        StringBuilder sbN = AbstractC0094Ax.n("TTS-LOCAL unloaded pack=", str2, " why=", str, " rss_mb=");
        sbN.append(jF3);
        PU1.h(sbN, " before_mb=", jF, " after_free_mb=");
        sbN.append(jF2);
        sbN.append(" purge=");
        sbN.append(iIntValue);
        sbN.append(" engines=");
        sbN.append(nu2);
        g(sbN.toString());
        AbstractC5030if3.f(b, null, 0, new C4936iJ1(jF, null), 3);
    }

    public final void a(Object obj) {
        RA0 ra0;
        C0464El1 c0464El1;
        synchronized (e) {
            if (h == obj && (ra0 = f) != null && (c0464El1 = (C0464El1) ra0.P) != null) {
                c0464El1.e = true;
                if (!c0464El1.d) {
                    PocketTtsNative.nativeCut(c0464El1.a);
                }
            }
        }
    }

    public final void e(S60 s60, long j2) {
        char c2;
        synchronized (e) {
            try {
                RA0 ra0 = f;
                if (AbstractC2894ag3.b(ra0 != null ? (String) ra0.Q : null, s60.d())) {
                    c2 = 1;
                } else {
                    C5911ly1 c5911ly1 = g;
                    c2 = 0;
                    boolean z = (c5911ly1 == null || !AbstractC2894ag3.b(c5911ly1.O, s60.d()) || ((C5181jE0) ((VX) c5911ly1.P)).h0()) ? false : true;
                    d(s60);
                    if (!z) {
                        c2 = 2;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c2 == 2) {
            g("TTS-LOCAL prepare pack=" + s60.b() + ": loading ahead of the reply");
        }
        if (c2 == 1) {
            c(j2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0123 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x00a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:42:0x0111 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x0112  */
    /* JADX WARN: Code duplicated, block: B:48:0x0127 A[Catch: all -> 0x014e, TryCatch #4 {, blocks: (B:46:0x0123, B:48:0x0127, B:53:0x013d, B:55:0x0143, B:57:0x0149), top: B:114:0x0123, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0137  */
    /* JADX WARN: Code duplicated, block: B:51:0x013a  */
    /* JADX WARN: Code duplicated, block: B:53:0x013d A[Catch: all -> 0x014e, TryCatch #4 {, blocks: (B:46:0x0123, B:48:0x0127, B:53:0x013d, B:55:0x0143, B:57:0x0149), top: B:114:0x0123, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0155  */
    /* JADX WARN: Code duplicated, block: B:65:0x015d A[Catch: all -> 0x0049, TRY_ENTER, TryCatch #3 {all -> 0x0049, blocks: (B:14:0x0042, B:68:0x0190, B:65:0x015d), top: B:112:0x0042, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x018f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x0198  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:48:0x0127, B:61:0x0151], limit reached: 113 */
    /* JADX WARN: Path cross not found for [B:53:0x013d, B:61:0x0151], limit reached: 113 */
    /* JADX WARN: Path cross not found for [B:61:0x0151, B:48:0x0127], limit reached: 113 */
    /* JADX WARN: Type inference failed for: r0v22, types: [Ek1, Hk1] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15, types: [Ek1] */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [Ek1] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8, types: [Ek1, fU] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0155 -> B:76:0x01aa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x018d -> B:68:0x0190). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object j(defpackage.S60 r24, java.lang.Object r25, long r26, long r28, defpackage.InterfaceC0139Bi0 r30, defpackage.InterfaceC4174fU r31) {
        /*
            Method dump skipped, instruction units count: 485
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C7345rJ1.j(S60, java.lang.Object, long, long, Bi0, fU):java.lang.Object");
    }
}
