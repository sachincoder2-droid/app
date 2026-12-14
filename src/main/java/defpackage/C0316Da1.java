package defpackage;

import java.io.File;
import java.util.Set;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Da1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0316Da1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C2020Tk2 S;
    public C4696hQ1 T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ C3937eb1 W;
    public final /* synthetic */ String X;
    public final /* synthetic */ JSONObject Y;
    public final /* synthetic */ N42 Z;
    public final /* synthetic */ C4468ga1 a0;
    public final /* synthetic */ C4200fa1 b0;
    public final /* synthetic */ String c0;
    public final /* synthetic */ int d0;
    public final /* synthetic */ boolean e0;
    public final /* synthetic */ long f0;
    public final /* synthetic */ long g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0316Da1(C3937eb1 c3937eb1, String str, JSONObject jSONObject, N42 n42, C4468ga1 c4468ga1, C4200fa1 c4200fa1, String str2, int i, boolean z, long j, long j2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = c3937eb1;
        this.X = str;
        this.Y = jSONObject;
        this.Z = n42;
        this.a0 = c4468ga1;
        this.b0 = c4200fa1;
        this.c0 = str2;
        this.d0 = i;
        this.e0 = z;
        this.f0 = j;
        this.g0 = j2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0316Da1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0316Da1 c0316Da1 = new C0316Da1(this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, interfaceC4174fU);
        c0316Da1.V = obj;
        return c0316Da1;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x025b A[Catch: all -> 0x0262, TryCatch #2 {all -> 0x0262, blocks: (B:115:0x0249, B:117:0x025b, B:121:0x0267, B:123:0x02d7, B:125:0x02db, B:159:0x0377), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0266  */
    /* JADX WARN: Code duplicated, block: B:125:0x02db A[Catch: all -> 0x0262, TRY_LEAVE, TryCatch #2 {all -> 0x0262, blocks: (B:115:0x0249, B:117:0x025b, B:121:0x0267, B:123:0x02d7, B:125:0x02db, B:159:0x0377), top: B:197:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:132:0x02fd A[Catch: all -> 0x031c, TryCatch #19 {all -> 0x031c, blocks: (B:127:0x02e2, B:130:0x02e9, B:132:0x02fd, B:133:0x0318), top: B:217:0x02e2 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0324  */
    /* JADX WARN: Code duplicated, block: B:143:0x0336  */
    /* JADX WARN: Code duplicated, block: B:147:0x034b  */
    /* JADX WARN: Code duplicated, block: B:150:0x0361  */
    /* JADX WARN: Code duplicated, block: B:154:0x036c  */
    /* JADX WARN: Instruction removed from duplicated block: B:132:0x02fd, please report this as an issue */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0378: INVOKE (r13 I:SD0), (r2 I:java.util.concurrent.CancellationException) INTERFACE call: SD0.g(java.util.concurrent.CancellationException):void A[MD:(java.util.concurrent.CancellationException):void (m)], block:B:160:0x0378 */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0383: IGET (r2 I:boolean) = (r14 I:hQ1) hQ1.O boolean, block:B:164:0x0383 */
    /* JADX WARN: Type inference failed for: r14v0, types: [hQ1] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int, mH] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        SD0 sd0G;
        ?? r14;
        C2020Tk2 c2020Tk2F;
        C4696hQ1 c4696hQ1;
        Object objV;
        Throwable th;
        EnumC5996mH enumC5996mH;
        CancellationException e;
        String message;
        String strP0;
        C4468ga1 c4468ga1;
        C4468ga1 c4468ga2;
        N42 n42;
        GM2 gm2;
        GM2 gm3;
        JSONObject jSONObject;
        OH0 oh0;
        EnumC5996mH enumC5996mH2;
        String str = "TOOL ";
        XU xu = XU.O;
        ?? r3 = this.U;
        EnumC5996mH enumC5996mH3 = EnumC5996mH.X;
        String str2 = "reply_language";
        try {
            if (r3 == 0) {
                Gg3.i(obj);
                WU wu = (WU) this.V;
                c2020Tk2F = AbstractC5030if3.f(wu, null, 0, new C0212Ca1(this.W, null), 3);
                c4696hQ1 = new C4696hQ1();
                try {
                    C3937eb1 c3937eb1 = this.W;
                    String str3 = this.X;
                    JSONObject jSONObject2 = this.Y;
                    this.V = wu;
                    this.S = c2020Tk2F;
                    this.T = c4696hQ1;
                    this.U = 1;
                    objV = c3937eb1.V(str3, jSONObject2, this);
                    if (objV == xu) {
                        return xu;
                    }
                } catch (CancellationException e2) {
                    e = e2;
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    enumC5996mH = enumC5996mH3;
                    str2 = "reply_language";
                    File file = AbstractC3806e6.a;
                    String str4 = this.X;
                    String simpleName = th.getClass().getSimpleName();
                    message = th.getMessage();
                    if (message != null) {
                        strP0 = AbstractC5868ln2.p0(160, message);
                    } else {
                        strP0 = null;
                    }
                    AbstractC3806e6.c(str + str4 + " crashed: " + simpleName + ": " + strP0);
                    C3937eb1 c3937eb2 = this.W;
                    String str5 = this.X;
                    StringBuilder sb = new StringBuilder();
                    sb.append(str5);
                    sb.append(": app me internal error, tool chal nahi paaya");
                    c3937eb2.I0 = sb.toString();
                    this.b0.h = this.W.I0;
                    this.b0.e = true;
                    C3937eb1 c3937eb3 = this.W;
                    String str6 = this.c0;
                    C4200fa1 c4200fa1 = this.b0;
                    C6800pH c6800pH = c3937eb3.L0;
                    String str7 = c4200fa1.a;
                    EnumC5192jH enumC5192jHD = AbstractC5460kH.d(str7);
                    EnumC5996mH enumC5996mH4 = EnumC5996mH.T;
                    c6800pH.b(new C5728lH(str6, str7, enumC5192jHD, enumC5996mH4, System.currentTimeMillis(), c3937eb3.I0));
                    C3937eb1.u(c3937eb3, str6, enumC5996mH4);
                    if (!this.e0) {
                        C3937eb1 c3937eb4 = this.W;
                        String str8 = this.c0;
                        String str9 = this.X;
                        c4696hQ1.O = true;
                        gm3 = c3937eb4.X;
                        if (gm3 == null) {
                            gm3 = null;
                        }
                        Set set = PH0.a;
                        jSONObject = new JSONObject();
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Ye tool abhi chal nahi paaya (app me internal error). User ko seedha bolo ki ye kaam abhi nahi ho paya; dobara try mat karo.");
                        oh0 = c3937eb4.P;
                        if (oh0 != null) {
                            jSONObject.put(str2, oh0.a + " — the message above is internal and written in Hinglish; tell the user in " + oh0.a());
                        }
                        gm3.d(str8, str9, null, jSONObject);
                    }
                    c2020Tk2F.g(null);
                    c4468ga1 = this.a0;
                    if (c4468ga1 != null) {
                        C3937eb1 c3937eb5 = this.W;
                        String str10 = this.c0;
                        String str11 = this.X;
                        gm2 = c3937eb5.X;
                        if (gm2 == null) {
                            gm2 = null;
                        }
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("success", false);
                        jSONObject3.put("message", "Server ne ye call wapas le li thi; chalaya nahi gaya.");
                        gm2.d(str10, str11, null, jSONObject3);
                    }
                    c4468ga2 = this.a0;
                    if (c4468ga2 != null) {
                        this.W.q1.remove(this.c0, c4468ga2);
                    }
                    this.W.F0.decrementAndGet();
                    if (!this.b0.e) {
                        C3937eb1.u(this.W, this.c0, enumC5996mH);
                    }
                    n42 = this.Z;
                    if (n42 != null) {
                        P42.d(n42, null);
                    }
                    return UG2.a;
                }
            } else {
                if (r3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C4696hQ1 c4696hQ2 = this.T;
                c2020Tk2F = this.S;
                try {
                    Gg3.i(obj);
                    c4696hQ1 = c4696hQ2;
                    objV = obj;
                } catch (CancellationException e3) {
                    e = e3;
                    throw e;
                } catch (Throwable th3) {
                    th = th3;
                    c4696hQ1 = c4696hQ2;
                    enumC5996mH = enumC5996mH3;
                    str2 = "reply_language";
                    File file2 = AbstractC3806e6.a;
                    String str12 = this.X;
                    String simpleName2 = th.getClass().getSimpleName();
                    message = th.getMessage();
                    if (message != null) {
                        strP0 = AbstractC5868ln2.p0(160, message);
                    } else {
                        strP0 = null;
                    }
                    AbstractC3806e6.c(str + str12 + " crashed: " + simpleName2 + ": " + strP0);
                    C3937eb1 c3937eb6 = this.W;
                    String str13 = this.X;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str13);
                    sb2.append(": app me internal error, tool chal nahi paaya");
                    c3937eb6.I0 = sb2.toString();
                    this.b0.h = this.W.I0;
                    this.b0.e = true;
                    C3937eb1 c3937eb7 = this.W;
                    String str14 = this.c0;
                    C4200fa1 c4200fa2 = this.b0;
                    try {
                        C6800pH c6800pH2 = c3937eb7.L0;
                        String str15 = c4200fa2.a;
                        EnumC5192jH enumC5192jHD2 = AbstractC5460kH.d(str15);
                        EnumC5996mH enumC5996mH5 = EnumC5996mH.T;
                        c6800pH2.b(new C5728lH(str14, str15, enumC5192jHD2, enumC5996mH5, System.currentTimeMillis(), c3937eb7.I0));
                        C3937eb1.u(c3937eb7, str14, enumC5996mH5);
                    } catch (Throwable unused) {
                    }
                    if (!this.e0) {
                        C3937eb1 c3937eb8 = this.W;
                        String str16 = this.c0;
                        String str17 = this.X;
                        try {
                            c4696hQ1.O = true;
                            gm3 = c3937eb8.X;
                            if (gm3 == null) {
                                gm3 = null;
                            }
                            Set set2 = PH0.a;
                            jSONObject = new JSONObject();
                            jSONObject.put("success", false);
                            jSONObject.put("message", "Ye tool abhi chal nahi paaya (app me internal error). User ko seedha bolo ki ye kaam abhi nahi ho paya; dobara try mat karo.");
                            oh0 = c3937eb8.P;
                            if (oh0 != null) {
                                jSONObject.put(str2, oh0.a + " — the message above is internal and written in Hinglish; tell the user in " + oh0.a());
                            }
                            gm3.d(str16, str17, null, jSONObject);
                        } catch (Throwable unused2) {
                        }
                    }
                    c2020Tk2F.g(null);
                    c4468ga1 = this.a0;
                    if (c4468ga1 != null) {
                        C3937eb1 c3937eb9 = this.W;
                        String str18 = this.c0;
                        String str19 = this.X;
                        try {
                            gm2 = c3937eb9.X;
                            if (gm2 == null) {
                                gm2 = null;
                            }
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("success", false);
                            jSONObject4.put("message", "Server ne ye call wapas le li thi; chalaya nahi gaya.");
                            gm2.d(str18, str19, null, jSONObject4);
                        } catch (Throwable unused3) {
                        }
                    }
                    c4468ga2 = this.a0;
                    if (c4468ga2 != null) {
                        this.W.q1.remove(this.c0, c4468ga2);
                    }
                    this.W.F0.decrementAndGet();
                    if (!this.b0.e) {
                        try {
                            C3937eb1.u(this.W, this.c0, enumC5996mH);
                        } catch (Throwable unused4) {
                        }
                    }
                    n42 = this.Z;
                    if (n42 != null) {
                        P42.d(n42, null);
                    }
                    return UG2.a;
                }
            }
            JSONObject jSONObject5 = (JSONObject) objV;
            N42 n43 = this.Z;
            if (n43 != null) {
                C3937eb1 c3937eb10 = this.W;
                P42 p42 = P42.a;
                P42.a(jSONObject5, n43);
                P42.d(n43, Boolean.valueOf(jSONObject5.optBoolean("success")));
                C3937eb1.E(c3937eb10, n43);
            }
            C4468ga1 c4468ga3 = this.a0;
            if (c4468ga3 != null && c4468ga3.e > 0) {
                C3937eb1 c3937eb11 = this.W;
                try {
                    C3937eb1.C(c3937eb11, this.a0, (String) c3937eb11.b.g(this.X, this.Y).O, jSONObject5);
                } catch (Throwable unused5) {
                }
            }
            String str20 = (String) this.W.b.g(this.X, this.Y).O;
            C3937eb1.u(this.W, this.c0, C3937eb1.t(this.W, str20, jSONObject5, this.b0));
            if (C3937eb1.G(this.W, jSONObject5)) {
                this.W.k1 = C4133fJ2.b.get();
            }
            C7733sl0 c7733sl0 = this.W.R;
            if (c7733sl0 != null) {
                try {
                    try {
                        int i = this.d0;
                        boolean zOptBoolean = jSONObject5.optBoolean("success");
                        Set set3 = C6800pH.e;
                        str = "TOOL ";
                        try {
                            enumC5996mH2 = enumC5996mH3;
                            try {
                                try {
                                    c7733sl0.c(i, str20, zOptBoolean, AbstractC2894ag3.b(jSONObject5.optString("_reason"), "unverified") && !C6800pH.h.contains(str20));
                                } catch (Throwable th4) {
                                    th = th4;
                                    enumC5996mH = enumC5996mH2;
                                    File file3 = AbstractC3806e6.a;
                                    String str110 = this.X;
                                    String simpleName3 = th.getClass().getSimpleName();
                                    message = th.getMessage();
                                    if (message != null) {
                                        strP0 = AbstractC5868ln2.p0(160, message);
                                    } else {
                                        strP0 = null;
                                    }
                                    AbstractC3806e6.c(str + str110 + " crashed: " + simpleName3 + ": " + strP0);
                                    C3937eb1 c3937eb12 = this.W;
                                    String str111 = this.X;
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append(str111);
                                    sb3.append(": app me internal error, tool chal nahi paaya");
                                    c3937eb12.I0 = sb3.toString();
                                    this.b0.h = this.W.I0;
                                    this.b0.e = true;
                                    C3937eb1 c3937eb13 = this.W;
                                    String str112 = this.c0;
                                    C4200fa1 c4200fa3 = this.b0;
                                    C6800pH c6800pH3 = c3937eb13.L0;
                                    String str113 = c4200fa3.a;
                                    EnumC5192jH enumC5192jHD3 = AbstractC5460kH.d(str113);
                                    EnumC5996mH enumC5996mH6 = EnumC5996mH.T;
                                    c6800pH3.b(new C5728lH(str112, str113, enumC5192jHD3, enumC5996mH6, System.currentTimeMillis(), c3937eb13.I0));
                                    C3937eb1.u(c3937eb13, str112, enumC5996mH6);
                                    if (!this.e0) {
                                        C3937eb1 c3937eb14 = this.W;
                                        String str114 = this.c0;
                                        String str115 = this.X;
                                        c4696hQ1.O = true;
                                        gm3 = c3937eb14.X;
                                        if (gm3 == null) {
                                            gm3 = null;
                                        }
                                        Set set4 = PH0.a;
                                        jSONObject = new JSONObject();
                                        jSONObject.put("success", false);
                                        jSONObject.put("message", "Ye tool abhi chal nahi paaya (app me internal error). User ko seedha bolo ki ye kaam abhi nahi ho paya; dobara try mat karo.");
                                        oh0 = c3937eb14.P;
                                        if (oh0 != null) {
                                            jSONObject.put(str2, oh0.a + " — the message above is internal and written in Hinglish; tell the user in " + oh0.a());
                                        }
                                        gm3.d(str114, str115, null, jSONObject);
                                    }
                                    c2020Tk2F.g(null);
                                    c4468ga1 = this.a0;
                                    if (c4468ga1 != null) {
                                        C3937eb1 c3937eb15 = this.W;
                                        String str116 = this.c0;
                                        String str117 = this.X;
                                        gm2 = c3937eb15.X;
                                        if (gm2 == null) {
                                            gm2 = null;
                                        }
                                        JSONObject jSONObject6 = new JSONObject();
                                        jSONObject6.put("success", false);
                                        jSONObject6.put("message", "Server ne ye call wapas le li thi; chalaya nahi gaya.");
                                        gm2.d(str116, str117, null, jSONObject6);
                                    }
                                    c4468ga2 = this.a0;
                                    if (c4468ga2 != null) {
                                        this.W.q1.remove(this.c0, c4468ga2);
                                    }
                                    this.W.F0.decrementAndGet();
                                    if (!this.b0.e) {
                                        C3937eb1.u(this.W, this.c0, enumC5996mH);
                                    }
                                    n42 = this.Z;
                                    if (n42 != null) {
                                        P42.d(n42, null);
                                    }
                                    return UG2.a;
                                }
                            } catch (CancellationException e4) {
                                e = e4;
                                throw e;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            enumC5996mH2 = enumC5996mH3;
                            enumC5996mH = enumC5996mH2;
                            File file4 = AbstractC3806e6.a;
                            String str118 = this.X;
                            String simpleName4 = th.getClass().getSimpleName();
                            message = th.getMessage();
                            if (message != null) {
                                strP0 = AbstractC5868ln2.p0(160, message);
                            } else {
                                strP0 = null;
                            }
                            AbstractC3806e6.c(str + str118 + " crashed: " + simpleName4 + ": " + strP0);
                            C3937eb1 c3937eb16 = this.W;
                            String str119 = this.X;
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(str119);
                            sb4.append(": app me internal error, tool chal nahi paaya");
                            c3937eb16.I0 = sb4.toString();
                            this.b0.h = this.W.I0;
                            this.b0.e = true;
                            C3937eb1 c3937eb17 = this.W;
                            String str1110 = this.c0;
                            C4200fa1 c4200fa4 = this.b0;
                            C6800pH c6800pH4 = c3937eb17.L0;
                            String str1111 = c4200fa4.a;
                            EnumC5192jH enumC5192jHD4 = AbstractC5460kH.d(str1111);
                            EnumC5996mH enumC5996mH7 = EnumC5996mH.T;
                            c6800pH4.b(new C5728lH(str1110, str1111, enumC5192jHD4, enumC5996mH7, System.currentTimeMillis(), c3937eb17.I0));
                            C3937eb1.u(c3937eb17, str1110, enumC5996mH7);
                            if (!this.e0) {
                                C3937eb1 c3937eb18 = this.W;
                                String str1112 = this.c0;
                                String str1113 = this.X;
                                c4696hQ1.O = true;
                                gm3 = c3937eb18.X;
                                if (gm3 == null) {
                                    gm3 = null;
                                }
                                Set set5 = PH0.a;
                                jSONObject = new JSONObject();
                                jSONObject.put("success", false);
                                jSONObject.put("message", "Ye tool abhi chal nahi paaya (app me internal error). User ko seedha bolo ki ye kaam abhi nahi ho paya; dobara try mat karo.");
                                oh0 = c3937eb18.P;
                                if (oh0 != null) {
                                    jSONObject.put(str2, oh0.a + " — the message above is internal and written in Hinglish; tell the user in " + oh0.a());
                                }
                                gm3.d(str1112, str1113, null, jSONObject);
                            }
                            c2020Tk2F.g(null);
                            c4468ga1 = this.a0;
                            if (c4468ga1 != null) {
                                C3937eb1 c3937eb19 = this.W;
                                String str1114 = this.c0;
                                String str1115 = this.X;
                                gm2 = c3937eb19.X;
                                if (gm2 == null) {
                                    gm2 = null;
                                }
                                JSONObject jSONObject7 = new JSONObject();
                                jSONObject7.put("success", false);
                                jSONObject7.put("message", "Server ne ye call wapas le li thi; chalaya nahi gaya.");
                                gm2.d(str1114, str1115, null, jSONObject7);
                            }
                            c4468ga2 = this.a0;
                            if (c4468ga2 != null) {
                                this.W.q1.remove(this.c0, c4468ga2);
                            }
                            this.W.F0.decrementAndGet();
                            if (!this.b0.e) {
                                C3937eb1.u(this.W, this.c0, enumC5996mH);
                            }
                            n42 = this.Z;
                            if (n42 != null) {
                                P42.d(n42, null);
                            }
                            return UG2.a;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        str = "TOOL ";
                    }
                } catch (CancellationException e5) {
                    e = e5;
                    enumC5996mH2 = enumC5996mH3;
                }
            } else {
                str = "TOOL ";
                enumC5996mH2 = enumC5996mH3;
            }
            boolean zOptBoolean2 = jSONObject5.optBoolean("success");
            String strOptString = jSONObject5.optString("_reason");
            String str21 = AbstractC8011tn2.o(strOptString) ? null : strOptString;
            boolean zOptBoolean3 = jSONObject5.optBoolean("_quiet", false);
            String strOptString2 = jSONObject5.optString("message");
            boolean z = PY1.b;
            C5911ly1 c5911ly1B = PY1.b(C4133fJ2.b.get());
            AbstractC3674dc0.a(jSONObject5, c5911ly1B == null || ((Boolean) c5911ly1B.P).booleanValue());
            jSONObject5.remove("_reason");
            Set set6 = PH0.a;
            OH0 oh1 = this.W.P;
            if (oh1 != null) {
                jSONObject5.put("reply_language", oh1.a + " — the message above is internal and written in Hinglish; tell the user in " + oh1.a());
            }
            if (this.e0) {
                C3937eb1.I(this.W, this.X, jSONObject5);
            } else {
                C3937eb1 c3937eb20 = this.W;
                GM2 gm4 = c3937eb20.X;
                if (gm4 == null) {
                    gm4 = null;
                }
                String str22 = this.c0;
                String str23 = this.X;
                gm4.d(str22, str23, null, jSONObject5);
                c4696hQ1.O = true;
                C3937eb1.d(this.W, this.c0, str20, this.Z);
                C3937eb1 c3937eb21 = this.W;
                try {
                    C3937eb1.p(c3937eb21, str20, this.c0, zOptBoolean2, str21, zOptBoolean3, strOptString2, c3937eb21.n1.get() != this.f0, this.g0);
                } catch (Throwable th7) {
                    th = th7;
                    enumC5996mH = enumC5996mH2;
                    File file5 = AbstractC3806e6.a;
                    String str1116 = this.X;
                    String simpleName5 = th.getClass().getSimpleName();
                    message = th.getMessage();
                    if (message != null) {
                        strP0 = AbstractC5868ln2.p0(160, message);
                    } else {
                        strP0 = null;
                    }
                    AbstractC3806e6.c(str + str1116 + " crashed: " + simpleName5 + ": " + strP0);
                    C3937eb1 c3937eb110 = this.W;
                    String str1117 = this.X;
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(str1117);
                    sb5.append(": app me internal error, tool chal nahi paaya");
                    c3937eb110.I0 = sb5.toString();
                    this.b0.h = this.W.I0;
                    this.b0.e = true;
                    C3937eb1 c3937eb111 = this.W;
                    String str1118 = this.c0;
                    C4200fa1 c4200fa5 = this.b0;
                    C6800pH c6800pH5 = c3937eb111.L0;
                    String str1119 = c4200fa5.a;
                    EnumC5192jH enumC5192jHD5 = AbstractC5460kH.d(str1119);
                    EnumC5996mH enumC5996mH8 = EnumC5996mH.T;
                    c6800pH5.b(new C5728lH(str1118, str1119, enumC5192jHD5, enumC5996mH8, System.currentTimeMillis(), c3937eb111.I0));
                    C3937eb1.u(c3937eb111, str1118, enumC5996mH8);
                    if (!this.e0) {
                        C3937eb1 c3937eb112 = this.W;
                        String str11110 = this.c0;
                        String str11111 = this.X;
                        c4696hQ1.O = true;
                        gm3 = c3937eb112.X;
                        if (gm3 == null) {
                            gm3 = null;
                        }
                        Set set7 = PH0.a;
                        jSONObject = new JSONObject();
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Ye tool abhi chal nahi paaya (app me internal error). User ko seedha bolo ki ye kaam abhi nahi ho paya; dobara try mat karo.");
                        oh0 = c3937eb112.P;
                        if (oh0 != null) {
                            jSONObject.put(str2, oh0.a + " — the message above is internal and written in Hinglish; tell the user in " + oh0.a());
                        }
                        gm3.d(str11110, str11111, null, jSONObject);
                    }
                    c2020Tk2F.g(null);
                    c4468ga1 = this.a0;
                    if (c4468ga1 != null && c4468ga1.g && !c4696hQ1.O) {
                        C3937eb1 c3937eb113 = this.W;
                        String str11112 = this.c0;
                        String str11113 = this.X;
                        gm2 = c3937eb113.X;
                        if (gm2 == null) {
                            gm2 = null;
                        }
                        JSONObject jSONObject8 = new JSONObject();
                        jSONObject8.put("success", false);
                        jSONObject8.put("message", "Server ne ye call wapas le li thi; chalaya nahi gaya.");
                        gm2.d(str11112, str11113, null, jSONObject8);
                    }
                    c4468ga2 = this.a0;
                    if (c4468ga2 != null) {
                        this.W.q1.remove(this.c0, c4468ga2);
                    }
                    this.W.F0.decrementAndGet();
                    if (!this.b0.e) {
                        C3937eb1.u(this.W, this.c0, enumC5996mH);
                    }
                    n42 = this.Z;
                    if (n42 != null && !n42.t0()) {
                    }
                    return UG2.a;
                }
            }
            c2020Tk2F.g(null);
            C4468ga1 c4468ga4 = this.a0;
            if (c4468ga4 != null && c4468ga4.g && !c4696hQ1.O) {
                C3937eb1 c3937eb22 = this.W;
                String str24 = this.c0;
                String str25 = this.X;
                try {
                    GM2 gm5 = c3937eb22.X;
                    if (gm5 == null) {
                        gm5 = null;
                    }
                    JSONObject jSONObject9 = new JSONObject();
                    jSONObject9.put("success", false);
                    jSONObject9.put("message", "Server ne ye call wapas le li thi; chalaya nahi gaya.");
                    gm5.d(str24, str25, null, jSONObject9);
                } catch (Throwable unused6) {
                }
            }
            C4468ga1 c4468ga5 = this.a0;
            if (c4468ga5 != null) {
                this.W.q1.remove(this.c0, c4468ga5);
            }
            this.W.F0.decrementAndGet();
            if (!this.b0.e) {
                try {
                    C3937eb1.u(this.W, this.c0, enumC5996mH2);
                } catch (Throwable unused7) {
                }
            }
            n42 = this.Z;
            if (n42 != null && !n42.t0()) {
                P42.d(n42, null);
            }
            return UG2.a;
        } catch (Throwable th8) {
            sd0G.g(null);
            C4468ga1 c4468ga6 = this.a0;
            if (c4468ga6 != null && c4468ga6.g && !r14.O) {
                C3937eb1 c3937eb23 = this.W;
                String str26 = this.c0;
                String str27 = this.X;
                try {
                    GM2 gm6 = c3937eb23.X;
                    if (gm6 == null) {
                        gm6 = null;
                    }
                    JSONObject jSONObject10 = new JSONObject();
                    jSONObject10.put("success", false);
                    jSONObject10.put("message", "Server ne ye call wapas le li thi; chalaya nahi gaya.");
                    gm6.d(str26, str27, null, jSONObject10);
                } catch (Throwable unused8) {
                }
            }
            C4468ga1 c4468ga7 = this.a0;
            if (c4468ga7 != null) {
                this.W.q1.remove(this.c0, c4468ga7);
            }
            this.W.F0.decrementAndGet();
            if (!this.b0.e) {
                try {
                    C3937eb1.u(this.W, this.c0, r3);
                } catch (Throwable unused9) {
                }
            }
            N42 n44 = this.Z;
            if (n44 == null || n44.t0()) {
                throw th8;
            }
            P42.d(n44, null);
            throw th8;
        }
    }
}
