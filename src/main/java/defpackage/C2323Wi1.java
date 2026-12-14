package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: Wi1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2323Wi1 implements InterfaceC0145Bj2 {
    public final WU O;
    public final String P;
    public final C1563Pa1 Q;
    public final InterfaceC0555Fi0 R;
    public final InterfaceC0139Bi0 S;
    public final InterfaceC0139Bi0 T;
    public final InterfaceC0035Ai0 U;
    public final C0868Ii1 V;
    public final C0991Jn0 W;
    public final C0772Hk1 X;
    public volatile C0764Hi1 Y;
    public volatile boolean Z;
    public final String a0;
    public String b0;
    public int c0;
    public volatile long d0;
    public volatile String e0;

    public C2323Wi1(WU wu, String str, C1563Pa1 c1563Pa1, S8 s8, InterfaceC0139Bi0 interfaceC0139Bi0) {
        C6724p01 c6724p01 = C6724p01.p0;
        C9597zi1 c9597zi1 = C9597zi1.W;
        C0868Ii1 c0868Ii1 = new C0868Ii1();
        C0991Jn0 c0991Jn0 = new C0991Jn0(4, (byte) 0);
        this.O = wu;
        this.P = "Aoede";
        this.Q = c1563Pa1;
        this.R = s8;
        this.S = interfaceC0139Bi0;
        this.T = c6724p01;
        this.U = c9597zi1;
        this.V = c0868Ii1;
        this.W = c0991Jn0;
        this.X = AbstractC9162y53.a();
        this.a0 = str;
        this.b0 = str;
        this.e0 = "";
    }

    @Override // defpackage.InterfaceC0145Bj2
    public final void a() {
        if (this.Z) {
            return;
        }
        AbstractC5030if3.f(this.O, null, 0, new C2219Vi1(this, null), 3);
    }

    @Override // defpackage.InterfaceC0145Bj2
    public final void b() {
        C0764Hi1 c0764Hi1 = this.Y;
        if (c0764Hi1 == null) {
            return;
        }
        c0764Hi1.g = true;
        c0764Hi1.b.s(C0036Ai1.b);
        AbstractC5030if3.f(this.O, null, 0, new C1491Oi1(this, c0764Hi1, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:123:0x02b1 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #1 {all -> 0x0054, blocks: (B:14:0x0042, B:71:0x0172, B:74:0x017a, B:76:0x0186, B:77:0x018a, B:79:0x0195, B:81:0x019d, B:83:0x01a4, B:84:0x01a7, B:85:0x01ab, B:87:0x01b3, B:94:0x020b, B:96:0x0210, B:97:0x0221, B:99:0x022c, B:42:0x00e2, B:46:0x00e9, B:50:0x0115, B:52:0x0119, B:58:0x0131, B:62:0x013a, B:65:0x0142, B:67:0x014b, B:123:0x02b1, B:101:0x0230, B:90:0x01fa, B:92:0x0205, B:103:0x023d, B:105:0x0245, B:108:0x025b, B:115:0x026f, B:119:0x0284, B:121:0x028e, B:122:0x02ab, B:30:0x00ac, B:32:0x00b0, B:33:0x00b9, B:38:0x00c7, B:40:0x00cf), top: B:130:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e2 A[Catch: all -> 0x0054, TryCatch #1 {all -> 0x0054, blocks: (B:14:0x0042, B:71:0x0172, B:74:0x017a, B:76:0x0186, B:77:0x018a, B:79:0x0195, B:81:0x019d, B:83:0x01a4, B:84:0x01a7, B:85:0x01ab, B:87:0x01b3, B:94:0x020b, B:96:0x0210, B:97:0x0221, B:99:0x022c, B:42:0x00e2, B:46:0x00e9, B:50:0x0115, B:52:0x0119, B:58:0x0131, B:62:0x013a, B:65:0x0142, B:67:0x014b, B:123:0x02b1, B:101:0x0230, B:90:0x01fa, B:92:0x0205, B:103:0x023d, B:105:0x0245, B:108:0x025b, B:115:0x026f, B:119:0x0284, B:121:0x028e, B:122:0x02ab, B:30:0x00ac, B:32:0x00b0, B:33:0x00b9, B:38:0x00c7, B:40:0x00cf), top: B:130:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:48:0x010e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x010f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0119 A[Catch: all -> 0x0054, TryCatch #1 {all -> 0x0054, blocks: (B:14:0x0042, B:71:0x0172, B:74:0x017a, B:76:0x0186, B:77:0x018a, B:79:0x0195, B:81:0x019d, B:83:0x01a4, B:84:0x01a7, B:85:0x01ab, B:87:0x01b3, B:94:0x020b, B:96:0x0210, B:97:0x0221, B:99:0x022c, B:42:0x00e2, B:46:0x00e9, B:50:0x0115, B:52:0x0119, B:58:0x0131, B:62:0x013a, B:65:0x0142, B:67:0x014b, B:123:0x02b1, B:101:0x0230, B:90:0x01fa, B:92:0x0205, B:103:0x023d, B:105:0x0245, B:108:0x025b, B:115:0x026f, B:119:0x0284, B:121:0x028e, B:122:0x02ab, B:30:0x00ac, B:32:0x00b0, B:33:0x00b9, B:38:0x00c7, B:40:0x00cf), top: B:130:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0129  */
    /* JADX WARN: Code duplicated, block: B:58:0x0131 A[Catch: all -> 0x0054, TryCatch #1 {all -> 0x0054, blocks: (B:14:0x0042, B:71:0x0172, B:74:0x017a, B:76:0x0186, B:77:0x018a, B:79:0x0195, B:81:0x019d, B:83:0x01a4, B:84:0x01a7, B:85:0x01ab, B:87:0x01b3, B:94:0x020b, B:96:0x0210, B:97:0x0221, B:99:0x022c, B:42:0x00e2, B:46:0x00e9, B:50:0x0115, B:52:0x0119, B:58:0x0131, B:62:0x013a, B:65:0x0142, B:67:0x014b, B:123:0x02b1, B:101:0x0230, B:90:0x01fa, B:92:0x0205, B:103:0x023d, B:105:0x0245, B:108:0x025b, B:115:0x026f, B:119:0x0284, B:121:0x028e, B:122:0x02ab, B:30:0x00ac, B:32:0x00b0, B:33:0x00b9, B:38:0x00c7, B:40:0x00cf), top: B:130:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0137 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:61:0x0138 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:64:0x0140  */
    /* JADX WARN: Code duplicated, block: B:67:0x014b A[Catch: all -> 0x0054, TryCatch #1 {all -> 0x0054, blocks: (B:14:0x0042, B:71:0x0172, B:74:0x017a, B:76:0x0186, B:77:0x018a, B:79:0x0195, B:81:0x019d, B:83:0x01a4, B:84:0x01a7, B:85:0x01ab, B:87:0x01b3, B:94:0x020b, B:96:0x0210, B:97:0x0221, B:99:0x022c, B:42:0x00e2, B:46:0x00e9, B:50:0x0115, B:52:0x0119, B:58:0x0131, B:62:0x013a, B:65:0x0142, B:67:0x014b, B:123:0x02b1, B:101:0x0230, B:90:0x01fa, B:92:0x0205, B:103:0x023d, B:105:0x0245, B:108:0x025b, B:115:0x026f, B:119:0x0284, B:121:0x028e, B:122:0x02ab, B:30:0x00ac, B:32:0x00b0, B:33:0x00b9, B:38:0x00c7, B:40:0x00cf), top: B:130:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0168 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0169  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0169 -> B:71:0x0172). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.InterfaceC0145Bj2
    public final java.lang.Object c(java.lang.String r21, defpackage.InterfaceC4174fU r22) {
        /*
            Method dump skipped, instruction units count: 710
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C2323Wi1.c(java.lang.String, fU):java.lang.Object");
    }

    @Override // defpackage.InterfaceC0145Bj2
    public final void close() {
        this.Z = true;
        C0764Hi1 c0764Hi1 = this.Y;
        if (c0764Hi1 != null) {
            g(c0764Hi1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d5  */
    public final void d(String str, String str2, C0764Hi1 c0764Hi1) {
        C0991Jn0 c0991Jn0;
        EnumC2427Xi1 enumC2427Xi1;
        String strJ;
        int i;
        String string = AbstractC5868ln2.s0(str).toString();
        String string2 = AbstractC5868ln2.s0(str2).toString();
        if (string2.length() != 0) {
            if (string2.length() <= (((double) string.length()) * 2.2d) + ((double) 40)) {
                ArrayList arrayListC = AbstractC3543d63.c(string);
                if (arrayListC.size() >= 4) {
                    Set setT0 = AbstractC6552oM.t0(AbstractC3543d63.c(string2));
                    if (!setT0.isEmpty()) {
                        if (arrayListC.isEmpty()) {
                            i = 0;
                        } else {
                            Iterator it = arrayListC.iterator();
                            i = 0;
                            while (it.hasNext()) {
                                if (setT0.contains((String) it.next()) && (i = i + 1) < 0) {
                                    AbstractC6820pM.p();
                                    throw null;
                                }
                            }
                        }
                        if (((double) i) / ((double) arrayListC.size()) < 0.3d) {
                        }
                    }
                }
                this.c0 = 0;
                c0991Jn0 = this.W;
                enumC2427Xi1 = c0764Hi1.a;
                c0991Jn0.getClass();
                if (enumC2427Xi1 == EnumC2427Xi1.FAST) {
                    c0991Jn0.P = 0;
                }
            }
            this.c0++;
            this.T.k(AbstractC6079mb1.f("MOUTH did not read the line as written. given=\"", AbstractC5868ln2.p0(120, str), "\" said=\"", AbstractC5868ln2.p0(120, str2), "\""));
            C0991Jn0 c0991Jn1 = this.W;
            EnumC2427Xi1 enumC2427Xi2 = c0764Hi1.a;
            c0991Jn1.getClass();
            if (enumC2427Xi2 != EnumC2427Xi1.FAST) {
                strJ = null;
            } else {
                int i2 = c0991Jn1.P + 1;
                c0991Jn1.P = i2;
                if (i2 >= 2) {
                    strJ = c0991Jn1.j(enumC2427Xi2, "did not read the line twice in a row");
                } else {
                    strJ = null;
                }
            }
            h(strJ);
        } else {
            this.c0 = 0;
            c0991Jn0 = this.W;
            enumC2427Xi1 = c0764Hi1.a;
            c0991Jn0.getClass();
            if (enumC2427Xi1 == EnumC2427Xi1.FAST) {
                c0991Jn0.P = 0;
            }
        }
        if (c0764Hi1.f >= 25 || ((Number) c0764Hi1.m.U.a()).longValue() - c0764Hi1.d > 480000 || c0764Hi1.j || this.c0 >= 2 || c0764Hi1.a != this.W.l()) {
            this.c0 = 0;
            AbstractC5030if3.f(this.O, null, 0, new C1387Ni1(this, c0764Hi1, null), 3);
        }
    }

    public final void e(long j, String str) {
        if (!AbstractC2894ag3.b(f(), str)) {
            this.T.k("MOUTH standing down for " + (j / ((long) 1000)) + "s: " + str);
        }
        this.d0 = ((Number) this.U.a()).longValue() + j;
        this.e0 = str;
    }

    public final String f() {
        return ((Number) this.U.a()).longValue() < this.d0 ? this.e0 : "";
    }

    public final void g(C0764Hi1 c0764Hi1) {
        c0764Hi1.g = true;
        try {
            C2907aj1 c2907aj1 = c0764Hi1.e;
            if (c2907aj1 == null) {
                c2907aj1 = null;
            }
            c2907aj1.f = true;
            c2907aj1.g = false;
            try {
                HS2 hs2 = c2907aj1.e;
                if (hs2 != null) {
                    ((C7098qO1) hs2).c(1000, "client");
                }
            } catch (Throwable unused) {
            }
            c2907aj1.e = null;
        } catch (Throwable unused2) {
        }
        if (this.Y == c0764Hi1) {
            this.Y = null;
        }
    }

    public final void h(String str) {
        if (str != null) {
            this.T.k(AbstractC6079mb1.f("MOUTH fell back to ", AbstractC5868ln2.X("models/", EnumC2427Xi1.EXPRESSIVE.Q.O), " (", str, ")"));
        }
    }

    public final void i(C0140Bi1 c0140Bi1, EnumC2427Xi1 enumC2427Xi1) {
        List list = AbstractC9083xn2.a;
        boolean z = c0140Bi1.d;
        String str = c0140Bi1.b;
        int i = c0140Bi1.c;
        int iA = AbstractC9083xn2.a(str, i, z);
        String str2 = enumC2427Xi1.O;
        String strP0 = AbstractC5868ln2.p0(100, str);
        StringBuilder sbB = AbstractC2868ab2.b("MOUTH lost model=", str2, " code=");
        int i2 = c0140Bi1.a;
        AbstractC0094Ax.x(sbB, i2, " http=", i, " cause=");
        sbB.append(AbstractC7055qD2.t(iA));
        sbB.append(" reason=");
        sbB.append(strP0);
        String string = sbB.toString();
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.T;
        interfaceC0139Bi0.k(string);
        if (enumC2427Xi1 == EnumC2427Xi1.FAST) {
            int iC = AbstractC0094Ax.C(iA);
            C0991Jn0 c0991Jn0 = this.W;
            if (iC == 0) {
                c0991Jn0.getClass();
                h(c0991Jn0.j(enumC2427Xi1, "the session was lost (code " + i2 + ")"));
                return;
            }
            if (iC == 1) {
                h(c0991Jn0.j(enumC2427Xi1, "refused at the handshake"));
                return;
            } else if (iC == 2) {
                h(c0991Jn0.j(enumC2427Xi1, "its quota is spent"));
                return;
            } else {
                if (iC != 3) {
                    return;
                }
                e(20000L, "the voice server could not be reached");
                return;
            }
        }
        int iC2 = AbstractC0094Ax.C(iA);
        if (iC2 != 1) {
            if (iC2 == 2) {
                e(120000L, "the Gemini key's quota is spent for now");
                return;
            } else {
                if (iC2 != 3) {
                    return;
                }
                e(20000L, "the voice server could not be reached");
                return;
            }
        }
        String str3 = this.b0;
        String str4 = this.P;
        if (AbstractC2894ag3.b(str3, str4)) {
            e(600000L, "the voice server refused this key or model");
            return;
        }
        interfaceC0139Bi0.k("MOUTH handshake refused with voice=" + this.b0 + " — retrying with " + str4);
        this.b0 = str4;
    }

    public final C0764Hi1 j(EnumC2427Xi1 enumC2427Xi1) {
        String str = enumC2427Xi1 == EnumC2427Xi1.FAST ? this.a0 : this.b0;
        C0764Hi1 c0764Hi1 = new C0764Hi1(this, str, enumC2427Xi1);
        c0764Hi1.e = (C2907aj1) this.R.j(str, c0764Hi1);
        this.Y = c0764Hi1;
        C2907aj1 c2907aj1 = c0764Hi1.e;
        if (c2907aj1 == null) {
            c2907aj1 = null;
        }
        c2907aj1.getClass();
        XO0 xo0 = enumC2427Xi1.Q;
        xo0.getClass();
        KT1 kt1 = new KT1();
        kt1.f("wss://generativelanguage.googleapis.com/ws/google.ai.generativelanguage.v1beta.GenerativeService.BidiGenerateContent?key=" + c2907aj1.a);
        c2907aj1.e = C4516gk0.b.c(kt1.a(), new C2635Zi1(xo0, c2907aj1));
        return c0764Hi1;
    }

    public final void k() {
        if (this.Y == null && f().length() == 0) {
            j(this.W.l());
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(EnumC2427Xi1 enumC2427Xi1, InterfaceC4174fU interfaceC4174fU) {
        C1699Qi1 c1699Qi1;
        C0764Hi1 c0764Hi1J;
        C2323Wi1 c2323Wi1;
        C0140Bi1 c0140Bi1;
        if (interfaceC4174fU instanceof C1699Qi1) {
            c1699Qi1 = (C1699Qi1) interfaceC4174fU;
            int i = c1699Qi1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1699Qi1.V = i - Integer.MIN_VALUE;
            } else {
                c1699Qi1 = new C1699Qi1(this, interfaceC4174fU);
            }
        } else {
            c1699Qi1 = new C1699Qi1(this, interfaceC4174fU);
        }
        Object objQ = c1699Qi1.T;
        XU xu = XU.O;
        int i2 = c1699Qi1.V;
        if (i2 == 0) {
            Gg3.i(objQ);
            C0764Hi1 c0764Hi1 = this.Y;
            if (c0764Hi1 != null) {
                if (n(c0764Hi1, enumC2427Xi1 == null ? this.W.l() : enumC2427Xi1, false) != null) {
                    g(c0764Hi1);
                    if (c0764Hi1.i && c0764Hi1.a == EnumC2427Xi1.FAST && (c0140Bi1 = c0764Hi1.k) != null) {
                        i(c0140Bi1, c0764Hi1.a);
                    }
                }
            }
            C0764Hi1 c0764Hi2 = this.Y;
            if (c0764Hi2 == null) {
                if (enumC2427Xi1 == null) {
                    enumC2427Xi1 = this.W.l();
                }
                c0764Hi1J = j(enumC2427Xi1);
            } else {
                c0764Hi1J = c0764Hi2;
            }
            long j = this.V.d;
            C1803Ri1 c1803Ri1 = new C1803Ri1(c0764Hi1J, null);
            c1699Qi1.R = this;
            c1699Qi1.S = c0764Hi1J;
            c1699Qi1.V = 1;
            objQ = AbstractC6885pb3.q(j, c1803Ri1, c1699Qi1);
            if (objQ == xu) {
                return xu;
            }
            c2323Wi1 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0764Hi1J = c1699Qi1.S;
            c2323Wi1 = c1699Qi1.R;
            Gg3.i(objQ);
        }
        if (AbstractC2894ag3.b((Boolean) objQ, Boolean.TRUE)) {
            return c0764Hi1J;
        }
        c2323Wi1.g(c0764Hi1J);
        C0140Bi1 c0140Bi2 = c0764Hi1J.k;
        if (c0140Bi2 != null) {
            c2323Wi1.i(c0140Bi2, c0764Hi1J.a);
        } else {
            InterfaceC0139Bi0 interfaceC0139Bi0 = c2323Wi1.T;
            StringBuilder sbL = AbstractC0094Ax.l("MOUTH connect timed out after ", c2323Wi1.V.d, "ms (", c0764Hi1J.a.O);
            sbL.append(")");
            interfaceC0139Bi0.k(sbL.toString());
            c2323Wi1.e(20000L, "the voice server did not answer");
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:44:0x0119  */
    /* JADX WARN: Code duplicated, block: B:46:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0123 A[EDGE_INSN: B:47:0x0123->B:32:0x00c8 BREAK  A[LOOP:0: B:15:0x0058->B:86:0x01f1]] */
    /* JADX WARN: Code duplicated, block: B:49:0x015e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0162  */
    /* JADX WARN: Code duplicated, block: B:52:0x016a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0172 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0174  */
    /* JADX WARN: Code duplicated, block: B:57:0x017f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0185  */
    /* JADX WARN: Code duplicated, block: B:60:0x0187 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x019f  */
    /* JADX WARN: Code duplicated, block: B:67:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:74:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:75:0x01be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r2v10, types: [int] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v16, types: [int] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00f3 -> B:39:0x00f8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object m(defpackage.C0764Hi1 r21, java.lang.String r22, defpackage.InterfaceC4174fU r23) {
        /*
            Method dump skipped, instruction units count: 525
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C2323Wi1.m(Hi1, java.lang.String, fU):java.lang.Object");
    }

    public final String n(C0764Hi1 c0764Hi1, EnumC2427Xi1 enumC2427Xi1, boolean z) {
        if (c0764Hi1.i) {
            return "dead";
        }
        if (c0764Hi1.g) {
            return "cut";
        }
        if (c0764Hi1.j) {
            return "goaway";
        }
        if (c0764Hi1.f >= 25 - (z ? 5 : 0)) {
            return "lines";
        }
        if (((Number) this.U.a()).longValue() - c0764Hi1.d > 480000 - (z ? 60000L : 0L)) {
            return "age";
        }
        if (c0764Hi1.a != enumC2427Xi1) {
            return "model";
        }
        return null;
    }
}
