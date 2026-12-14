package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.getmaya.android.MainActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: Vw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2276Vw2 {
    public static final C2276Vw2 a = new C2276Vw2();
    public static final C3639dU b = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
    public static final ArrayList c = new ArrayList();
    public static final AtomicInteger d = new AtomicInteger(0);
    public static final LinkedHashMap e = new LinkedHashMap();
    public static volatile Context f;
    public static final C2544Yl2 g;
    public static final C2544Yl2 h;
    public static final C2544Yl2 i;
    public static final C2544Yl2 j;
    public static final C2544Yl2 k;
    public static final C2544Yl2 l;
    public static final C3398ca2 m;
    public static final C3398ca2 n;
    public static volatile boolean o;
    public static volatile boolean p;
    public static final AtomicBoolean q;
    public static final C2053Tt r;
    public static volatile long s;
    public static volatile boolean t;
    public static volatile long u;
    public static final HashSet v;
    public static volatile long w;
    public static final ArrayList x;
    public static final AtomicInteger y;

    static {
        C2544Yl2 c2544Yl2A = U63.a(0L);
        g = c2544Yl2A;
        h = c2544Yl2A;
        C2544Yl2 c2544Yl2A2 = U63.a(0);
        i = c2544Yl2A2;
        j = c2544Yl2A2;
        C2544Yl2 c2544Yl2A3 = U63.a(Boolean.FALSE);
        k = c2544Yl2A3;
        l = c2544Yl2A3;
        C3398ca2 c3398ca2B = A63.b(0, 8, 0, 5);
        m = c3398ca2B;
        n = c3398ca2B;
        q = new AtomicBoolean(false);
        r = Og3.a(-1, 0, 6);
        v = new HashSet();
        x = new ArrayList();
        y = new AtomicInteger(0);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0079  */
    /* JADX WARN: Code duplicated, block: B:35:0x0081  */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0091 -> B:13:0x0033). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(defpackage.C0717Gw2 r10, defpackage.InterfaceC4174fU r11) {
        /*
            boolean r0 = r11 instanceof defpackage.C1340Mw2
            if (r0 == 0) goto L13
            r0 = r11
            Mw2 r0 = (defpackage.C1340Mw2) r0
            int r1 = r0.W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.W = r1
            goto L18
        L13:
            Mw2 r0 = new Mw2
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.V
            XU r1 = defpackage.XU.O
            int r2 = r0.W
            UG2 r3 = defpackage.UG2.a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L49
            if (r2 == r5) goto L3d
            if (r2 != r4) goto L35
            int r10 = r0.U
            int r2 = r0.T
            android.content.Context r6 = r0.S
            Gw2 r7 = r0.R
            defpackage.Gg3.i(r11)
        L33:
            r11 = r6
            goto L94
        L35:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3d:
            int r10 = r0.U
            int r2 = r0.T
            android.content.Context r6 = r0.S
            Gw2 r7 = r0.R
            defpackage.Gg3.i(r11)
            goto L7c
        L49:
            defpackage.Gg3.i(r11)
            android.content.Context r11 = defpackage.C2276Vw2.f
            if (r11 != 0) goto L52
        L50:
            r1 = r3
            goto L98
        L52:
            boolean r2 = defpackage.AbstractC8319ux2.a()
            if (r2 != 0) goto L59
            goto L50
        L59:
            r2 = 6
            r6 = 0
        L5b:
            if (r6 >= r2) goto L50
            boolean r7 = r10.q
            if (r7 == 0) goto L62
            goto L50
        L62:
            oI r7 = defpackage.C6536oI.l0
            java.util.List r8 = java.util.Collections.singletonList(r10)
            r0.R = r10
            r0.S = r11
            r0.T = r2
            r0.U = r6
            r0.W = r5
            java.lang.Object r7 = r7.V(r11, r8, r0)
            if (r7 != r1) goto L79
            goto L98
        L79:
            r7 = r10
            r10 = r6
            r6 = r11
        L7c:
            boolean r11 = r7.q
            if (r11 == 0) goto L81
            goto L50
        L81:
            r0.R = r7
            r0.S = r6
            r0.T = r2
            r0.U = r10
            r0.W = r4
            r8 = 300(0x12c, double:1.48E-321)
            java.lang.Object r11 = defpackage.R03.b(r8, r0)
            if (r11 != r1) goto L33
            goto L98
        L94:
            int r6 = r10 + 1
            r10 = r7
            goto L5b
        L98:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C2276Vw2.a(Gw2, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object b(C0717Gw2 c0717Gw2, InterfaceC4174fU interfaceC4174fU) {
        C1548Ow2 c1548Ow2;
        C0717Gw2 c0717Gw3;
        C7787sy2 c7787sy2;
        C1652Pw2 c1652Pw2;
        C2276Vw2 c2276Vw2 = a;
        if (interfaceC4174fU instanceof C1548Ow2) {
            c1548Ow2 = (C1548Ow2) interfaceC4174fU;
            int i2 = c1548Ow2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1548Ow2.V = i2 - Integer.MIN_VALUE;
            } else {
                c1548Ow2 = new C1548Ow2(interfaceC4174fU);
            }
        } else {
            c1548Ow2 = new C1548Ow2(interfaceC4174fU);
        }
        Object obj = c1548Ow2.U;
        XU xu = XU.O;
        int i3 = c1548Ow2.V;
        if (i3 == 0) {
            Gg3.i(obj);
            c0717Gw3 = c0717Gw2;
            c7787sy2 = c0717Gw2.g;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7787sy2 = c1548Ow2.T;
            C0717Gw2 c0717Gw4 = c1548Ow2.S;
            C2276Vw2 c2276Vw3 = c1548Ow2.R;
            Gg3.i(obj);
            c0717Gw3 = c0717Gw4;
            c2276Vw2 = c2276Vw3;
        }
        do {
            boolean zH0 = c7787sy2.e.h0();
            UG2 ug2 = UG2.a;
            if (!zH0) {
                C1556Oy2 c1556Oy2 = C1556Oy2.a;
                if (!C1556Oy2.g(c7787sy2)) {
                    if (!c7787sy2.e.h0()) {
                        c2276Vw2.getClass();
                        f(c0717Gw3, true);
                    }
                    return ug2;
                }
                c1652Pw2 = new C1652Pw2(c7787sy2, null);
                c1548Ow2.R = c2276Vw2;
                c1548Ow2.S = c0717Gw3;
                c1548Ow2.T = c7787sy2;
                c1548Ow2.V = 1;
            }
            c2276Vw2.getClass();
            f(c0717Gw3, false);
            return ug2;
        } while (AbstractC6885pb3.q(15000L, c1652Pw2, c1548Ow2) != xu);
        return xu;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0202  */
    /* JADX WARN: Code duplicated, block: B:178:0x03d8 A[LOOP:1: B:121:0x01f2->B:178:0x03d8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:231:0x020b A[EDGE_INSN: B:231:0x020b->B:126:0x020b BREAK  A[LOOP:1: B:121:0x01f2->B:178:0x03d8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v73 */
    /* JADX WARN: Type inference failed for: r10v6, types: [oI] */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r3v11, types: [android.content.Intent] */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v16, types: [Q50] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v19, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20, types: [Q50] */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:203:0x045b -> B:204:0x045d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:178:0x03d8
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(defpackage.InterfaceC4174fU r28) {
        /*
            Method dump skipped, instruction units count: 1137
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C2276Vw2.c(fU):java.lang.Object");
    }

    public static void d(Context context, C7787sy2 c7787sy2, HO0 ho0, int i2, boolean z, C1003Jq0 c1003Jq0, int i3) {
        String str;
        String str2;
        String str3;
        Object next;
        C1003Jq0 c1003Jq1 = (i3 & 64) != 0 ? null : c1003Jq0;
        f = context.getApplicationContext();
        if (z) {
            str = c7787sy2.b;
            str2 = "/data/data/com.termux/files/home/.maya/live/";
            str3 = ".log";
        } else {
            str = c7787sy2.b;
            str2 = "/data/data/com.termux/files/home/.maya/jobs/";
            str3 = ".log";
        }
        C0717Gw2 c0717Gw2 = new C0717Gw2(d.incrementAndGet(), c7787sy2.b, ho0.a, ho0.b, ho0.c, i2, AbstractC6079mb1.e(str2, str, str3), z, c7787sy2, true, System.currentTimeMillis());
        c0717Gw2.y = c1003Jq1;
        ArrayList arrayList = c;
        synchronized (arrayList) {
            arrayList.add(c0717Gw2);
            while (true) {
                ArrayList arrayList2 = c;
                if (arrayList2.size() <= 8) {
                    break;
                }
                Iterator it = arrayList2.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(!((C0717Gw2) next).a()));
                C0717Gw2 c0717Gw3 = (C0717Gw2) next;
                if (c0717Gw3 == null) {
                    c0717Gw3 = (C0717Gw2) AbstractC6552oM.I(arrayList2);
                }
                arrayList2.remove(c0717Gw3);
            }
        }
        File file = AbstractC3806e6.a;
        String str4 = ho0.a.O;
        String strB = AbstractC9355yo2.b(i2);
        String str5 = z ? "y" : "n";
        int i4 = c0717Gw2.a;
        StringBuilder sbN = AbstractC0094Ax.n("TERMINAL run start place=", str4, " kind=", strB, " framed=");
        sbN.append(str5);
        sbN.append(" seq=");
        sbN.append(i4);
        AbstractC3806e6.c(sbN.toString());
        C3639dU c3639dU = b;
        AbstractC5030if3.f(c3639dU, null, 0, new C1133Kw2(c0717Gw2, null), 3);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (s == 0 || jElapsedRealtime - s >= 21600000) {
            s = jElapsedRealtime;
            AbstractC5030if3.f(c3639dU, null, 0, new C1236Lw2(context.getApplicationContext(), null), 3);
        }
        e();
        m.n(Integer.valueOf(c0717Gw2.a));
        i();
    }

    public static void e() {
        Object value;
        Integer numValueOf;
        C2544Yl2 c2544Yl2 = g;
        do {
            value = c2544Yl2.getValue();
        } while (!c2544Yl2.h(value, Long.valueOf(((Number) value).longValue() + 1)));
        C2544Yl2 c2544Yl3 = i;
        ArrayList arrayList = c;
        synchronized (arrayList) {
            try {
                int i2 = 0;
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (((C0717Gw2) it.next()).b() && (i2 = i2 + 1) < 0) {
                            AbstractC6820pM.p();
                            throw null;
                        }
                    }
                }
                numValueOf = Integer.valueOf(i2);
            } catch (Throwable th) {
                throw th;
            }
        }
        c2544Yl3.getClass();
        c2544Yl3.j(null, numValueOf);
    }

    public static void f(C0717Gw2 c0717Gw2, boolean z) {
        Integer numC;
        C4959iP0 c4959iP0;
        int i2;
        Long l2;
        C7787sy2 c7787sy2 = c0717Gw2.g;
        synchronized (c0717Gw2) {
            try {
                if (c0717Gw2.a()) {
                    if (z) {
                        numC = null;
                    } else {
                        C1556Oy2 c1556Oy2 = C1556Oy2.a;
                        numC = C1556Oy2.c(c7787sy2);
                    }
                    GO0 go0 = c0717Gw2.l.d;
                    if (numC == null) {
                        numC = go0 != null ? go0.b : null;
                    }
                    c0717Gw2.m = numC;
                    Long lValueOf = c7787sy2.f > 0 ? Long.valueOf(c7787sy2.f - c7787sy2.d) : null;
                    if (go0 != null && (l2 = go0.c) != null) {
                        lValueOf = Long.valueOf(l2.longValue() / ((long) 1000));
                    }
                    c0717Gw2.n = lValueOf;
                    c0717Gw2.p = c7787sy2.f > 0 ? c7787sy2.f : SystemClock.elapsedRealtime();
                    LinkedHashMap linkedHashMap = e;
                    synchronized (linkedHashMap) {
                        c4959iP0 = (C4959iP0) linkedHashMap.get(c0717Gw2.b);
                    }
                    if (c0717Gw2.m == null) {
                        i2 = 5;
                    } else {
                        long j2 = c0717Gw2.p;
                        Object c5761lP0 = C5493kP0.a;
                        if (c4959iP0 != null && c4959iP0.a <= j2) {
                            c5761lP0 = new C5761lP0(c4959iP0.b);
                        }
                        i2 = c5761lP0 instanceof C5761lP0 ? 4 : 3;
                    }
                    c0717Gw2.C = i2;
                    if (c0717Gw2.o == EnumC0925Iw2.R || c0717Gw2.o == EnumC0925Iw2.P) {
                        c0717Gw2.o = EnumC0925Iw2.O;
                    }
                    File file = AbstractC3806e6.a;
                    String str = c0717Gw2.c.O;
                    String strB = AbstractC9355yo2.b(c0717Gw2.B);
                    String lowerCase = AbstractC9355yo2.o(c0717Gw2.C).toLowerCase(Locale.ROOT);
                    Object obj = c0717Gw2.m;
                    if (obj == null) {
                        obj = "-";
                    }
                    Object obj2 = c0717Gw2.n;
                    if (obj2 == null) {
                        obj2 = "-";
                    }
                    int i3 = c0717Gw2.u;
                    long j3 = c0717Gw2.v;
                    int i4 = c0717Gw2.a;
                    StringBuilder sbN = AbstractC0094Ax.n("TERMINAL run end place=", str, " kind=", strB, " status=");
                    sbN.append(lowerCase);
                    sbN.append(" rc=");
                    sbN.append(obj);
                    sbN.append(" ms=");
                    sbN.append(obj2);
                    sbN.append(" reads=");
                    sbN.append(i3);
                    sbN.append(" bytes=");
                    sbN.append(j3);
                    sbN.append(" seq=");
                    sbN.append(i4);
                    AbstractC3806e6.c(sbN.toString());
                    e();
                    i();
                    AbstractC5030if3.f(b, null, 0, new C1444Nw2(c0717Gw2, null), 3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static C0717Gw2 g(String str) {
        Object objPrevious;
        C0717Gw2 c0717Gw2;
        ArrayList arrayList = c;
        synchronized (arrayList) {
            try {
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                } while (!AbstractC2894ag3.b(((C0717Gw2) objPrevious).b, str));
                c0717Gw2 = (C0717Gw2) objPrevious;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0717Gw2;
    }

    public static void h(String str, boolean z, boolean z2) {
        C0717Gw2 c0717Gw2G = g(str);
        if (c0717Gw2G != null && z && c0717Gw2G.C == 1 && !z2) {
            c0717Gw2G.h = false;
            c0717Gw2G.C = 2;
            e();
        }
    }

    public static void i() {
        if (q.compareAndSet(false, true)) {
            AbstractC5030if3.f(b, null, 0, new C1860Rw2(2, null), 3);
        } else {
            r.s(UG2.a);
        }
    }

    public static void j(String str) {
        C0717Gw2 c0717Gw2G = g(str);
        if (c0717Gw2G != null && c0717Gw2G.a()) {
            C7787sy2 c7787sy2 = c0717Gw2G.g;
            if (c7787sy2.e.h0()) {
                return;
            }
            C1556Oy2 c1556Oy2 = C1556Oy2.a;
            if (C1556Oy2.g(c7787sy2)) {
                return;
            }
            f(c0717Gw2G, true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    public static Integer k(String str, double d2) {
        List<C0717Gw2> listQ0;
        if (!AbstractC8319ux2.a()) {
            return null;
        }
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0) {
            return null;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList = c;
        synchronized (arrayList) {
            listQ0 = AbstractC6552oM.q0(arrayList);
        }
        if (listQ0.isEmpty()) {
            if (!listQ0.isEmpty()) {
                for (C0717Gw2 c0717Gw2 : listQ0) {
                    if (!c0717Gw2.a() || c0717Gw2.p <= 0 || jElapsedRealtime - c0717Gw2.p >= 15000) {
                    }
                }
            }
            return null;
        }
        Iterator it = listQ0.iterator();
        while (true) {
            if (!it.hasNext()) {
                if (!listQ0.isEmpty()) {
                    while (r3.hasNext()) {
                        if (!c0717Gw2.a()) {
                        }
                    }
                }
                return null;
            }
            if (((C0717Gw2) it.next()).b()) {
            }
        }
        String strReplace = AbstractC6552oM.Q(AbstractC5868ln2.d0(string, new char[]{'\n'}, 0, 6), "\n", null, null, new C8006tm1(new C5597kn(), 23), 30).replace('\n', ' ');
        int iIncrementAndGet = y.incrementAndGet();
        ArrayList arrayList2 = x;
        synchronized (arrayList2) {
            arrayList2.add(new C0821Hw2(iIncrementAndGet, q(strReplace, d2), jElapsedRealtime, strReplace));
            while (true) {
                ArrayList arrayList3 = x;
                if (arrayList3.size() > 40) {
                    arrayList3.remove(0);
                }
            }
        }
        e();
        return Integer.valueOf(iIncrementAndGet);
    }

    public static void l(int i2, double d2) {
        boolean z;
        ArrayList arrayList = x;
        synchronized (arrayList) {
            try {
                Iterator it = arrayList.iterator();
                z = false;
                int i3 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i3 = -1;
                        break;
                    } else if (((C0821Hw2) it.next()).a == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i3 >= 0) {
                    ArrayList arrayList2 = x;
                    C0821Hw2 c0821Hw2 = (C0821Hw2) arrayList2.get(i3);
                    int iQ = q(c0821Hw2.b, d2);
                    if (iQ != c0821Hw2.d) {
                        arrayList2.set(i3, new C0821Hw2(c0821Hw2.a, iQ, c0821Hw2.c, c0821Hw2.b));
                        z = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            e();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0014  */
    /* JADX WARN: Code duplicated, block: B:12:0x0018  */
    /* JADX WARN: Code duplicated, block: B:13:0x001a  */
    public static boolean m() {
        List<C0717Gw2> listQ0;
        boolean z;
        ArrayList arrayList = c;
        synchronized (arrayList) {
            listQ0 = AbstractC6552oM.q0(arrayList);
        }
        if (o) {
            C7324rE0 c7324rE0 = MainActivity.n0;
            if (MainActivity.o0) {
                z = true;
            } else if (p) {
                z = true;
            } else {
                z = false;
            }
        } else if (p) {
            z = true;
        } else {
            z = false;
        }
        if (!listQ0.isEmpty()) {
            Iterator it = listQ0.iterator();
            while (it.hasNext()) {
                if (((C0717Gw2) it.next()).C == 1) {
                    return true;
                }
            }
        }
        if (z && !listQ0.isEmpty()) {
            for (C0717Gw2 c0717Gw2 : listQ0) {
                if (c0717Gw2.a() || !c0717Gw2.q) {
                    return true;
                }
            }
        }
        return AbstractC3558d93.a;
    }

    public static void n(Context context) {
        boolean z;
        f = context.getApplicationContext();
        ArrayList arrayList = c;
        synchronized (arrayList) {
            z = false;
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((C0717Gw2) it.next()).b()) {
                        z = true;
                        break;
                    }
                }
            }
        }
        if (z || AbstractC3558d93.a) {
            i();
        }
    }

    public static void o(Context context, boolean z) {
        f = context.getApplicationContext();
        if (o && !z) {
            w = SystemClock.elapsedRealtime();
        }
        o = z;
        if (z) {
            i();
        } else {
            r.s(UG2.a);
        }
    }

    public static boolean p(String str) {
        String str2;
        boolean zAdd;
        if (!((Boolean) AbstractC8319ux2.c.getValue()).booleanValue()) {
            str2 = "user";
        } else if (!((Boolean) AbstractC8319ux2.d.getValue()).booleanValue()) {
            str2 = "server";
        } else {
            if (str.length() <= 102400) {
                return true;
            }
            str2 = "too_big";
        }
        HashSet hashSet = v;
        synchronized (hashSet) {
            zAdd = hashSet.add(str2);
        }
        if (!zAdd) {
            return false;
        }
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("TERMINAL capture off why=".concat(str2));
        return false;
    }

    public static int q(String str, double d2) {
        if (d2 >= 1.0d) {
            return str.length();
        }
        int length = (int) (((double) str.length()) * AbstractC9316yf3.g(d2, 0.0d, 1.0d));
        if (length <= 0) {
            return 0;
        }
        if (length >= str.length()) {
            return str.length();
        }
        if (!Qg3.j(str.charAt(length))) {
            int i2 = length - 1;
            while (i2 >= 0 && !Qg3.j(str.charAt(i2))) {
                i2--;
            }
            if (i2 >= 0) {
                length = i2;
            } else {
                for (int i3 = 0; i3 < str.length(); i3++) {
                    if (Qg3.j(str.charAt(i3))) {
                        length = 0;
                        break;
                    }
                }
            }
        }
        return length;
    }

    public static void r(int i2, Context context, boolean z) {
        Object next;
        C0717Gw2 c0717Gw2;
        f = context.getApplicationContext();
        ArrayList arrayList = c;
        synchronized (arrayList) {
            try {
                Iterator it = arrayList.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((C0717Gw2) next).a != i2);
                c0717Gw2 = (C0717Gw2) next;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c0717Gw2 != null && c0717Gw2.a()) {
            C4959iP0 c4959iP0 = new C4959iP0(SystemClock.elapsedRealtime(), z);
            LinkedHashMap linkedHashMap = e;
            synchronized (linkedHashMap) {
                linkedHashMap.put(c0717Gw2.b, c4959iP0);
                while (true) {
                    LinkedHashMap linkedHashMap2 = e;
                    if (linkedHashMap2.size() <= 32) {
                        break;
                    } else {
                        linkedHashMap2.remove(AbstractC6552oM.H(linkedHashMap2.keySet()));
                    }
                }
            }
            c0717Gw2.o = z ? EnumC0925Iw2.S : EnumC0925Iw2.P;
            e();
            AbstractC5030if3.f(b, null, 0, new C2172Uw2(z, c0717Gw2, c4959iP0, null), 3);
        }
    }

    public static void s(Context context) {
        Context applicationContext = context.getApplicationContext();
        AbstractC3558d93.a = false;
        AbstractC3558d93.c = "";
        try {
            new C2555Yo1(applicationContext).a.cancel(null, 7361);
        } catch (Throwable unused) {
        }
        e();
    }

    public static Sh3 t(C7787sy2 c7787sy2) {
        C4959iP0 c4959iP0;
        LinkedHashMap linkedHashMap = e;
        synchronized (linkedHashMap) {
            c4959iP0 = (C4959iP0) linkedHashMap.get(c7787sy2.b);
        }
        if (c4959iP0 == null) {
            return C5493kP0.a;
        }
        long j2 = c7787sy2.f;
        Long lValueOf = Long.valueOf(j2);
        if (j2 <= 0) {
            lValueOf = null;
        }
        return c4959iP0.a > (lValueOf != null ? lValueOf.longValue() : SystemClock.elapsedRealtime()) ? C5493kP0.a : new C5761lP0(c4959iP0.b);
    }

    public static ArrayList u() {
        List<C0717Gw2> listQ0;
        boolean z;
        C1029Jw2 c1029Jw2;
        long j2;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList = c;
        synchronized (arrayList) {
            listQ0 = AbstractC6552oM.q0(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(listQ0, 10));
        for (C0717Gw2 c0717Gw2 : listQ0) {
            arrayList2.add(new C5911ly1(Long.valueOf(c0717Gw2.j), Long.valueOf(c0717Gw2.a() ? jElapsedRealtime : Math.max(c0717Gw2.p, c0717Gw2.j))));
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(listQ0, 10));
        Iterator it = listQ0.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            C0717Gw2 c0717Gw3 = (C0717Gw2) next;
            Iterable iterableE = AbstractC6820pM.e(arrayList2);
            if (!(iterableE instanceof Collection) || !((Collection) iterableE).isEmpty()) {
                YB0 it2 = iterableE.iterator();
                while (true) {
                    if (!it2.Q) {
                        z = false;
                        break;
                    }
                    int iA = it2.a();
                    if (iA != i2 && ((Number) ((C5911ly1) arrayList2.get(iA)).O).longValue() < ((Number) ((C5911ly1) arrayList2.get(i2)).P).longValue() && ((Number) ((C5911ly1) arrayList2.get(i2)).O).longValue() < ((Number) ((C5911ly1) arrayList2.get(iA)).P).longValue()) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            synchronized (c0717Gw3) {
                j2 = jElapsedRealtime;
                c1029Jw2 = new C1029Jw2(c0717Gw3.a, c0717Gw3.x, (List) c0717Gw3.A.getValue(), c0717Gw3.C, c0717Gw3.m, c0717Gw3.n, (c0717Gw3.a() ? jElapsedRealtime : c0717Gw3.p) - c0717Gw3.j, c0717Gw3.o, c0717Gw3.k.i(jElapsedRealtime - c0717Gw3.j), c0717Gw3.l.e, c0717Gw3.t, z, (List) ((C5911ly1) c0717Gw3.z.getValue()).P, c0717Gw3.j);
            }
            ArrayList arrayList4 = arrayList3;
            arrayList4.add(c1029Jw2);
            arrayList3 = arrayList4;
            i2 = i3;
            arrayList2 = arrayList2;
            it = it;
            jElapsedRealtime = j2;
        }
        return arrayList3;
    }
}
