package defpackage;

import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class B7 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ C4696hQ1 P;
    public final /* synthetic */ SD0 Q;
    public final /* synthetic */ F6 R;
    public final /* synthetic */ H7 S;
    public final /* synthetic */ long T;
    public final /* synthetic */ C5230jQ1 U;
    public final /* synthetic */ C4696hQ1 V;
    public final /* synthetic */ C5230jQ1 W;
    public final /* synthetic */ C4696hQ1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B7(C4696hQ1 c4696hQ1, C2020Tk2 c2020Tk2, F6 f6, H7 h7, long j, C5230jQ1 c5230jQ1, C4696hQ1 c4696hQ2, C5230jQ1 c5230jQ2, C4696hQ1 c4696hQ3) {
        super(1);
        this.P = c4696hQ1;
        this.Q = c2020Tk2;
        this.R = f6;
        this.S = h7;
        this.T = j;
        this.U = c5230jQ1;
        this.V = c4696hQ2;
        this.W = c5230jQ2;
        this.X = c4696hQ3;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        boolean z;
        String string = (String) obj;
        C4696hQ1 c4696hQ1 = this.P;
        if (c4696hQ1.O) {
            c4696hQ1.O = false;
            this.Q.g(null);
            if (this.R.v == 0) {
                this.R.v = System.currentTimeMillis();
            }
            this.S.r.k("AGENTIC first-text ms=" + (System.currentTimeMillis() - this.T) + " round=" + this.U.O);
        }
        int i = 3;
        if (!this.V.O) {
            C5230jQ1 c5230jQ1 = this.W;
            int i2 = c5230jQ1.O;
            boolean z2 = this.S.m;
            int iCharCount = 0;
            int i3 = 0;
            while (iCharCount < string.length()) {
                int iCodePointAt = string.codePointAt(iCharCount);
                iCharCount += Character.charCount(iCodePointAt);
                if (AbstractC7986th3.b(iCodePointAt, z2)) {
                    i3++;
                }
            }
            c5230jQ1.O = i3 + i2;
            if (this.W.O >= 3) {
                return Boolean.FALSE;
            }
        }
        this.R.t.append(string);
        C8627w6 c8627w6 = this.R.d;
        synchronized (c8627w6) {
            z = c8627w6.c == null;
        }
        if (z) {
            Set set = AbstractC4779hj.a;
            String string2 = this.R.t.toString();
            String string3 = AbstractC5868ln2.s0(this.S.F).toString();
            Locale locale = Locale.ROOT;
            String lowerCase = string3.toLowerCase(locale);
            if (lowerCase.length() != 0) {
                String lowerCase2 = AbstractC5868ln2.w0(string2).toString().toLowerCase(locale);
                while (lowerCase2.length() != 0) {
                    if (!AbstractC8011tn2.u(lowerCase2, lowerCase, false)) {
                        if (!AbstractC8011tn2.u(lowerCase, lowerCase2, false)) {
                            if (lowerCase2.charAt(0) == '[') {
                                int iK = AbstractC5868ln2.K(lowerCase2, ']', 0, false, 6);
                                if (iK < 0) {
                                    if (lowerCase2.length() <= 24) {
                                        break;
                                    }
                                    break;
                                }
                                if (iK <= 24) {
                                    lowerCase2 = AbstractC5868ln2.w0(lowerCase2.substring(iK + 1)).toString();
                                }
                            }
                            i = 2;
                            break;
                        }
                        break;
                    }
                    i = 1;
                    break;
                }
            }
            i = 2;
            break;
            int iC = AbstractC0094Ax.C(i);
            if (iC == 0) {
                this.X.O = true;
                return Boolean.FALSE;
            }
            if (iC == 1) {
                this.R.d.a(true);
                H7 h7 = this.S;
                F6 f6 = this.R;
                h7.getClass();
                if (f6.j > 0) {
                    synchronized (h7.C) {
                        h7.P = false;
                        h7.Q = 0L;
                    }
                }
                if (this.R.g) {
                    this.S.r.k("ATTEND reply mark=speaks round=" + this.U.O);
                }
                string = this.R.t.toString();
            } else if (iC == 2) {
                return Boolean.TRUE;
            }
        }
        C2881ae0 c2881ae0 = this.R.F;
        if (c2881ae0 != null) {
            if (string.length() == 0) {
                string = "";
            } else {
                StringBuilder sb = (StringBuilder) c2881ae0.d;
                sb.append(string);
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
        }
        if (string.length() == 0) {
            return Boolean.TRUE;
        }
        H7 h8 = this.S;
        F6 f7 = this.R;
        h8.getClass();
        H7.F0(f7, string);
        if (!this.R.s) {
            SJ1 sj1 = this.R.G;
            F6 f8 = this.R;
            synchronized (sj1) {
                try {
                    if (!sj1.c) {
                        if (sj1.b) {
                            sj1.d.append(string);
                        } else {
                            f8.a.c(string);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Boolean.TRUE;
    }
}
