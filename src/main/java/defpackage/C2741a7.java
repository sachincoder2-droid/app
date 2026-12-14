package defpackage;

import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import org.json.JSONArray;

/* JADX INFO: renamed from: a7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2741a7 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ H7 U;
    public final /* synthetic */ C8359v6 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2741a7(H7 h7, C8359v6 c8359v6, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = h7;
        this.V = c8359v6;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2741a7) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2741a7 c2741a7 = new C2741a7(this.U, this.V, interfaceC4174fU);
        c2741a7.T = obj;
        return c2741a7;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0205 A[Catch: all -> 0x0208, TRY_LEAVE, TryCatch #3 {, blocks: (B:100:0x0201, B:102:0x0205), top: B:119:0x0201 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0211  */
    /* JADX WARN: Code duplicated, block: B:110:0x0214  */
    /* JADX WARN: Code duplicated, block: B:115:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0201 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0069  */
    /* JADX WARN: Code duplicated, block: B:33:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x0137  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r8v0, types: [X7] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        ?? r8;
        String str;
        H7 h7;
        Object obj2;
        C8359v6 c8359v6;
        JSONArray jSONArrayG;
        H7 h8;
        Object obj3;
        C8359v6 c8359v7;
        String str2;
        S7 s7J;
        ?? r3;
        Object objA;
        Object objJ;
        XU xu = XU.O;
        ?? r4 = this.S;
        try {
            if (r4 != 0) {
                if (r4 == 1) {
                    Gg3.i(obj);
                    objA = obj;
                } else {
                    if (r4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    X7 x7 = (X7) this.T;
                    Gg3.i(obj);
                    objJ = obj;
                    r4 = x7;
                }
                nu1 = (String) objJ;
                r3 = r4;
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                str = (String) nu1;
                r8 = r3;
                this.V.k = str;
                this.V.n = true;
                String str3 = (String) this.U.u.a();
                h7 = this.U;
                obj2 = h7.C;
                c8359v6 = this.V;
                synchronized (obj2) {
                    if (r8 == 0) {
                        try {
                            if (h7.Y == c8359v6 || h7.t0 || c8359v6.f.a.get() == 2) {
                                jSONArrayG = null;
                            } else {
                                ArrayList arrayList = new ArrayList(h7.H);
                                String string = AbstractC5868ln2.s0(h7.c0.toString()).toString();
                                if (string.length() > 0) {
                                    arrayList.add(h7.b.a("meanwhile", new C5911ly1("said", string)));
                                }
                                String strQ = AbstractC6552oM.Q(AbstractC0450Ei.A(new String[]{h7.e0(c8359v6.a, true, false), null, h7.K0(c8359v6.a, false)}), "\n\n", null, null, null, 62);
                                if (strQ.length() == 0) {
                                    strQ = null;
                                }
                                c8359v6.j = strQ;
                                c8359v6.k = str;
                                String strQ2 = AbstractC6552oM.Q(AbstractC0450Ei.A(new String[]{c8359v6.j, str, str3}), "\n\n", null, null, null, 62);
                                jSONArrayG = h7.D.g(arrayList, c8359v6.a, H7.U(h7), h7.o, strQ2.length() == 0 ? null : strQ2);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    } else {
                        jSONArrayG = null;
                    }
                }
                if (r8 != 0 || jSONArrayG == null) {
                    h8 = this.U;
                    obj3 = h8.C;
                    c8359v7 = this.V;
                    synchronized (obj3) {
                        if (h8.Y == c8359v7) {
                            h8.Y = null;
                        }
                    }
                    H7 h9 = this.U;
                    C8359v6 c8359v8 = this.V;
                    if (r8 == 0) {
                        str2 = "error";
                    } else {
                        str2 = "late";
                    }
                    h9.f0(c8359v8, str2, "");
                    return UG2.a;
                }
                this.V.g = r8.b;
                this.V.h = System.currentTimeMillis();
                this.V.i = str3;
                this.V.o = jSONArrayG;
                try {
                    try {
                        JSONArray jSONArrayD = this.U.R.d();
                        C8359v6 c8359v9 = this.V;
                        s7J = X7.j(r8, jSONArrayG, jSONArrayD, (InterfaceC4950iN) c8359v9.d, 0, true, new X6(c8359v9, 1), new X6(c8359v9, 2), 8);
                        this.V.d.g(null);
                    } catch (CancellationException e) {
                        throw e;
                    } catch (Throwable th2) {
                        Q7 q7 = new Q7(EnumC6297nP0.X, "exception: ".concat(th2.getClass().getSimpleName()), null, 0, null, null, 60);
                        this.V.d.g(null);
                        s7J = q7;
                    }
                    if ((s7J instanceof Q7) && this.V.f.a.get() == 0) {
                        H7 h10 = this.U;
                        Object obj4 = h10.C;
                        C8359v6 c8359v10 = this.V;
                        synchronized (obj4) {
                            if (h10.Y == c8359v10) {
                                h10.Y = null;
                            }
                        }
                        Q7 q8 = (Q7) s7J;
                        this.U.f0(this.V, q8.a == EnumC6297nP0.f0 ? "busy" : "error", q8.b);
                    }
                    this.V.f.e.j0(s7J);
                    return UG2.a;
                } catch (Throwable th3) {
                    this.V.d.g(null);
                    throw th3;
                }
            }
            Gg3.i(obj);
            WU wu = (WU) this.T;
            C4815hs c4815hs = this.U.a;
            this.T = wu;
            this.S = 1;
            objA = c4815hs.a(this);
            if (objA == xu) {
                return xu;
            }
            X7 x8 = (X7) objA;
            InterfaceC0555Fi0 interfaceC0555Fi0 = this.U.v;
            if (interfaceC0555Fi0 != null) {
                String str4 = this.V.a;
                this.T = x8;
                this.S = 2;
                objJ = interfaceC0555Fi0.j(str4, this);
                r4 = x8;
                if (objJ == xu) {
                    return xu;
                }
                nu1 = (String) objJ;
                r3 = r4;
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                str = (String) nu1;
                r8 = r3;
            } else {
                r8 = x8;
                str = null;
            }
        } catch (Throwable th4) {
            nu1 = new NU1(th4);
            r3 = r4;
        }
        this.V.k = str;
        this.V.n = true;
        String str5 = (String) this.U.u.a();
        h7 = this.U;
        obj2 = h7.C;
        c8359v6 = this.V;
        synchronized (obj2) {
            if (r8 == 0) {
                jSONArrayG = null;
            } else if (h7.Y == c8359v6) {
                jSONArrayG = null;
            } else {
                jSONArrayG = null;
            }
            if (r8 != 0) {
            }
            h8 = this.U;
            obj3 = h8.C;
            c8359v7 = this.V;
            synchronized (obj3) {
                if (h8.Y == c8359v7) {
                    h8.Y = null;
                }
                H7 h11 = this.U;
                C8359v6 c8359v11 = this.V;
                if (r8 == 0) {
                    str2 = "error";
                } else {
                    str2 = "late";
                }
                h11.f0(c8359v11, str2, "");
                return UG2.a;
            }
        }
    }
}
