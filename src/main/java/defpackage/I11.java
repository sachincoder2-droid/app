package defpackage;

import android.content.Context;
import com.getmaya.android.agentic.HunterSttNative;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class I11 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public XO0 S;
    public C4084f8 T;
    public String U;
    public boolean V;
    public boolean W;
    public long X;
    public int Y;
    public final /* synthetic */ MayaForegroundService Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I11(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.Z = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((I11) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new I11(this.Z, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0172  */
    /* JADX WARN: Code duplicated, block: B:121:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:142:0x0203  */
    /* JADX WARN: Code duplicated, block: B:144:0x0207  */
    /* JADX WARN: Code duplicated, block: B:147:0x0214  */
    /* JADX WARN: Code duplicated, block: B:149:0x0218  */
    /* JADX WARN: Code duplicated, block: B:151:0x0228  */
    /* JADX WARN: Code duplicated, block: B:155:0x022f A[Catch: all -> 0x0237, TryCatch #1 {, blocks: (B:153:0x022b, B:155:0x022f, B:156:0x0232), top: B:234:0x022b }] */
    /* JADX WARN: Code duplicated, block: B:156:0x0232 A[Catch: all -> 0x0237, TRY_LEAVE, TryCatch #1 {, blocks: (B:153:0x022b, B:155:0x022f, B:156:0x0232), top: B:234:0x022b }] */
    /* JADX WARN: Code duplicated, block: B:166:0x0244  */
    /* JADX WARN: Code duplicated, block: B:168:0x0247 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:182:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:183:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:186:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:187:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:190:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:191:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:195:0x02fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:198:0x0305 A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:10:0x001c, B:215:0x036c, B:217:0x0376, B:16:0x0031, B:207:0x0351, B:209:0x0357, B:212:0x035e, B:223:0x0394, B:17:0x0036, B:196:0x02ff, B:198:0x0305, B:201:0x030d, B:203:0x032c, B:204:0x032f, B:226:0x03a2, B:193:0x02ea), top: B:233:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:203:0x032c A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:10:0x001c, B:215:0x036c, B:217:0x0376, B:16:0x0031, B:207:0x0351, B:209:0x0357, B:212:0x035e, B:223:0x0394, B:17:0x0036, B:196:0x02ff, B:198:0x0305, B:201:0x030d, B:203:0x032c, B:204:0x032f, B:226:0x03a2, B:193:0x02ea), top: B:233:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:206:0x0350 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:209:0x0357 A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:10:0x001c, B:215:0x036c, B:217:0x0376, B:16:0x0031, B:207:0x0351, B:209:0x0357, B:212:0x035e, B:223:0x0394, B:17:0x0036, B:196:0x02ff, B:198:0x0305, B:201:0x030d, B:203:0x032c, B:204:0x032f, B:226:0x03a2, B:193:0x02ea), top: B:233:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:215:0x036c A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:10:0x001c, B:215:0x036c, B:217:0x0376, B:16:0x0031, B:207:0x0351, B:209:0x0357, B:212:0x035e, B:223:0x0394, B:17:0x0036, B:196:0x02ff, B:198:0x0305, B:201:0x030d, B:203:0x032c, B:204:0x032f, B:226:0x03a2, B:193:0x02ea), top: B:233:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:234:0x022b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0098 A[PHI: r10
  0x0098: PHI (r10v5 java.lang.String) = (r10v2 java.lang.String), (r10v2 java.lang.String), (r10v2 java.lang.String), (r10v1 java.lang.String) binds: [B:34:0x009e, B:36:0x00a1, B:38:0x00a7, B:30:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:74:0x0115  */
    /* JADX WARN: Code duplicated, block: B:88:0x014c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0158 A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:218:0x0381 -> B:220:0x0384). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x013d -> B:85:0x0140). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objD;
        boolean z;
        String strE;
        boolean z2;
        XO0 xo0;
        C4084f8 c4084f8;
        long j;
        MayaForegroundService mayaForegroundService;
        XO0 xo1;
        MayaForegroundService mayaForegroundService2;
        C6299nP2 c6299nP2;
        String strName;
        boolean z3;
        boolean z4;
        MayaForegroundService mayaForegroundService3;
        C3937eb1 c3937eb1;
        C6074ma1 c6074ma1;
        C4084f8 c4084f9;
        boolean z5;
        YJ1 yj1C;
        C9431z6 c9431z6;
        boolean z6;
        SD0 sd0;
        C3937eb1 c3937eb2;
        long j2;
        long j3;
        long j4;
        XU xu = XU.O;
        int i = this.Y;
        try {
            if (i != 0) {
                if (i == 1) {
                    Gg3.i(obj);
                    objD = obj;
                } else {
                    if (i == 2) {
                        j = this.X;
                        z = this.W;
                        z2 = this.V;
                        strE = this.U;
                        c4084f8 = this.T;
                        xo0 = this.S;
                        Gg3.i(obj);
                        long j5 = 200;
                        j += j5;
                        mayaForegroundService = this.Z;
                        if (mayaForegroundService.P != null && (sd0 = mayaForegroundService.i2) != null && sd0.c() && j < 12000 && !this.Z.o2) {
                            this.S = xo0;
                            this.T = c4084f8;
                            this.U = strE;
                            this.V = z2;
                            this.W = z;
                            this.X = j;
                            this.Y = 2;
                            j5 = 200;
                            if (R03.b(200L, this) == xu) {
                                return xu;
                            }
                            j += j5;
                            mayaForegroundService = this.Z;
                            if (mayaForegroundService.P != null) {
                            }
                            xo1 = this.Z.j3;
                            if (!this.Z.o2) {
                                mayaForegroundService2 = this.Z;
                                if (mayaForegroundService2.P != null) {
                                    if (xo1 == xo0) {
                                        c6299nP2 = null;
                                    } else {
                                        c6299nP2 = null;
                                    }
                                    if (c6299nP2 == null) {
                                    }
                                    C2544Yl2 c2544Yl2 = MayaForegroundService.E7;
                                    Boolean bool = Boolean.TRUE;
                                    c2544Yl2.getClass();
                                    c2544Yl2.j(null, bool);
                                    File file = AbstractC3806e6.a;
                                    if (xo1 != null) {
                                        strName = xo1.name();
                                    } else {
                                        strName = null;
                                    }
                                    String strName2 = xo0.name();
                                    if (this.Z.m3.length() > 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (strE.length() > 0) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    StringBuilder sbN = AbstractC0094Ax.n("LIVE profile swap ", strName, " -> ", strName2, " agentic=");
                                    sbN.append(z3);
                                    sbN.append("->");
                                    sbN.append(z4);
                                    AbstractC3806e6.c(sbN.toString());
                                    mayaForegroundService3 = this.Z;
                                    this.S = null;
                                    this.T = null;
                                    this.U = null;
                                    this.Y = 3;
                                    if (MayaForegroundService.j(15000L, this, mayaForegroundService3) == xu) {
                                        return xu;
                                    }
                                    if (!this.Z.o2) {
                                        C2544Yl2 c2544Yl3 = MayaForegroundService.h6;
                                        EnumC5004ia1 enumC5004ia1 = EnumC5004ia1.P;
                                        c2544Yl3.getClass();
                                        c2544Yl3.j(null, enumC5004ia1);
                                        this.Z.p2 = null;
                                        MayaForegroundService mayaForegroundService4 = this.Z;
                                        mayaForegroundService4.g2 = 0;
                                        mayaForegroundService4.U3("profile-swap");
                                        c3937eb2 = this.Z.P;
                                        if (c3937eb2 != null) {
                                            c3937eb2.F0(true);
                                        }
                                        MayaForegroundService mayaForegroundService5 = this.Z;
                                        mayaForegroundService5.P = null;
                                        mayaForegroundService5.j3 = null;
                                        this.Z.k3 = false;
                                        this.Z.l3 = false;
                                        this.Z.m3 = "";
                                        this.Y = 4;
                                        if (R03.b(800L, this) == xu) {
                                            return xu;
                                        }
                                        if (!this.Z.o2) {
                                            MayaForegroundService.G3(this.Z, true, false, 2);
                                            j2 = 12000;
                                            j3 = 0;
                                            if (j3 < j2) {
                                            }
                                            C2544Yl2 c2544Yl4 = MayaForegroundService.E7;
                                            Boolean bool2 = Boolean.FALSE;
                                            c2544Yl4.getClass();
                                            c2544Yl4.j(null, bool2);
                                            return UG2.a;
                                        }
                                        UG2 ug2 = UG2.a;
                                        C2544Yl2 c2544Yl5 = MayaForegroundService.E7;
                                        Boolean bool3 = Boolean.FALSE;
                                        c2544Yl5.getClass();
                                        c2544Yl5.j(null, bool3);
                                        return ug2;
                                    }
                                    UG2 ug3 = UG2.a;
                                    C2544Yl2 c2544Yl6 = MayaForegroundService.E7;
                                    Boolean bool4 = Boolean.FALSE;
                                    c2544Yl6.getClass();
                                    c2544Yl6.j(null, bool4);
                                    return ug3;
                                }
                            }
                            C2544Yl2 c2544Yl7 = MayaForegroundService.E7;
                            Boolean bool5 = Boolean.FALSE;
                            c2544Yl7.getClass();
                            c2544Yl7.j(null, bool5);
                            return UG2.a;
                        }
                        xo1 = this.Z.j3;
                        if (!this.Z.o2 && !this.Z.e0) {
                            mayaForegroundService2 = this.Z;
                            if (mayaForegroundService2.P != null && (xo1 != xo0 || mayaForegroundService2.k3 != z2 || this.Z.l3 != z || !AbstractC2894ag3.b(this.Z.m3, strE))) {
                                if (xo1 == xo0 || this.Z.k3 != z2 || this.Z.l3 != z || this.Z.m3.length() <= 0 || c4084f8 == null || (c3937eb1 = this.Z.P) == null) {
                                    c6299nP2 = null;
                                } else {
                                    C4084f8 c4084f8A = c4084f8.a(c3937eb1.M.a);
                                    H7 h7 = c3937eb1.Z;
                                    if (h7 == null || (c6074ma1 = c3937eb1.b0) == null || (c4084f9 = c3937eb1.a0) == null) {
                                        c6299nP2 = null;
                                    } else {
                                        if (c4084f9.c().equals(c4084f8A.c())) {
                                            boolean z7 = !AbstractC2894ag3.b(c4084f9.h(), c4084f8A.h());
                                            boolean z8 = !c4084f9.d().equals(c4084f8A.d());
                                            c6299nP2 = new C6299nP2(z7, z8);
                                            if (!z7 && !z8) {
                                                c6299nP2 = null;
                                            }
                                        } else {
                                            c6299nP2 = null;
                                        }
                                        if (c6299nP2 == null) {
                                            c6299nP2 = null;
                                        } else if (c3937eb1.S) {
                                            int iC = AbstractC0094Ax.C(c4084f8A.g());
                                            if (iC != 0) {
                                                if (iC == 1 || iC == 2) {
                                                    if (c6299nP2.a) {
                                                        if (c6299nP2.b) {
                                                            z5 = c4084f8A.a.f;
                                                            yj1C = C0675Gm0.Q.C(c4084f8A, C9557za1.Y);
                                                            if (h7.z != null) {
                                                                synchronized (h7.C) {
                                                                    c9431z6 = h7.F0;
                                                                    if (c9431z6 != null) {
                                                                        z6 = c9431z6.a;
                                                                    } else {
                                                                        z6 = h7.i0;
                                                                    }
                                                                    z5 = z6;
                                                                }
                                                            }
                                                            if (!h7.J0(z5, yj1C)) {
                                                            }
                                                        }
                                                        c3937eb1.a0 = c4084f8A;
                                                    } else {
                                                        if (c6299nP2.b) {
                                                            z5 = c4084f8A.a.f;
                                                            yj1C = C0675Gm0.Q.C(c4084f8A, C9557za1.Y);
                                                            if (h7.z != null) {
                                                                synchronized (h7.C) {
                                                                    c9431z6 = h7.F0;
                                                                    if (c9431z6 != null) {
                                                                        z6 = c9431z6.a;
                                                                    } else {
                                                                        z6 = h7.i0;
                                                                    }
                                                                    z5 = z6;
                                                                }
                                                            }
                                                            if (!h7.J0(z5, yj1C)) {
                                                            }
                                                        }
                                                        c3937eb1.a0 = c4084f8A;
                                                    }
                                                } else if (iC != 3) {
                                                    if (iC != 4 && iC != 5) {
                                                        throw new C6288nN();
                                                    }
                                                    if (c6299nP2.a) {
                                                        if (c6299nP2.b) {
                                                            z5 = c4084f8A.a.f;
                                                            yj1C = C0675Gm0.Q.C(c4084f8A, C9557za1.Y);
                                                            if (h7.z != null) {
                                                                synchronized (h7.C) {
                                                                    c9431z6 = h7.F0;
                                                                    if (c9431z6 != null) {
                                                                        z6 = c9431z6.a;
                                                                    } else {
                                                                        z6 = h7.i0;
                                                                    }
                                                                    z5 = z6;
                                                                }
                                                            }
                                                            if (!h7.J0(z5, yj1C)) {
                                                            }
                                                        }
                                                        c3937eb1.a0 = c4084f8A;
                                                    } else {
                                                        if (c6299nP2.b) {
                                                            z5 = c4084f8A.a.f;
                                                            yj1C = C0675Gm0.Q.C(c4084f8A, C9557za1.Y);
                                                            if (h7.z != null) {
                                                                synchronized (h7.C) {
                                                                    c9431z6 = h7.F0;
                                                                    if (c9431z6 != null) {
                                                                        z6 = c9431z6.a;
                                                                    } else {
                                                                        z6 = h7.i0;
                                                                    }
                                                                    z5 = z6;
                                                                }
                                                            }
                                                            if (!h7.J0(z5, yj1C)) {
                                                            }
                                                        }
                                                        c3937eb1.a0 = c4084f8A;
                                                    }
                                                }
                                            }
                                            c6299nP2 = null;
                                        } else if (c6299nP2.a || h7.Q0((InterfaceC0555Fi0) c6074ma1.k(c4084f8A))) {
                                            if (c6299nP2.b) {
                                                z5 = c4084f8A.a.f;
                                                yj1C = C0675Gm0.Q.C(c4084f8A, C9557za1.Y);
                                                if (h7.z != null) {
                                                    synchronized (h7.C) {
                                                        c9431z6 = h7.F0;
                                                        if (c9431z6 != null) {
                                                            z6 = c9431z6.a;
                                                        } else {
                                                            z6 = h7.i0;
                                                        }
                                                    }
                                                    z5 = z6;
                                                }
                                                if (!h7.J0(z5, yj1C)) {
                                                    c6299nP2 = null;
                                                }
                                            }
                                            c3937eb1.a0 = c4084f8A;
                                        } else {
                                            c6299nP2 = null;
                                        }
                                    }
                                }
                                if (c6299nP2 == null && c4084f8 != null) {
                                    if (c6299nP2.a) {
                                        File file2 = AbstractC3806e6.a;
                                        AbstractC3806e6.c("LIVE voice swap in session voice=".concat(AbstractC6494o8.a(c4084f8.g())));
                                    }
                                    if (c6299nP2.b) {
                                        File file3 = AbstractC3806e6.a;
                                        C5412k6 c5412k6 = c4084f8.a;
                                        boolean z9 = c5412k6.f;
                                        String str = c5412k6.g;
                                        if (AbstractC8011tn2.o(str)) {
                                            str = "none";
                                        }
                                        AbstractC3806e6.c("LIVE vision swap in session vision=" + z9 + " eyes=" + ((Object) str));
                                    }
                                    this.Z.m3 = strE;
                                    C2544Yl2 c2544Yl8 = MayaForegroundService.E7;
                                    Boolean bool6 = Boolean.FALSE;
                                    c2544Yl8.getClass();
                                    c2544Yl8.j(null, bool6);
                                    return UG2.a;
                                }
                                C2544Yl2 c2544Yl9 = MayaForegroundService.E7;
                                Boolean bool7 = Boolean.TRUE;
                                c2544Yl9.getClass();
                                c2544Yl9.j(null, bool7);
                                File file4 = AbstractC3806e6.a;
                                if (xo1 != null) {
                                    strName = xo1.name();
                                } else {
                                    strName = null;
                                }
                                String strName3 = xo0.name();
                                if (this.Z.m3.length() > 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (strE.length() > 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                StringBuilder sbN2 = AbstractC0094Ax.n("LIVE profile swap ", strName, " -> ", strName3, " agentic=");
                                sbN2.append(z3);
                                sbN2.append("->");
                                sbN2.append(z4);
                                AbstractC3806e6.c(sbN2.toString());
                                mayaForegroundService3 = this.Z;
                                this.S = null;
                                this.T = null;
                                this.U = null;
                                this.Y = 3;
                                if (MayaForegroundService.j(15000L, this, mayaForegroundService3) == xu) {
                                    return xu;
                                }
                                if (!this.Z.o2) {
                                    C2544Yl2 c2544Yl10 = MayaForegroundService.h6;
                                    EnumC5004ia1 enumC5004ia2 = EnumC5004ia1.P;
                                    c2544Yl10.getClass();
                                    c2544Yl10.j(null, enumC5004ia2);
                                    this.Z.p2 = null;
                                    MayaForegroundService mayaForegroundService6 = this.Z;
                                    mayaForegroundService6.g2 = 0;
                                    mayaForegroundService6.U3("profile-swap");
                                    c3937eb2 = this.Z.P;
                                    if (c3937eb2 != null) {
                                        c3937eb2.F0(true);
                                    }
                                    MayaForegroundService mayaForegroundService7 = this.Z;
                                    mayaForegroundService7.P = null;
                                    mayaForegroundService7.j3 = null;
                                    this.Z.k3 = false;
                                    this.Z.l3 = false;
                                    this.Z.m3 = "";
                                    this.Y = 4;
                                    if (R03.b(800L, this) == xu) {
                                        return xu;
                                    }
                                    if (!this.Z.o2) {
                                        MayaForegroundService.G3(this.Z, true, false, 2);
                                        j2 = 12000;
                                        j3 = 0;
                                        if (j3 < j2) {
                                        }
                                        C2544Yl2 c2544Yl11 = MayaForegroundService.E7;
                                        Boolean bool8 = Boolean.FALSE;
                                        c2544Yl11.getClass();
                                        c2544Yl11.j(null, bool8);
                                        return UG2.a;
                                    }
                                    UG2 ug4 = UG2.a;
                                    C2544Yl2 c2544Yl12 = MayaForegroundService.E7;
                                    Boolean bool9 = Boolean.FALSE;
                                    c2544Yl12.getClass();
                                    c2544Yl12.j(null, bool9);
                                    return ug4;
                                }
                                UG2 ug5 = UG2.a;
                                C2544Yl2 c2544Yl13 = MayaForegroundService.E7;
                                Boolean bool10 = Boolean.FALSE;
                                c2544Yl13.getClass();
                                c2544Yl13.j(null, bool10);
                                return ug5;
                            }
                        }
                        C2544Yl2 c2544Yl14 = MayaForegroundService.E7;
                        Boolean bool11 = Boolean.FALSE;
                        c2544Yl14.getClass();
                        c2544Yl14.j(null, bool11);
                        return UG2.a;
                    }
                    if (i == 3) {
                        Gg3.i(obj);
                        if (!this.Z.o2 && !this.Z.e0) {
                            C2544Yl2 c2544Yl15 = MayaForegroundService.h6;
                            EnumC5004ia1 enumC5004ia3 = EnumC5004ia1.P;
                            c2544Yl15.getClass();
                            c2544Yl15.j(null, enumC5004ia3);
                            this.Z.p2 = null;
                            MayaForegroundService mayaForegroundService8 = this.Z;
                            mayaForegroundService8.g2 = 0;
                            mayaForegroundService8.U3("profile-swap");
                            c3937eb2 = this.Z.P;
                            if (c3937eb2 != null) {
                                c3937eb2.F0(true);
                            }
                            MayaForegroundService mayaForegroundService9 = this.Z;
                            mayaForegroundService9.P = null;
                            mayaForegroundService9.j3 = null;
                            this.Z.k3 = false;
                            this.Z.l3 = false;
                            this.Z.m3 = "";
                            this.Y = 4;
                            if (R03.b(800L, this) == xu) {
                                return xu;
                            }
                            if (!this.Z.o2) {
                                MayaForegroundService.G3(this.Z, true, false, 2);
                                j2 = 12000;
                                j3 = 0;
                                if (j3 < j2) {
                                }
                                C2544Yl2 c2544Yl16 = MayaForegroundService.E7;
                                Boolean bool12 = Boolean.FALSE;
                                c2544Yl16.getClass();
                                c2544Yl16.j(null, bool12);
                                return UG2.a;
                            }
                            UG2 ug6 = UG2.a;
                            C2544Yl2 c2544Yl17 = MayaForegroundService.E7;
                            Boolean bool13 = Boolean.FALSE;
                            c2544Yl17.getClass();
                            c2544Yl17.j(null, bool13);
                            return ug6;
                        }
                        UG2 ug7 = UG2.a;
                        C2544Yl2 c2544Yl18 = MayaForegroundService.E7;
                        Boolean bool14 = Boolean.FALSE;
                        c2544Yl18.getClass();
                        c2544Yl18.j(null, bool14);
                        return ug7;
                    }
                    if (i == 4) {
                        Gg3.i(obj);
                        if (!this.Z.o2 && !this.Z.e0) {
                            MayaForegroundService.G3(this.Z, true, false, 2);
                            j2 = 12000;
                            j3 = 0;
                            if (j3 < j2 || MayaForegroundService.h6.getValue() != EnumC5004ia1.P) {
                                C2544Yl2 c2544Yl19 = MayaForegroundService.E7;
                                Boolean bool15 = Boolean.FALSE;
                                c2544Yl19.getClass();
                                c2544Yl19.j(null, bool15);
                                return UG2.a;
                            }
                            this.X = j3;
                            this.Y = 5;
                            j4 = 200;
                            if (R03.b(200L, this) == xu) {
                                return xu;
                            }
                        }
                        UG2 ug8 = UG2.a;
                        C2544Yl2 c2544Yl110 = MayaForegroundService.E7;
                        Boolean bool16 = Boolean.FALSE;
                        c2544Yl110.getClass();
                        c2544Yl110.j(null, bool16);
                        return ug8;
                    }
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j6 = this.X;
                    Gg3.i(obj);
                    j3 = j6;
                    j2 = 12000;
                    j4 = 200;
                }
                j3 += j4;
                if (j3 < j2) {
                }
                C2544Yl2 c2544Yl111 = MayaForegroundService.E7;
                Boolean bool17 = Boolean.FALSE;
                c2544Yl111.getClass();
                c2544Yl111.j(null, bool17);
                return UG2.a;
            }
            Gg3.i(obj);
            S72 s72D = S72.g.d(this.Z.getApplicationContext());
            this.Y = 1;
            objD = AbstractC7301r83.d(s72D.f, this);
            if (objD == xu) {
                return xu;
            }
            C4205fb1 c4205fb1 = (C4205fb1) objD;
            List list = C3937eb1.y1;
            XO0 xo0I = D03.i(c4205fb1);
            Context applicationContext = this.Z.getApplicationContext();
            String str2 = c4205fb1.a0;
            C3809e62 c3809e62 = S72.g;
            if (str2 == null) {
                str2 = "hinglish";
            }
            c3809e62.getClass();
            QH0 qh0G = C3809e62.g(str2);
            String str3 = qh0G.c;
            String str4 = qh0G.g;
            if (str4 == null || AbstractC8011tn2.o(str4)) {
                str4 = "hi-IN";
                if (qh0G.e || str3 == null || AbstractC8011tn2.o(str3)) {
                    str3 = str4;
                }
            } else {
                str3 = str4;
            }
            if (AbstractC1123Ku0.g(str3.equalsIgnoreCase("en-IN") ? Collections.singletonList("en-IN") : AbstractC6820pM.i(str3, "en-IN"))) {
                if (!C7191qj1.U) {
                    boolean z10 = HunterSttNative.INSTANCE.getAvailable() && C0083Au0.o.g(applicationContext);
                    if (z10) {
                        C7191qj1.U = true;
                    }
                    if (!z10) {
                        z = false;
                    }
                }
                z = true;
            } else {
                z = false;
            }
            AbstractC5144j6 abstractC5144j6U = C0675Gm0.u(6, this.Z.getApplicationContext(), false);
            C4610h6 c4610h6 = abstractC5144j6U instanceof C4610h6 ? (C4610h6) abstractC5144j6U : null;
            C4084f8 c4084f10 = c4610h6 != null ? c4610h6.a : null;
            strE = c4084f10 != null ? c4084f10.e() : null;
            if (strE == null) {
                strE = "";
            }
            z2 = true;
            xo0 = xo0I;
            c4084f8 = c4084f10;
            j = 0;
            mayaForegroundService = this.Z;
            if (mayaForegroundService.P != null) {
            }
            xo1 = this.Z.j3;
            if (!this.Z.o2) {
                mayaForegroundService2 = this.Z;
                if (mayaForegroundService2.P != null) {
                    if (xo1 == xo0) {
                        c6299nP2 = null;
                    } else {
                        c6299nP2 = null;
                    }
                    if (c6299nP2 == null) {
                    }
                    C2544Yl2 c2544Yl20 = MayaForegroundService.E7;
                    Boolean bool18 = Boolean.TRUE;
                    c2544Yl20.getClass();
                    c2544Yl20.j(null, bool18);
                    File file5 = AbstractC3806e6.a;
                    if (xo1 != null) {
                        strName = xo1.name();
                    } else {
                        strName = null;
                    }
                    String strName4 = xo0.name();
                    if (this.Z.m3.length() > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (strE.length() > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    StringBuilder sbN3 = AbstractC0094Ax.n("LIVE profile swap ", strName, " -> ", strName4, " agentic=");
                    sbN3.append(z3);
                    sbN3.append("->");
                    sbN3.append(z4);
                    AbstractC3806e6.c(sbN3.toString());
                    mayaForegroundService3 = this.Z;
                    this.S = null;
                    this.T = null;
                    this.U = null;
                    this.Y = 3;
                    if (MayaForegroundService.j(15000L, this, mayaForegroundService3) == xu) {
                        return xu;
                    }
                    if (!this.Z.o2) {
                        C2544Yl2 c2544Yl112 = MayaForegroundService.h6;
                        EnumC5004ia1 enumC5004ia4 = EnumC5004ia1.P;
                        c2544Yl112.getClass();
                        c2544Yl112.j(null, enumC5004ia4);
                        this.Z.p2 = null;
                        MayaForegroundService mayaForegroundService10 = this.Z;
                        mayaForegroundService10.g2 = 0;
                        mayaForegroundService10.U3("profile-swap");
                        c3937eb2 = this.Z.P;
                        if (c3937eb2 != null) {
                            c3937eb2.F0(true);
                        }
                        MayaForegroundService mayaForegroundService11 = this.Z;
                        mayaForegroundService11.P = null;
                        mayaForegroundService11.j3 = null;
                        this.Z.k3 = false;
                        this.Z.l3 = false;
                        this.Z.m3 = "";
                        this.Y = 4;
                        if (R03.b(800L, this) == xu) {
                            return xu;
                        }
                        if (!this.Z.o2) {
                            MayaForegroundService.G3(this.Z, true, false, 2);
                            j2 = 12000;
                            j3 = 0;
                            if (j3 < j2) {
                            }
                            C2544Yl2 c2544Yl113 = MayaForegroundService.E7;
                            Boolean bool19 = Boolean.FALSE;
                            c2544Yl113.getClass();
                            c2544Yl113.j(null, bool19);
                            return UG2.a;
                        }
                        UG2 ug9 = UG2.a;
                        C2544Yl2 c2544Yl114 = MayaForegroundService.E7;
                        Boolean bool110 = Boolean.FALSE;
                        c2544Yl114.getClass();
                        c2544Yl114.j(null, bool110);
                        return ug9;
                    }
                    UG2 ug10 = UG2.a;
                    C2544Yl2 c2544Yl115 = MayaForegroundService.E7;
                    Boolean bool111 = Boolean.FALSE;
                    c2544Yl115.getClass();
                    c2544Yl115.j(null, bool111);
                    return ug10;
                }
            }
            C2544Yl2 c2544Yl116 = MayaForegroundService.E7;
            Boolean bool112 = Boolean.FALSE;
            c2544Yl116.getClass();
            c2544Yl116.j(null, bool112);
            return UG2.a;
        } catch (Throwable th) {
            C2544Yl2 c2544Yl21 = MayaForegroundService.E7;
            Boolean bool20 = Boolean.FALSE;
            c2544Yl21.getClass();
            c2544Yl21.j(null, bool20);
            throw th;
        }
    }
}
