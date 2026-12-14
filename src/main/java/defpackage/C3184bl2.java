package defpackage;

import java.io.File;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: bl2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3184bl2 implements InterfaceC7594sE2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C3184bl2(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    private final void k(String str) {
    }

    private final void l(long j) {
    }

    private final void m() {
    }

    private final void n(int i, String str) {
    }

    private final void o() {
    }

    private final void p() {
    }

    @Override // defpackage.InterfaceC7594sE2
    public final void a() {
        switch (this.a) {
            case 0:
                break;
            default:
                ((C7326rE2) this.b).H = 0L;
                ((C7326rE2) this.b).I = 0;
                ((C7326rE2) this.b).X = false;
                break;
        }
    }

    @Override // defpackage.InterfaceC7594sE2
    public final void b() {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                long j = ((C7326rE2) this.b).W;
                if (j == 0) {
                    return;
                }
                C7326rE2 c7326rE2 = (C7326rE2) this.b;
                synchronized (c7326rE2.K) {
                    z = c7326rE2.K.length() == 0;
                }
                C7326rE2 c7326rE3 = (C7326rE2) this.b;
                C7326rE2.n(c7326rE3, ((Number) c7326rE3.h.a()).longValue(), j, z);
                return;
        }
    }

    @Override // defpackage.InterfaceC7594sE2
    public final void c(int i, String str) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                C7326rE2 c7326rE2 = (C7326rE2) this.b;
                if (c7326rE2.F || c7326rE2.s()) {
                    return;
                }
                String string = AbstractC5868ln2.s0(str).toString();
                if (string.length() == 0) {
                    return;
                }
                c7326rE2.g0 = i;
                C7131qW2 c7131qW2 = c7326rE2.s;
                if (c7131qW2 != null && !((Boolean) c7326rE2.c.a()).booleanValue()) {
                    synchronized (c7326rE2.K) {
                        z = !string.equals(c7326rE2.b0);
                        if (z) {
                            c7326rE2.b0 = string;
                        }
                        break;
                    }
                    if (z) {
                        c7326rE2.c0 = 0L;
                        c7131qW2.s(c7326rE2.a0, string);
                    }
                }
                HF2 hf2 = (HF2) c7326rE2.v.a();
                if (hf2.a && c7326rE2.u.a()) {
                    c7326rE2.u.f((List) c7326rE2.t.a(), string, new C7259r01(hf2, c7326rE2, i, string));
                    return;
                }
                InterfaceC0139Bi0 interfaceC0139Bi0 = c7326rE2.g;
                int length = string.length();
                String str2 = c7326rE2.u.a() ? "off" : "none";
                StringBuilder sbK = AbstractC1329Mu.k(i, length, "EARS quiet id=", " chars=", " model=");
                sbK.append(str2);
                interfaceC0139Bi0.k(sbK.toString());
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:8:0x0024, B:10:0x002c, B:12:0x0032, B:17:0x0044, B:19:0x0058, B:20:0x005b), top: B:42:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0058 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:8:0x0024, B:10:0x002c, B:12:0x0032, B:17:0x0044, B:19:0x0058, B:20:0x005b), top: B:42:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x005b A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:8:0x0024, B:10:0x002c, B:12:0x0032, B:17:0x0044, B:19:0x0058, B:20:0x005b), top: B:42:0x0024 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x005b, please report this as an issue */
    @Override // defpackage.InterfaceC7594sE2
    public final void d(String str) {
        String str2;
        switch (this.a) {
            case 0:
                if (!AbstractC8011tn2.o(str)) {
                    ((C4522gl2) this.b).i.a();
                    return;
                }
                return;
            default:
                long jLongValue = ((Number) ((C7326rE2) this.b).h.a()).longValue();
                if (!AbstractC8011tn2.o(str)) {
                    C7326rE2 c7326rE2 = (C7326rE2) this.b;
                    synchronized (c7326rE2.K) {
                        try {
                            if (c7326rE2.d0.length() <= 0 || !C7326rE2.p(c7326rE2, jLongValue)) {
                                c7326rE2.Y = AbstractC5868ln2.s0(str).toString();
                                c7326rE2.Z = jLongValue;
                                if (c7326rE2.K.length() == 0) {
                                    str2 = c7326rE2.Y;
                                } else {
                                    StringBuilder sb = c7326rE2.K;
                                    str2 = ((Object) sb) + " " + c7326rE2.Y;
                                }
                            } else {
                                Set set = AbstractC9206yF2.a;
                                if (AbstractC9206yF2.c(c7326rE2.d0, str).length() == 0) {
                                    str2 = null;
                                } else {
                                    c7326rE2.Y = AbstractC5868ln2.s0(str).toString();
                                    c7326rE2.Z = jLongValue;
                                    if (c7326rE2.K.length() == 0) {
                                        str2 = c7326rE2.Y;
                                    } else {
                                        StringBuilder sb2 = c7326rE2.K;
                                        str2 = ((Object) sb2) + " " + c7326rE2.Y;
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (str2 == null) {
                        return;
                    }
                    ((C7326rE2) this.b).V = jLongValue;
                    if (((C7326rE2) this.b).s()) {
                        C7326rE2.o((C7326rE2) this.b, str2);
                    }
                    C7326rE2 c7326rE3 = (C7326rE2) this.b;
                    if (c7326rE3.s != null) {
                        c7326rE3.x(jLongValue);
                    }
                }
                ((C7326rE2) this.b).M = jLongValue;
                if (((C7326rE2) this.b).J || !((Boolean) ((C7326rE2) this.b).c.a()).booleanValue()) {
                    return;
                }
                ((C7326rE2) this.b).J = true;
                ((C7326rE2) this.b).b.k();
                return;
        }
    }

    @Override // defpackage.InterfaceC7594sE2
    public final void e() {
        switch (this.a) {
            case 0:
                break;
            default:
                ((C7326rE2) this.b).h0 = 0;
                ((C7326rE2) this.b).z();
                break;
        }
    }

    @Override // defpackage.InterfaceC7594sE2
    public final C7862tE2 f() {
        Object nu1;
        boolean z;
        switch (this.a) {
            case 0:
                return null;
            default:
                long j = ((C7326rE2) this.b).G;
                try {
                    nu1 = Long.valueOf(((Number) ((C7326rE2) this.b).z.a()).longValue());
                    break;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (nu1 instanceof NU1) {
                    nu1 = 0L;
                }
                long jMax = Math.max(j, ((Number) nu1).longValue());
                boolean zBooleanValue = ((Boolean) ((C7326rE2) this.b).c.a()).booleanValue();
                long jLongValue = jMax == 0 ? -1L : ((Number) ((C7326rE2) this.b).h.a()).longValue() - jMax;
                C7326rE2 c7326rE2 = (C7326rE2) this.b;
                synchronized (c7326rE2.K) {
                    z = c7326rE2.K.length() > 0;
                }
                return new C7862tE2(jLongValue, zBooleanValue, z);
        }
    }

    @Override // defpackage.InterfaceC7594sE2
    public final void g(long j) {
        switch (this.a) {
            case 0:
                break;
            default:
                C7326rE2 c7326rE2 = (C7326rE2) this.b;
                c7326rE2.i0 = ((Number) c7326rE2.h.a()).longValue();
                ((C7326rE2) this.b).j0 = j;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0078 A[PHI: r12
  0x0078: PHI (r12v4 java.lang.String) = (r12v2 java.lang.String), (r12v2 java.lang.String), (r12v40 java.lang.String) binds: [B:10:0x0035, B:12:0x0045, B:22:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.InterfaceC7594sE2
    public final void h(String str) {
        String string;
        String str2;
        switch (this.a) {
            case 0:
                if (!AbstractC8011tn2.o(str)) {
                    ((C4522gl2) this.b).k.s(str);
                    return;
                }
                return;
            default:
                String string2 = AbstractC5868ln2.s0(str).toString();
                if (string2.length() == 0) {
                    return;
                }
                long jLongValue = ((Number) ((C7326rE2) this.b).h.a()).longValue();
                C7326rE2 c7326rE2 = (C7326rE2) this.b;
                synchronized (c7326rE2.K) {
                    try {
                        string = null;
                        if (c7326rE2.d0.length() > 0) {
                            String str3 = c7326rE2.d0;
                            long j = jLongValue - c7326rE2.e0;
                            boolean zP = C7326rE2.p(c7326rE2, jLongValue);
                            c7326rE2.d0 = "";
                            if (zP) {
                                String strC = AbstractC9206yF2.c(str3, string2);
                                if (AbstractC2894ag3.b(strC, string2)) {
                                    string2 = strC;
                                    str2 = null;
                                } else {
                                    str2 = "EARS late final " + (strC.length() == 0 ? "dropped" : "trimmed") + " after_send_ms=" + j;
                                    string2 = strC;
                                }
                            } else {
                                str2 = null;
                            }
                        } else {
                            str2 = null;
                        }
                        if (string2.length() != 0) {
                            if (c7326rE2.K.length() == 0) {
                                c7326rE2.N = jLongValue;
                            }
                            if (c7326rE2.K.length() > 0) {
                                c7326rE2.K.append(' ');
                            }
                            c7326rE2.K.append(string2);
                            c7326rE2.Y = "";
                            string = c7326rE2.K.toString();
                            break;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (str2 != null) {
                    ((C7326rE2) this.b).g.k(str2);
                }
                if (string == null) {
                    return;
                }
                ((C7326rE2) this.b).L = jLongValue;
                ((C7326rE2) this.b).V = jLongValue;
                if (((C7326rE2) this.b).s()) {
                    C7326rE2.o((C7326rE2) this.b, string);
                    long j2 = ((C7326rE2) this.b).W;
                    if (j2 != 0) {
                        InterfaceC8130uE2 interfaceC8130uE2 = ((C7326rE2) this.b).C;
                        if (interfaceC8130uE2 == null || !interfaceC8130uE2.e()) {
                            C7326rE2.n((C7326rE2) this.b, jLongValue, j2, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                int i = ((C7326rE2) this.b).h0;
                if (i == 0 || i != ((C7326rE2) this.b).g0) {
                    return;
                }
                C7326rE2 c7326rE3 = (C7326rE2) this.b;
                C6255nE2 c6255nE2 = (C6255nE2) AbstractC6552oM.L(c7326rE3.E, c7326rE3.i);
                if (c6255nE2 == null || !c6255nE2.c) {
                    return;
                }
                ((C7326rE2) this.b).u("early", false);
                return;
        }
    }

    @Override // defpackage.InterfaceC7594sE2
    public final void i(String str) {
        switch (this.a) {
            case 0:
                break;
            default:
                if (!((C7326rE2) this.b).F && AbstractC8011tn2.u(str, "[", false)) {
                    ((C7326rE2) this.b).g.k("EARS app note chars=" + str.length());
                    ((C7326rE2) this.b).a.i(str);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.InterfaceC7594sE2
    public final void j(int i, String str) {
        switch (this.a) {
            case 0:
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("EARS lost (" + AbstractC7055qD2.t(i) + ") " + str);
                C4522gl2 c4522gl2 = (C4522gl2) this.b;
                synchronized (c4522gl2) {
                    if (c4522gl2.g) {
                        return;
                    }
                    c4522gl2.d++;
                    c4522gl2.b();
                    c4522gl2.d();
                    return;
                }
            default:
                if (((C7326rE2) this.b).H == 0) {
                    C7326rE2 c7326rE2 = (C7326rE2) this.b;
                    c7326rE2.H = ((Number) c7326rE2.h.a()).longValue();
                }
                ((C7326rE2) this.b).s0 = i;
                int iC = AbstractC0094Ax.C(i);
                if (iC != 0) {
                    if (iC == 1) {
                        C7326rE2.q((C7326rE2) this.b, str, false);
                        return;
                    } else if (iC == 2) {
                        C7326rE2.q((C7326rE2) this.b, str, true);
                        return;
                    } else {
                        if (iC != 3) {
                            return;
                        }
                        C7326rE2.q((C7326rE2) this.b, str, false);
                        return;
                    }
                }
                if (((C7326rE2) this.b).I >= 2) {
                    C7326rE2.q((C7326rE2) this.b, str, false);
                    return;
                }
                ((C7326rE2) this.b).I++;
                C7326rE2 c7326rE3 = (C7326rE2) this.b;
                c7326rE3.g.k("STT reconnect " + c7326rE3.I + "/2 after " + str);
                InterfaceC8130uE2 interfaceC8130uE2 = ((C7326rE2) this.b).C;
                if (interfaceC8130uE2 != null) {
                    interfaceC8130uE2.c();
                    return;
                }
                return;
        }
    }
}
