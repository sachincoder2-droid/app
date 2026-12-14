package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class O0 extends M0 {
    public static O0 e;
    public GA2 c;
    public C6477o42 d;

    @Override // defpackage.M0
    public final int[] a(int i) {
        int iC;
        String str = (String) this.a;
        if (str == null) {
            str = null;
        }
        if (str.length() <= 0) {
            return null;
        }
        String str2 = (String) this.a;
        if (str2 == null) {
            str2 = null;
        }
        if (i >= str2.length()) {
            return null;
        }
        try {
            C6477o42 c6477o42 = this.d;
            if (c6477o42 == null) {
                c6477o42 = null;
            }
            int iRound = Math.round(c6477o42.e().d());
            if (i <= 0) {
                i = 0;
            }
            GA2 ga2 = this.c;
            if (ga2 == null) {
                ga2 = null;
            }
            int iF = ga2.f(i);
            GA2 ga3 = this.c;
            if (ga3 == null) {
                ga3 = null;
            }
            float fD = ga3.b.d(iF) + iRound;
            GA2 ga4 = this.c;
            GA2 ga5 = ga4 == null ? null : ga4;
            if (ga4 == null) {
                ga4 = null;
            }
            if (fD < ga5.b.d(ga4.b.f - 1)) {
                GA2 ga6 = this.c;
                iC = (ga6 != null ? ga6 : null).b.c(fD);
            } else {
                GA2 ga7 = this.c;
                iC = (ga7 != null ? ga7 : null).b.f;
            }
            return b(i, d(iC - 1, EnumC6050mU1.O) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // defpackage.M0
    public final int[] c(int i) {
        int iC;
        String str = (String) this.a;
        if (str == null) {
            str = null;
        }
        if (str.length() <= 0 || i <= 0) {
            return null;
        }
        try {
            C6477o42 c6477o42 = this.d;
            if (c6477o42 == null) {
                c6477o42 = null;
            }
            int iRound = Math.round(c6477o42.e().d());
            String str2 = (String) this.a;
            if (str2 == null) {
                str2 = null;
            }
            int length = str2.length();
            if (length <= i) {
                i = length;
            }
            GA2 ga2 = this.c;
            if (ga2 == null) {
                ga2 = null;
            }
            int iF = ga2.f(i);
            GA2 ga3 = this.c;
            if (ga3 == null) {
                ga3 = null;
            }
            float fD = ga3.b.d(iF) - iRound;
            if (fD > 0.0f) {
                GA2 ga4 = this.c;
                if (ga4 == null) {
                    ga4 = null;
                }
                iC = ga4.b.c(fD);
            } else {
                iC = 0;
            }
            String str3 = (String) this.a;
            if (i == (str3 != null ? str3 : null).length() && iC < iF) {
                iC++;
            }
            return b(d(iC, EnumC6050mU1.P), i);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final int d(int i, EnumC6050mU1 enumC6050mU1) {
        GA2 ga2 = this.c;
        if (ga2 == null) {
            ga2 = null;
        }
        int i2 = ga2.i(i);
        GA2 ga3 = this.c;
        if (ga3 == null) {
            ga3 = null;
        }
        if (enumC6050mU1 != ga3.j(i2)) {
            GA2 ga4 = this.c;
            return (ga4 != null ? ga4 : null).i(i);
        }
        GA2 ga5 = this.c;
        return (ga5 != null ? ga5 : null).e(i, false) - 1;
    }
}
