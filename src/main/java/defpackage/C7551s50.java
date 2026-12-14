package defpackage;

import android.content.Context;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: s50, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7551s50 implements InterfaceC6480o50, InterfaceC2319Wh1 {
    public final Context O;

    public C7551s50(Context context, int i) {
        switch (i) {
            case 1:
                this.O = context;
                break;
            case 2:
                this.O = context.getApplicationContext();
                break;
            default:
                this.O = context.getApplicationContext();
                break;
        }
    }

    public static final C2459Xq1 b(C7551s50 c7551s50, InterfaceC2043Tq1 interfaceC2043Tq1) {
        c7551s50.getClass();
        return new C2459Xq1(interfaceC2043Tq1.a().c, interfaceC2043Tq1.b());
    }

    @Override // defpackage.InterfaceC6480o50
    public void a(AbstractC7291r63 abstractC7291r63) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new GQ("EmojiCompatInitializer", 0));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new RunnableC3524d3(this, abstractC7291r63, threadPoolExecutor, 8));
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:5:0x0011  */
    public InterfaceC2355Wq1 c() {
        Object nu1;
        Object nu2;
        Object nu3;
        Object nu4;
        boolean z;
        Object nu5;
        String strG;
        String str;
        A12 a12;
        boolean z2 = true;
        try {
            C4545gr1 c4545gr1 = C4545gr1.a;
            if (C4545gr1.c(this.O).length() != 0) {
                if (!C4545gr1.b) {
                    C4545gr1.h(this.O);
                }
                C0908Is1 c0908Is1E = C4545gr1.e(this.O);
                if (c0908Is1E != null) {
                    nu1 = new Q60(c0908Is1E.a, c0908Is1E.b);
                } else {
                    nu1 = null;
                }
            } else {
                nu1 = null;
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        S60 s60 = (S60) nu1;
        try {
            nu2 = WM0.w.v(this.O).u();
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        GB2 gb2 = (GB2) (nu2 instanceof NU1 ? null : nu2);
        try {
            nu3 = Boolean.valueOf(AbstractC6384ni3.d(this.O));
        } catch (Throwable th3) {
            nu3 = new NU1(th3);
        }
        Object obj = Boolean.TRUE;
        if (nu3 instanceof NU1) {
            nu3 = obj;
        }
        boolean zBooleanValue = ((Boolean) nu3).booleanValue();
        try {
            nu4 = Boolean.valueOf(AbstractC3553d83.h(this.O) instanceof C3478cs1);
        } catch (Throwable th4) {
            nu4 = new NU1(th4);
        }
        Object obj2 = Boolean.TRUE;
        if (nu4 instanceof NU1) {
            nu4 = obj2;
        }
        boolean zBooleanValue2 = ((Boolean) nu4).booleanValue();
        boolean z3 = s60 != null;
        if (gb2 != null) {
            Set set = CC2.a;
            if (CC2.a(gb2, EnumC3872eL1.T)) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        try {
            C2363Ws1 c2363Ws1 = C2363Ws1.a;
            Context context = this.O;
            A12 a13 = C2363Ws1.b;
            if (!(C2363Ws1.j(C2363Ws1.p(context, a13), a13) instanceof C8834ws1)) {
                List list = C2363Ws1.c;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    do {
                        if (it.hasNext()) {
                            a12 = (A12) it.next();
                        }
                    } while (!(C2363Ws1.j(C2363Ws1.p(context, a12), a12) instanceof C8834ws1));
                }
                z2 = false;
                break;
            }
            nu5 = Boolean.valueOf(z2);
        } catch (Throwable th5) {
            nu5 = new NU1(th5);
        }
        Object obj3 = Boolean.FALSE;
        if (nu5 instanceof NU1) {
            nu5 = obj3;
        }
        boolean zBooleanValue3 = ((Boolean) nu5).booleanValue();
        if (zBooleanValue || zBooleanValue2 || (!z3 && (z || !zBooleanValue3))) {
            return C2251Vq1.a;
        }
        if (s60 != null) {
            String strB = s60.b();
            if (s60 instanceof R60) {
                str = ((R60) s60).a.h;
            } else {
                if (!(s60 instanceof Q60)) {
                    throw new C6288nN();
                }
                C7325rE1 c7325rE1 = ((Q60) s60).a;
                str = "plain-" + c7325rE1.g + "-" + c7325rE1.c.size();
            }
            strG = AbstractC1258Mc0.j("own:", strB, ":", str);
        } else {
            C4545gr1 c4545gr2 = C4545gr1.a;
            C2363Ws1 c2363Ws2 = C2363Ws1.a;
            A12 a12G = C2363Ws1.g();
            strG = NK.g(a12G.a, ":", a12G.h);
        }
        return new C2147Uq1(strG);
    }

    @Override // defpackage.InterfaceC2319Wh1
    public InterfaceC2799aK2 d() {
        C7701se1 c7701se1 = C7701se1.a;
        Context context = this.O;
        File fileD = C7701se1.d(context);
        if (fileD == null || C7701se1.a(context, C7701se1.c(context)) != 1) {
            return null;
        }
        AbstractC6756p63 abstractC6756p63E = AbstractC6136mn2.e(fileD, 2);
        if (!(abstractC6756p63E instanceof C4338g50)) {
            if (abstractC6756p63E instanceof C3802e50) {
                File file = AbstractC3806e6.a;
                AbstractC0094Ax.y(new StringBuilder("MEMSEARCH model failed: "), ((C3802e50) abstractC6756p63E).d);
                return null;
            }
            if (abstractC6756p63E.equals(C4070f50.e)) {
                AbstractC3806e6.c("MEMSEARCH model: no runtime on this phone");
                return null;
            }
            if (abstractC6756p63E.equals(C4070f50.d)) {
                return null;
            }
            throw new C6288nN();
        }
        Long lC = C7701se1.c(context);
        C4606h50 c4606h50 = ((C4338g50) abstractC6756p63E).d;
        if (lC == null) {
            c4606h50.o0("Neha ka birthday kab hai mujhe yaad dilana");
            long jNanoTime = System.nanoTime();
            c4606h50.o0("Neha ka birthday kab hai mujhe yaad dilana");
            long j = 1000000;
            long jNanoTime2 = (System.nanoTime() - jNanoTime) / j;
            context.getSharedPreferences("memsearch", 0).edit().putLong("warm_ms", jNanoTime2).putString("warm_tag", c4606h50.Q).apply();
            int iA = C7701se1.a(context, Long.valueOf(jNanoTime2));
            File file2 = AbstractC3806e6.a;
            StringBuilder sbA = AbstractC2868ab2.a(jNanoTime2, "MEMSEARCH gate warm_ms=", " threads=2 verdict=");
            sbA.append(NK.b(iA));
            AbstractC3806e6.c(sbA.toString());
            if (iA != 1) {
                c4606h50.close();
                if (AbstractC2894ag3.b(fileD.getAbsolutePath(), C1887Sd1.o.c(context).getAbsolutePath())) {
                    context.getSharedPreferences("memsearch", 0).edit().putBoolean("fetched_slow", true).apply();
                    File[] fileArrListFiles = fileD.listFiles();
                    long length = 0;
                    if (fileArrListFiles != null) {
                        for (File file3 : fileArrListFiles) {
                            length += file3.length();
                        }
                    }
                    AbstractC3946ed0.h(fileD);
                    File file4 = AbstractC3806e6.a;
                    AbstractC3806e6.c("MEMSEARCH fetch dropped: too slow on this phone, freed_mb=" + (length / j));
                }
                return null;
            }
        }
        return c4606h50;
    }

    @Override // defpackage.InterfaceC2319Wh1
    public String e() {
        C7701se1 c7701se1 = C7701se1.a;
        Context context = this.O;
        File fileD = C7701se1.d(context);
        if (fileD != null && C7701se1.a(context, C7701se1.c(context)) == 1) {
            return AbstractC6136mn2.f(fileD);
        }
        return null;
    }
}
