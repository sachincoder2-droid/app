package defpackage;

import java.text.BreakIterator;

/* JADX INFO: loaded from: classes.dex */
public final class N0 extends M0 {
    public static N0 e;
    public static N0 f;
    public static N0 g;
    public final /* synthetic */ int c;
    public Object d;

    @Override // defpackage.M0
    public final int[] a(int i) {
        int iF;
        switch (this.c) {
            case 0:
                String str = (String) this.a;
                if (str == null) {
                    str = null;
                }
                int length = str.length();
                if (length <= 0 || i >= length) {
                    return null;
                }
                if (i < 0) {
                    i = 0;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.d;
                    if (breakIterator == null) {
                        breakIterator = null;
                    }
                    if (breakIterator.isBoundary(i)) {
                        BreakIterator breakIterator2 = (BreakIterator) this.d;
                        if (breakIterator2 == null) {
                            breakIterator2 = null;
                        }
                        int iFollowing = breakIterator2.following(i);
                        if (iFollowing == -1) {
                            return null;
                        }
                        return b(i, iFollowing);
                    }
                    BreakIterator breakIterator3 = (BreakIterator) this.d;
                    if (breakIterator3 == null) {
                        breakIterator3 = null;
                    }
                    i = breakIterator3.following(i);
                } while (i != -1);
                return null;
            case 1:
                String str2 = (String) this.a;
                if (str2 == null) {
                    str2 = null;
                }
                if (str2.length() <= 0) {
                    return null;
                }
                String str3 = (String) this.a;
                if (str3 == null) {
                    str3 = null;
                }
                if (i >= str3.length()) {
                    return null;
                }
                if (i < 0) {
                    i = 0;
                }
                while (!g(i) && (!g(i) || (i != 0 && g(i - 1)))) {
                    BreakIterator breakIterator4 = (BreakIterator) this.d;
                    if (breakIterator4 == null) {
                        breakIterator4 = null;
                    }
                    i = breakIterator4.following(i);
                    if (i == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = (BreakIterator) this.d;
                if (breakIterator5 == null) {
                    breakIterator5 = null;
                }
                int iFollowing2 = breakIterator5.following(i);
                if (iFollowing2 == -1 || !f(iFollowing2)) {
                    return null;
                }
                return b(i, iFollowing2);
            default:
                String str4 = (String) this.a;
                if (str4 == null) {
                    str4 = null;
                }
                if (str4.length() <= 0) {
                    return null;
                }
                String str5 = (String) this.a;
                if (str5 == null) {
                    str5 = null;
                }
                if (i >= str5.length()) {
                    return null;
                }
                EnumC6050mU1 enumC6050mU1 = EnumC6050mU1.P;
                if (i < 0) {
                    GA2 ga2 = (GA2) this.d;
                    if (ga2 == null) {
                        ga2 = null;
                    }
                    iF = ga2.f(0);
                } else {
                    GA2 ga3 = (GA2) this.d;
                    if (ga3 == null) {
                        ga3 = null;
                    }
                    int iF2 = ga3.f(i);
                    iF = d(iF2, enumC6050mU1) == i ? iF2 : iF2 + 1;
                }
                GA2 ga4 = (GA2) this.d;
                if (ga4 == null) {
                    ga4 = null;
                }
                if (iF >= ga4.b.f) {
                    return null;
                }
                return b(d(iF, enumC6050mU1), d(iF, EnumC6050mU1.O) + 1);
        }
    }

    @Override // defpackage.M0
    public final int[] c(int i) {
        int iF;
        switch (this.c) {
            case 0:
                String str = (String) this.a;
                if (str == null) {
                    str = null;
                }
                int length = str.length();
                if (length <= 0 || i <= 0) {
                    return null;
                }
                if (i > length) {
                    i = length;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.d;
                    if (breakIterator == null) {
                        breakIterator = null;
                    }
                    if (breakIterator.isBoundary(i)) {
                        BreakIterator breakIterator2 = (BreakIterator) this.d;
                        if (breakIterator2 == null) {
                            breakIterator2 = null;
                        }
                        int iPreceding = breakIterator2.preceding(i);
                        if (iPreceding == -1) {
                            return null;
                        }
                        return b(iPreceding, i);
                    }
                    BreakIterator breakIterator3 = (BreakIterator) this.d;
                    if (breakIterator3 == null) {
                        breakIterator3 = null;
                    }
                    i = breakIterator3.preceding(i);
                } while (i != -1);
                return null;
            case 1:
                String str2 = (String) this.a;
                if (str2 == null) {
                    str2 = null;
                }
                int length2 = str2.length();
                if (length2 <= 0 || i <= 0) {
                    return null;
                }
                if (i > length2) {
                    i = length2;
                }
                while (i > 0 && !g(i - 1) && !f(i)) {
                    BreakIterator breakIterator4 = (BreakIterator) this.d;
                    if (breakIterator4 == null) {
                        breakIterator4 = null;
                    }
                    i = breakIterator4.preceding(i);
                    if (i == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = (BreakIterator) this.d;
                if (breakIterator5 == null) {
                    breakIterator5 = null;
                }
                int iPreceding2 = breakIterator5.preceding(i);
                if (iPreceding2 == -1 || !g(iPreceding2)) {
                    return null;
                }
                if (iPreceding2 == 0 || !g(iPreceding2 - 1)) {
                    return b(iPreceding2, i);
                }
                return null;
            default:
                String str3 = (String) this.a;
                if (str3 == null) {
                    str3 = null;
                }
                if (str3.length() <= 0 || i <= 0) {
                    return null;
                }
                String str4 = (String) this.a;
                if (str4 == null) {
                    str4 = null;
                }
                int length3 = str4.length();
                EnumC6050mU1 enumC6050mU1 = EnumC6050mU1.O;
                if (i > length3) {
                    GA2 ga2 = (GA2) this.d;
                    if (ga2 == null) {
                        ga2 = null;
                    }
                    String str5 = (String) this.a;
                    if (str5 == null) {
                        str5 = null;
                    }
                    iF = ga2.f(str5.length());
                } else {
                    GA2 ga3 = (GA2) this.d;
                    if (ga3 == null) {
                        ga3 = null;
                    }
                    int iF2 = ga3.f(i);
                    iF = d(iF2, enumC6050mU1) + 1 == i ? iF2 : iF2 - 1;
                }
                if (iF < 0) {
                    return null;
                }
                return b(d(iF, EnumC6050mU1.P), d(iF, enumC6050mU1) + 1);
        }
    }

    public int d(int i, EnumC6050mU1 enumC6050mU1) {
        GA2 ga2 = (GA2) this.d;
        if (ga2 == null) {
            ga2 = null;
        }
        int i2 = ga2.i(i);
        GA2 ga3 = (GA2) this.d;
        if (ga3 == null) {
            ga3 = null;
        }
        if (enumC6050mU1 != ga3.j(i2)) {
            GA2 ga4 = (GA2) this.d;
            return (ga4 != null ? ga4 : null).i(i);
        }
        GA2 ga5 = (GA2) this.d;
        return (ga5 != null ? ga5 : null).e(i, false) - 1;
    }

    public void e(String str) {
        switch (this.c) {
            case 0:
                this.a = str;
                BreakIterator breakIterator = (BreakIterator) this.d;
                if (breakIterator == null) {
                    breakIterator = null;
                }
                breakIterator.setText(str);
                break;
            default:
                this.a = str;
                BreakIterator breakIterator2 = (BreakIterator) this.d;
                if (breakIterator2 == null) {
                    breakIterator2 = null;
                }
                breakIterator2.setText(str);
                break;
        }
    }

    public boolean f(int i) {
        if (i > 0 && g(i - 1)) {
            String str = (String) this.a;
            if (str == null) {
                str = null;
            }
            if (i == str.length() || !g(i)) {
                return true;
            }
        }
        return false;
    }

    public boolean g(int i) {
        if (i < 0) {
            return false;
        }
        String str = (String) this.a;
        if (str == null) {
            str = null;
        }
        if (i >= str.length()) {
            return false;
        }
        String str2 = (String) this.a;
        return Character.isLetterOrDigit((str2 != null ? str2 : null).codePointAt(i));
    }
}
