package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: i13, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4857i13 {
    public static final Object a = new Object();

    public static final void a(C7639sQ c7639sQ, InterfaceC3170bi1 interfaceC3170bi1) {
        C2497Ya c2497Ya = C2497Ya.j;
        int i = c7639sQ.P;
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1);
        AB1 ab1N = c7639sQ.n();
        InterfaceC5228jQ.g.getClass();
        C4643hD0 c4643hD0 = C4962iQ.b;
        if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
        MP mp = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
            AbstractC6494o8.n(i, c7639sQ, i, mp);
        }
        c7639sQ.r(true);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a9  */
    public static long b(Context context, String str, String str2, String str3, byte[] bArr) {
        Long lValueOf;
        long jMax;
        String str4;
        Object next;
        String str5;
        Object nu1;
        synchronized (a) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                List listD = d(context);
                Iterator it = listD.iterator();
                if (it.hasNext()) {
                    lValueOf = Long.valueOf(((C8124uD0) it.next()).a);
                    while (it.hasNext()) {
                        Long lValueOf2 = Long.valueOf(((C8124uD0) it.next()).a);
                        if (lValueOf.compareTo(lValueOf2) < 0) {
                            lValueOf = lValueOf2;
                        }
                    }
                } else {
                    lValueOf = null;
                }
                jMax = Math.max(jCurrentTimeMillis, (lValueOf != null ? lValueOf.longValue() : 0L) + 1);
                if (bArr == null) {
                    str4 = "";
                } else {
                    if (!(bArr.length == 0)) {
                        try {
                            File file = new File(context.getApplicationContext().getFilesDir(), "face_lock");
                            file.mkdirs();
                            File file2 = new File(file, "photos");
                            file2.mkdirs();
                            File file3 = new File(file2, jMax + ".jpg");
                            AbstractC3946ed0.p(file3, bArr);
                            nu1 = file3.getAbsolutePath();
                        } catch (Throwable th) {
                            nu1 = new NU1(th);
                        }
                        if (nu1 instanceof NU1) {
                            nu1 = "";
                        }
                        str4 = (String) nu1;
                    } else {
                        str4 = "";
                    }
                }
                ArrayList arrayListD0 = AbstractC6552oM.d0(new C8124uD0(jMax, jCurrentTimeMillis, str, str2, str3, str4), listD);
                List listM0 = arrayListD0.size() <= 60 ? arrayListD0 : AbstractC6552oM.m0(60, AbstractC6552oM.k0(arrayListD0, new BT(29)));
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listD, 10));
                Iterator it2 = listD.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Long.valueOf(((C8124uD0) it2.next()).a));
                }
                Set setT0 = AbstractC6552oM.t0(arrayList);
                ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(listM0, 10));
                Iterator it3 = listM0.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(Long.valueOf(((C8124uD0) it3.next()).a));
                }
                Iterator it4 = B52.e(setT0, AbstractC6552oM.t0(arrayList2)).iterator();
                while (it4.hasNext()) {
                    long jLongValue = ((Number) it4.next()).longValue();
                    Iterator it5 = listD.iterator();
                    do {
                        if (!it5.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it5.next();
                    } while (((C8124uD0) next).a != jLongValue);
                    C8124uD0 c8124uD0 = (C8124uD0) next;
                    if (c8124uD0 != null && (str5 = c8124uD0.f) != null) {
                        if (!(!AbstractC8011tn2.o(str5))) {
                            str5 = null;
                        }
                        if (str5 != null) {
                            new File(str5).delete();
                        }
                    }
                }
                File file4 = new File(context.getApplicationContext().getFilesDir(), "face_lock");
                file4.mkdirs();
                Bb3.o(new File(file4, "attempts.json"), AbstractC6106mg3.c(listM0));
                File file5 = AbstractC3806e6.a;
                AbstractC3806e6.c("FACELOCK attempt where=" + AbstractC5868ln2.l0(str, ':', str) + " outcome=" + str3 + " photo=" + (!AbstractC8011tn2.o(str4)));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return jMax;
    }

    public static final boolean c(int i) {
        return i == 1 || i == 2;
    }

    public static List d(Context context) {
        C8392vD0 c8392vD0B;
        synchronized (a) {
            try {
                File file = new File(context.getApplicationContext().getFilesDir(), "face_lock");
                file.mkdirs();
                String str = Bb3.k(new File(file, "attempts.json"), C0283Cs0.g0).a;
                if (str != null && (c8392vD0B = AbstractC6106mg3.b(str)) != null) {
                    if (c8392vD0B.b) {
                        File file2 = new File(context.getApplicationContext().getFilesDir(), "face_lock");
                        file2.mkdirs();
                        Bb3.o(new File(file2, "attempts.json"), AbstractC6106mg3.c(c8392vD0B.a));
                    }
                    return c8392vD0B.a;
                }
                return Q50.O;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean e(long j, Context context) {
        Object next;
        synchronized (a) {
            try {
                List listD = d(context);
                Iterator it = listD.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((C8124uD0) next).a != j);
                C8124uD0 c8124uD0 = (C8124uD0) next;
                if (c8124uD0 == null) {
                    return false;
                }
                String str = c8124uD0.f;
                String str2 = AbstractC8011tn2.o(str) ^ true ? str : null;
                if (str2 != null) {
                    new File(str2).delete();
                }
                File file = new File(context.getApplicationContext().getFilesDir(), "face_lock");
                file.mkdirs();
                File file2 = new File(file, "attempts.json");
                ArrayList arrayList = new ArrayList();
                for (Object obj : listD) {
                    if (((C8124uD0) obj).a != j) {
                        arrayList.add(obj);
                    }
                }
                Bb3.o(file2, AbstractC6106mg3.c(arrayList));
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void f(AbstractC4849i00 abstractC4849i00, InterfaceC4174fU interfaceC4174fU, boolean z) {
        Object objK = abstractC4849i00.k();
        Throwable thG = abstractC4849i00.g(objK);
        Object nu1 = thG != null ? new NU1(thG) : abstractC4849i00.i(objK);
        if (!z) {
            interfaceC4174fU.l(nu1);
            return;
        }
        C4313g00 c4313g00 = (C4313g00) interfaceC4174fU;
        InterfaceC4174fU interfaceC4174fU2 = c4313g00.S;
        PU puH = interfaceC4174fU2.h();
        Object objE = AbstractC5957m73.e(puH, c4313g00.U);
        NG2 ng2P = objE != AbstractC5957m73.a ? ZF2.p(interfaceC4174fU2, puH, objE) : null;
        try {
            interfaceC4174fU2.l(nu1);
        } finally {
            if (ng2P == null || ng2P.y0()) {
                AbstractC5957m73.b(puH, objE);
            }
        }
    }
}
