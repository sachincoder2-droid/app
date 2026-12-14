package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class QK {
    public static volatile String b = "idle";
    public static volatile String c = "";
    public static volatile String d = "";
    public static volatile String e = "";
    public static volatile String f = "";
    public static volatile boolean g;
    public static volatile int h;
    public static volatile int i;
    public static volatile long j;
    public static volatile YJ k;
    public static volatile int l;
    public static final QK a = new QK();
    public static final LinkedHashSet m = new LinkedHashSet();
    public static final ArrayList n = new ArrayList();
    public static volatile String o = "";
    public static volatile String p = "";
    public static volatile String q = "";
    public static volatile String r = "";
    public static volatile String s = "";
    public static volatile String t = "";

    public static String b() {
        if (j <= 0) {
            return "";
        }
        long jC = AbstractC9316yf3.c((System.currentTimeMillis() - j) / 1000, 0L);
        if (jC < 60) {
            return AbstractC1329Mu.f(jC, " second");
        }
        long j2 = 60;
        return (jC / j2) + " minute " + (jC % j2) + " second";
    }

    public static boolean d() {
        return b.equals("running");
    }

    public static void f() {
        f = "maya";
    }

    public static void g(String str) {
        o = str;
    }

    public static void h(int i2) {
        h = i2;
    }

    public static String j() {
        YJ yj = k;
        if (yj == null) {
            return "";
        }
        PE1 pe1D = yj.d();
        int size = pe1D != null ? pe1D.a : yj.b.size();
        StringBuilder sb = new StringBuilder("Step ");
        sb.append(size);
        sb.append('/');
        sb.append(yj.b.size());
        if (l > 0) {
            sb.append(" (");
            sb.append(l);
            sb.append(" pehle hi ho chuke the)");
        }
        return sb.toString();
    }

    public final synchronized void a(C3064bK c3064bK, YJ yj) {
        try {
            c = c3064bK.a;
            d = c3064bK.b;
            e = "Plan bana rahi hoon";
            f = "planner";
            g = false;
            h = 0;
            i = 40;
            j = System.currentTimeMillis();
            m.clear();
            n.clear();
            o = "";
            p = "";
            q = "";
            r = "";
            s = "";
            t = "";
            k = yj;
            l = yj != null ? yj.c() : 0;
            b = "running";
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(String str) {
        s = str;
        e = "";
        f = "";
        b = "failed";
    }

    public final synchronized void e(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (AbstractC8011tn2.o(string)) {
            return;
        }
        ArrayList arrayList = n;
        if (AbstractC2894ag3.b(AbstractC6552oM.S(arrayList), string)) {
            return;
        }
        arrayList.add(string);
        while (true) {
            ArrayList arrayList2 = n;
            if (arrayList2.size() <= 40) {
                return;
            } else {
                arrayList2.remove(0);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final synchronized String i() {
        String string;
        try {
            String str = b;
            switch (str.hashCode()) {
                case -1281977283:
                    if (str.equals("failed")) {
                        StringBuilder sb = new StringBuilder("'");
                        sb.append(d);
                        sb.append("' poori nahi ho paayi. ");
                        sb.append(s);
                        YJ yj = k;
                        if (yj != null) {
                            sb.append("\nPlan me ");
                            sb.append(yj.c());
                            sb.append('/');
                            sb.append(yj.b.size());
                            sb.append(" step ho chuke the:\n");
                            sb.append(yj.h());
                        }
                        LinkedHashSet linkedHashSet = m;
                        if (!linkedHashSet.isEmpty()) {
                            sb.append("\nJo ban gaya wo safe hai: ");
                            sb.append(AbstractC6552oM.Q(linkedHashSet, ", ", null, null, null, 62));
                        }
                        sb.append("\nDobara bologe to wahin se aage badhaungi, shuru se nahi.");
                        string = sb.toString();
                    }
                    break;
                case 3089282:
                    if (str.equals("done")) {
                        StringBuilder sb2 = new StringBuilder("'");
                        sb2.append(d);
                        sb2.append("' ready hai (");
                        sb2.append(b());
                        sb2.append(" lage).\n");
                        sb2.append(s);
                        LinkedHashSet linkedHashSet2 = m;
                        if (!linkedHashSet2.isEmpty()) {
                            sb2.append("\nFiles: ");
                            sb2.append(AbstractC6552oM.Q(linkedHashSet2, ", ", null, null, null, 62));
                        }
                        if (!AbstractC8011tn2.o(t)) {
                            sb2.append("\nGitHub: ");
                            sb2.append(t);
                        }
                        string = sb2.toString();
                    }
                    break;
                case 93113560:
                    string = !str.equals("asked") ? "Abhi koi coding kaam nahi chal raha." : "'" + d + "' beech me ruki hai - mujhe ek cheez poochhni hai: " + r + "\nJawab mil jaye to `update_website` se wahi jawab bhej do, kaam wahin se aage badhega.";
                    break;
                case 476588369:
                    if (str.equals("cancelled")) {
                        StringBuilder sb3 = new StringBuilder("Pichhla coding kaam ('");
                        sb3.append(d);
                        sb3.append("') cancel kar diya tha");
                        YJ yj2 = k;
                        if (yj2 != null) {
                            sb3.append(" - ");
                            sb3.append(yj2.c());
                            sb3.append('/');
                            sb3.append(yj2.b.size());
                            sb3.append(" step ho chuke the");
                        }
                        sb3.append(". Jo ban chuka tha wo safe hai, aur bologe to wahin se aage badhaungi.");
                        string = sb3.toString();
                    }
                    break;
                case 1550783935:
                    if (str.equals("running")) {
                        StringBuilder sb4 = new StringBuilder("'");
                        sb4.append(d);
                        sb4.append("' pe kaam chal raha hai");
                        if (!AbstractC8011tn2.o(e)) {
                            sb4.append(" - ");
                            sb4.append(e);
                        }
                        sb4.append(".\n");
                        String strJ = j();
                        if (!(!AbstractC8011tn2.o(strJ))) {
                            strJ = null;
                        }
                        if (strJ != null) {
                            sb4.append(strJ);
                            sb4.append(". ");
                        }
                        sb4.append("Turn ");
                        sb4.append(h);
                        sb4.append('/');
                        sb4.append(i);
                        sb4.append(", ");
                        sb4.append(b());
                        sb4.append(" ho gaye.");
                        if (!AbstractC8011tn2.o(p)) {
                            sb4.append(" Model: ");
                            sb4.append(p);
                            sb4.append('.');
                        }
                        if (0 > System.currentTimeMillis()) {
                            sb4.append("\nAbhi rate limit ki wajah se ruki hui hai - ");
                            sb4.append((0 - System.currentTimeMillis()) / 1000);
                            sb4.append(" second me apne aap aage badhegi");
                            if (!AbstractC8011tn2.o(q)) {
                                sb4.append(" (");
                                sb4.append(AbstractC5868ln2.p0(90, q));
                                sb4.append(')');
                            }
                            sb4.append('.');
                        }
                        YJ yj3 = k;
                        if (yj3 != null) {
                            sb4.append("\nPlan:\n");
                            sb4.append(yj3.h());
                        }
                        LinkedHashSet linkedHashSet3 = m;
                        if (!linkedHashSet3.isEmpty()) {
                            sb4.append("\nAb tak ye file ban/badal chuki hain: ");
                            sb4.append(AbstractC6552oM.Q(linkedHashSet3, ", ", null, null, null, 62));
                        }
                        if (!AbstractC8011tn2.o(o)) {
                            sb4.append("\nBrain note: ");
                            sb4.append(o);
                        }
                        string = sb4.toString();
                    }
                    break;
                default:
                    break;
            }
        } catch (Throwable th) {
            throw th;
        }
        return string;
    }

    public final synchronized void k(List list) {
        m.addAll(list);
    }
}
