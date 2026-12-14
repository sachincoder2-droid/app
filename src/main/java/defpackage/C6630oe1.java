package defpackage;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: oe1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6630oe1 {
    public static final C0715Gw0 r = new C0715Gw0(4);
    public static volatile C6630oe1 s;
    public final File a;
    public final File b;
    public final File c;
    public final File d;
    public final Object e;
    public List f;
    public final RF0 g;
    public long h;
    public final C3639dU i;
    public volatile InterfaceC0659Gi0 j;
    public volatile boolean k;
    public volatile boolean l;
    public volatile InterfaceC0035Ai0 m;
    public volatile InterfaceC0035Ai0 n;
    public volatile int o;
    public int p;
    public final SimpleDateFormat q;

    public C6630oe1(Context context) {
        File filesDir = context.getFilesDir();
        this.a = filesDir;
        this.b = new File(filesDir, "maya_memory.json");
        this.c = new File(filesDir, "maya_memory.json.tmp");
        this.d = new File(filesDir, "maya_memory.v1.backup.json");
        this.e = new Object();
        this.g = new RF0(3);
        this.i = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
        this.k = true;
        this.m = EZ0.c0;
        this.q = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
    }

    public static final void a(C6630oe1 c6630oe1, long j, C2095Ud1 c2095Ud1) {
        Object obj;
        Object next;
        C3952ee1 c3952ee1A;
        c6630oe1.getClass();
        Long l = c2095Ud1.b;
        if (l != null) {
            long jLongValue = l.longValue();
            synchronized (c6630oe1.e) {
                try {
                    List listG = c6630oe1.g();
                    Iterator it = listG.iterator();
                    do {
                        obj = null;
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((C3952ee1) next).a != j);
                    C3952ee1 c3952ee1 = (C3952ee1) next;
                    if (c3952ee1 == null) {
                        return;
                    }
                    for (Object obj2 : listG) {
                        if (((C3952ee1) obj2).a == jLongValue) {
                            obj = obj2;
                            break;
                        }
                    }
                    C3952ee1 c3952ee2 = (C3952ee1) obj;
                    if (c3952ee2 == null) {
                        return;
                    }
                    LQ1 lq1 = AbstractC2199Vd1.a;
                    if (c3952ee2.b() || c3952ee1.b()) {
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int iC = AbstractC0094Ax.C(c2095Ud1.a);
                    if (iC == 0) {
                        String str = c3952ee1.c;
                        if (AbstractC8011tn2.o(str)) {
                            str = c3952ee2.c;
                        }
                        c3952ee1A = C3952ee1.a(c3952ee2, 0L, c3952ee1.b, str, 0L, c3952ee1.f, Math.max(c3952ee2.g, c3952ee1.g), AbstractC2894ag3.b(c3952ee1.h, "explicit") ? c3952ee1.h : c3952ee2.h, jCurrentTimeMillis, jCurrentTimeMillis, 0, null, 0L, 0L, null, 0L, null, false, 261145);
                    } else {
                        if (iC != 1) {
                            if (iC != 2) {
                                throw new C6288nN();
                            }
                            return;
                        }
                        c3952ee1A = AbstractC2199Vd1.a(c3952ee2, c3952ee1, jCurrentTimeMillis);
                    }
                    n(listG, c3952ee1A);
                    AbstractC8159uM.w(listG, new C1873Sa(10, j), true);
                    c6630oe1.g.A(j);
                    ((HashMap) c6630oe1.g.P).remove(l);
                    c6630oe1.k(listG);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static String d(int i) {
        return AbstractC1329Mu.g("maya_memory.bak", i, ".json");
    }

    public static void e(C6630oe1 c6630oe1) {
        synchronized (c6630oe1.e) {
            try {
                List listG = c6630oe1.g();
                if (!listG.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listG) {
                        if (true ^ ((C3952ee1) obj).b()) {
                            arrayList.add(obj);
                        }
                    }
                    List listD = AbstractC5927m13.d(arrayList, 40, System.currentTimeMillis());
                    if (!listD.isEmpty()) {
                        c6630oe1.h(listG, listD, true);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static long j(List list, long j) {
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(Long.valueOf(((C3952ee1) it.next()).a));
        }
        while (hashSet.contains(Long.valueOf(j))) {
            j++;
        }
        return j;
    }

    public static void n(List list, C3952ee1 c3952ee1) {
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (((C3952ee1) it.next()).a == c3952ee1.a) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            list.set(i, c3952ee1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0192  */
    /* JADX WARN: Code duplicated, block: B:103:0x0199 A[Catch: all -> 0x0185, TRY_LEAVE, TryCatch #1 {all -> 0x0185, blocks: (B:88:0x015b, B:89:0x0169, B:91:0x016f, B:93:0x017c, B:100:0x018d, B:103:0x0199), top: B:191:0x015b }] */
    /* JADX WARN: Code duplicated, block: B:108:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:109:0x01c1 A[Catch: all -> 0x01e6, TryCatch #2 {all -> 0x01e6, blocks: (B:106:0x01b9, B:109:0x01c1, B:111:0x01c5, B:112:0x01ca, B:114:0x01d0, B:121:0x01eb, B:125:0x01fa, B:127:0x0235, B:129:0x024e, B:134:0x025b, B:135:0x0284, B:117:0x01e4, B:140:0x029a, B:144:0x02a3, B:145:0x02d9, B:148:0x02f2, B:151:0x02fb, B:156:0x0309, B:161:0x0316, B:163:0x0348, B:165:0x034f, B:167:0x0363, B:168:0x03a5, B:169:0x03a8, B:105:0x01b4), top: B:193:0x01b4 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x01c5 A[Catch: all -> 0x01e6, TryCatch #2 {all -> 0x01e6, blocks: (B:106:0x01b9, B:109:0x01c1, B:111:0x01c5, B:112:0x01ca, B:114:0x01d0, B:121:0x01eb, B:125:0x01fa, B:127:0x0235, B:129:0x024e, B:134:0x025b, B:135:0x0284, B:117:0x01e4, B:140:0x029a, B:144:0x02a3, B:145:0x02d9, B:148:0x02f2, B:151:0x02fb, B:156:0x0309, B:161:0x0316, B:163:0x0348, B:165:0x034f, B:167:0x0363, B:168:0x03a5, B:169:0x03a8, B:105:0x01b4), top: B:193:0x01b4 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x01d0 A[Catch: all -> 0x01e6, TryCatch #2 {all -> 0x01e6, blocks: (B:106:0x01b9, B:109:0x01c1, B:111:0x01c5, B:112:0x01ca, B:114:0x01d0, B:121:0x01eb, B:125:0x01fa, B:127:0x0235, B:129:0x024e, B:134:0x025b, B:135:0x0284, B:117:0x01e4, B:140:0x029a, B:144:0x02a3, B:145:0x02d9, B:148:0x02f2, B:151:0x02fb, B:156:0x0309, B:161:0x0316, B:163:0x0348, B:165:0x034f, B:167:0x0363, B:168:0x03a5, B:169:0x03a8, B:105:0x01b4), top: B:193:0x01b4 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x01e4 A[Catch: all -> 0x01e6, LOOP:3: B:112:0x01ca->B:117:0x01e4, LOOP_END, TryCatch #2 {all -> 0x01e6, blocks: (B:106:0x01b9, B:109:0x01c1, B:111:0x01c5, B:112:0x01ca, B:114:0x01d0, B:121:0x01eb, B:125:0x01fa, B:127:0x0235, B:129:0x024e, B:134:0x025b, B:135:0x0284, B:117:0x01e4, B:140:0x029a, B:144:0x02a3, B:145:0x02d9, B:148:0x02f2, B:151:0x02fb, B:156:0x0309, B:161:0x0316, B:163:0x0348, B:165:0x034f, B:167:0x0363, B:168:0x03a5, B:169:0x03a8, B:105:0x01b4), top: B:193:0x01b4 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:127:0x0235 A[Catch: all -> 0x01e6, TryCatch #2 {all -> 0x01e6, blocks: (B:106:0x01b9, B:109:0x01c1, B:111:0x01c5, B:112:0x01ca, B:114:0x01d0, B:121:0x01eb, B:125:0x01fa, B:127:0x0235, B:129:0x024e, B:134:0x025b, B:135:0x0284, B:117:0x01e4, B:140:0x029a, B:144:0x02a3, B:145:0x02d9, B:148:0x02f2, B:151:0x02fb, B:156:0x0309, B:161:0x0316, B:163:0x0348, B:165:0x034f, B:167:0x0363, B:168:0x03a5, B:169:0x03a8, B:105:0x01b4), top: B:193:0x01b4 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x024e A[Catch: all -> 0x01e6, TryCatch #2 {all -> 0x01e6, blocks: (B:106:0x01b9, B:109:0x01c1, B:111:0x01c5, B:112:0x01ca, B:114:0x01d0, B:121:0x01eb, B:125:0x01fa, B:127:0x0235, B:129:0x024e, B:134:0x025b, B:135:0x0284, B:117:0x01e4, B:140:0x029a, B:144:0x02a3, B:145:0x02d9, B:148:0x02f2, B:151:0x02fb, B:156:0x0309, B:161:0x0316, B:163:0x0348, B:165:0x034f, B:167:0x0363, B:168:0x03a5, B:169:0x03a8, B:105:0x01b4), top: B:193:0x01b4 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0251  */
    /* JADX WARN: Code duplicated, block: B:132:0x0254  */
    /* JADX WARN: Code duplicated, block: B:133:0x0259  */
    /* JADX WARN: Code duplicated, block: B:138:0x0296  */
    /* JADX WARN: Code duplicated, block: B:140:0x029a A[Catch: all -> 0x01e6, TryCatch #2 {all -> 0x01e6, blocks: (B:106:0x01b9, B:109:0x01c1, B:111:0x01c5, B:112:0x01ca, B:114:0x01d0, B:121:0x01eb, B:125:0x01fa, B:127:0x0235, B:129:0x024e, B:134:0x025b, B:135:0x0284, B:117:0x01e4, B:140:0x029a, B:144:0x02a3, B:145:0x02d9, B:148:0x02f2, B:151:0x02fb, B:156:0x0309, B:161:0x0316, B:163:0x0348, B:165:0x034f, B:167:0x0363, B:168:0x03a5, B:169:0x03a8, B:105:0x01b4), top: B:193:0x01b4 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x029e  */
    /* JADX WARN: Code duplicated, block: B:143:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:145:0x02d9 A[Catch: all -> 0x01e6, TryCatch #2 {all -> 0x01e6, blocks: (B:106:0x01b9, B:109:0x01c1, B:111:0x01c5, B:112:0x01ca, B:114:0x01d0, B:121:0x01eb, B:125:0x01fa, B:127:0x0235, B:129:0x024e, B:134:0x025b, B:135:0x0284, B:117:0x01e4, B:140:0x029a, B:144:0x02a3, B:145:0x02d9, B:148:0x02f2, B:151:0x02fb, B:156:0x0309, B:161:0x0316, B:163:0x0348, B:165:0x034f, B:167:0x0363, B:168:0x03a5, B:169:0x03a8, B:105:0x01b4), top: B:193:0x01b4 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:150:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:153:0x0301  */
    /* JADX WARN: Code duplicated, block: B:155:0x0306  */
    /* JADX WARN: Code duplicated, block: B:158:0x030f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x0311  */
    /* JADX WARN: Code duplicated, block: B:160:0x0314  */
    /* JADX WARN: Code duplicated, block: B:163:0x0348 A[Catch: all -> 0x01e6, TryCatch #2 {all -> 0x01e6, blocks: (B:106:0x01b9, B:109:0x01c1, B:111:0x01c5, B:112:0x01ca, B:114:0x01d0, B:121:0x01eb, B:125:0x01fa, B:127:0x0235, B:129:0x024e, B:134:0x025b, B:135:0x0284, B:117:0x01e4, B:140:0x029a, B:144:0x02a3, B:145:0x02d9, B:148:0x02f2, B:151:0x02fb, B:156:0x0309, B:161:0x0316, B:163:0x0348, B:165:0x034f, B:167:0x0363, B:168:0x03a5, B:169:0x03a8, B:105:0x01b4), top: B:193:0x01b4 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x034f A[Catch: all -> 0x01e6, TryCatch #2 {all -> 0x01e6, blocks: (B:106:0x01b9, B:109:0x01c1, B:111:0x01c5, B:112:0x01ca, B:114:0x01d0, B:121:0x01eb, B:125:0x01fa, B:127:0x0235, B:129:0x024e, B:134:0x025b, B:135:0x0284, B:117:0x01e4, B:140:0x029a, B:144:0x02a3, B:145:0x02d9, B:148:0x02f2, B:151:0x02fb, B:156:0x0309, B:161:0x0316, B:163:0x0348, B:165:0x034f, B:167:0x0363, B:168:0x03a5, B:169:0x03a8, B:105:0x01b4), top: B:193:0x01b4 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0363 A[Catch: all -> 0x01e6, TryCatch #2 {all -> 0x01e6, blocks: (B:106:0x01b9, B:109:0x01c1, B:111:0x01c5, B:112:0x01ca, B:114:0x01d0, B:121:0x01eb, B:125:0x01fa, B:127:0x0235, B:129:0x024e, B:134:0x025b, B:135:0x0284, B:117:0x01e4, B:140:0x029a, B:144:0x02a3, B:145:0x02d9, B:148:0x02f2, B:151:0x02fb, B:156:0x0309, B:161:0x0316, B:163:0x0348, B:165:0x034f, B:167:0x0363, B:168:0x03a5, B:169:0x03a8, B:105:0x01b4), top: B:193:0x01b4 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:175:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:183:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:188:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:190:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x015b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x010f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:? A[LOOP:1: B:57:0x00fb->B:202:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x018c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x01e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x01e1 A[EDGE_INSN: B:208:0x01e1->B:116:0x01e1 BREAK  A[LOOP:3: B:112:0x01ca->B:117:0x01e4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x03a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f7 A[Catch: all -> 0x0110, TryCatch #0 {all -> 0x0110, blocks: (B:53:0x00ec, B:64:0x0112, B:77:0x013a, B:67:0x011a, B:68:0x011f, B:70:0x0125, B:72:0x0132, B:75:0x0136, B:76:0x0139, B:56:0x00f7, B:57:0x00fb, B:59:0x0101), top: B:190:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0101 A[Catch: all -> 0x0110, TryCatch #0 {all -> 0x0110, blocks: (B:53:0x00ec, B:64:0x0112, B:77:0x013a, B:67:0x011a, B:68:0x011f, B:70:0x0125, B:72:0x0132, B:75:0x0136, B:76:0x0139, B:56:0x00f7, B:57:0x00fb, B:59:0x0101), top: B:190:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0118  */
    /* JADX WARN: Code duplicated, block: B:67:0x011a A[Catch: all -> 0x0110, TryCatch #0 {all -> 0x0110, blocks: (B:53:0x00ec, B:64:0x0112, B:77:0x013a, B:67:0x011a, B:68:0x011f, B:70:0x0125, B:72:0x0132, B:75:0x0136, B:76:0x0139, B:56:0x00f7, B:57:0x00fb, B:59:0x0101), top: B:190:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0125 A[Catch: all -> 0x0110, TryCatch #0 {all -> 0x0110, blocks: (B:53:0x00ec, B:64:0x0112, B:77:0x013a, B:67:0x011a, B:68:0x011f, B:70:0x0125, B:72:0x0132, B:75:0x0136, B:76:0x0139, B:56:0x00f7, B:57:0x00fb, B:59:0x0101), top: B:190:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:79:0x013e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0140  */
    /* JADX WARN: Code duplicated, block: B:83:0x0144  */
    /* JADX WARN: Code duplicated, block: B:91:0x016f A[Catch: all -> 0x0185, TryCatch #1 {all -> 0x0185, blocks: (B:88:0x015b, B:89:0x0169, B:91:0x016f, B:93:0x017c, B:100:0x018d, B:103:0x0199), top: B:191:0x015b }] */
    public static AbstractC6731p13 p(C6630oe1 c6630oe1, String str, String str2, int i, String str3, int i2) throws Throwable {
        AbstractC4857i13 c4488ge1;
        C4220fe1 c4220fe1;
        Object obj;
        Object obj2;
        List listG;
        long jCurrentTimeMillis;
        Iterator it;
        Object next;
        C3952ee1 c3952ee1;
        Og3 og3D;
        SW2 sw2;
        String string;
        String str4;
        C3952ee1 c3952ee2;
        C3952ee1 c3952ee1A;
        int size;
        int i3;
        String str5;
        Iterator it2;
        int i4;
        String str6;
        C3952ee1 c3952ee1A2;
        RW2 rw2A;
        String str7;
        String str8;
        UW2 uw2;
        InterfaceC0035Ai0 interfaceC0035Ai0;
        InterfaceC0659Gi0 interfaceC0659Gi0;
        C3952ee1 c3952ee3;
        List listG2;
        Iterator it3;
        boolean z;
        Iterator it4;
        int i5;
        String str9 = (i2 & 16) != 0 ? "" : str3;
        c6630oe1.getClass();
        String string2 = AbstractC5868ln2.s0(str).toString();
        int i6 = AbstractC9316yf3.i(i, 1, 3);
        boolean z2 = i6 >= 3;
        List list = AbstractC4756he1.a;
        String string3 = AbstractC5868ln2.s0(string2).toString();
        if (string3.length() < 3) {
            c4488ge1 = new C4488ge1("too short to be a fact", false);
        } else if (string3.length() > 400) {
            c4488ge1 = new C4488ge1("too long to be one fact", false);
        } else {
            if (AbstractC4756he1.a(string3)) {
                c4488ge1 = new C4488ge1("looks like a secret (password / OTP / card / PIN) — never stored", true);
            } else {
                String strA = AbstractC9041xe1.a(str2, string3);
                if (z2) {
                    c4488ge1 = new C4220fe1(strA);
                } else if (AbstractC4756he1.b.a(string3) || AbstractC4756he1.c.a(string3)) {
                    c4488ge1 = new C4488ge1("transient state, not a durable fact", false);
                } else if (AbstractC4756he1.d.a(string3)) {
                    c4488ge1 = new C4488ge1("one-off task content, not a fact", false);
                } else {
                    c4488ge1 = (AbstractC9041xe1.b.contains(strA) || i6 > 1) ? new C4220fe1(strA) : new C4488ge1("minor and uncategorisable — not worth keeping", false);
                }
            }
            if (c4488ge1 instanceof C4488ge1) {
                C4488ge1 c4488ge2 = (C4488ge1) c4488ge1;
                return new C5290je1(c4488ge2.b, c4488ge2.c);
            }
            if (c4488ge1 instanceof C4220fe1) {
                throw new C6288nN();
            }
            c4220fe1 = (C4220fe1) c4488ge1;
            if (c6630oe1.l) {
                return new C5826le1("incognito mode — nothing saved");
            }
            if (z2 && !c6630oe1.k) {
                return new C5826le1("auto-save is off — ask the user to confirm");
            }
            if (c6630oe1.o > 0) {
                synchronized (c6630oe1.e) {
                    try {
                        listG2 = c6630oe1.g();
                        if (listG2.isEmpty()) {
                            it3 = listG2.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    if (AbstractC8011tn2.n(((C3952ee1) it3.next()).b, string2)) {
                                    }
                                }
                                z = false;
                            }
                        }
                        if (listG2.isEmpty()) {
                            i5 = 0;
                        } else {
                            it4 = listG2.iterator();
                            i5 = 0;
                            while (it4.hasNext()) {
                                if ((!((C3952ee1) it4.next()).b()) && (i5 = i5 + 1) < 0) {
                                    AbstractC6820pM.p();
                                    throw null;
                                }
                            }
                        }
                        if (i5 >= c6630oe1.o) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z) {
                    return new C5290je1(AbstractC1329Mu.g("Free me main sirf ", c6630oe1.o, " baatein yaad rakh sakti hoon, aur wo poori ho gayi hain. Purani koi bhool jaaun, ya Maya ka pura plan le lo — fir jitna chaho yaad rakhungi."), false);
                }
            }
            obj = c6630oe1.e;
            synchronized (obj) {
                try {
                    listG = c6630oe1.g();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    it = listG.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        c3952ee3 = (C3952ee1) next;
                        if (c3952ee3.b() && AbstractC8011tn2.n(c3952ee3.b, string2)) {
                            break;
                        }
                    }
                    c3952ee1 = (C3952ee1) next;
                    if (c3952ee1 != null) {
                        obj2 = obj;
                        og3D = null;
                    } else {
                        List list2 = WW2.a;
                        obj2 = obj;
                        try {
                            og3D = WW2.d(string2, listG, jCurrentTimeMillis, ZoneId.systemDefault(), (Set) c6630oe1.m.a());
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    }
                    if (og3D instanceof UW2) {
                        c3952ee2 = null;
                        c3952ee1A = null;
                    } else {
                        if (og3D instanceof TW2) {
                            it2 = listG.iterator();
                            i4 = 0;
                            while (true) {
                                if (it2.hasNext()) {
                                    i4 = -1;
                                    break;
                                }
                                if (((C3952ee1) it2.next()).a == ((TW2) og3D).b) {
                                    break;
                                }
                                i4++;
                            }
                            C3952ee1 c3952ee4 = (C3952ee1) listG.get(i4);
                            LQ1 lq1 = AbstractC2199Vd1.a;
                            if (z2) {
                                str6 = "explicit";
                            } else {
                                str6 = "inferred";
                            }
                            c3952ee1A2 = AbstractC2199Vd1.a(c3952ee4, C3952ee1.a(c3952ee4, 0L, null, null, 0L, null, i6, str6, 0L, 0L, 0, null, 0L, 0L, null, 0L, null, false, 261951), jCurrentTimeMillis);
                            if (!AbstractC2894ag3.b(c3952ee1A2.b, ((TW2) og3D).c)) {
                                String str10 = ((TW2) og3D).c;
                                List list3 = WW2.a;
                                rw2A = WW2.a(((TW2) og3D).c, (Set) c6630oe1.m.a());
                                if (rw2A != null) {
                                    str7 = rw2A.b;
                                } else {
                                    str7 = null;
                                }
                                if (str7 == null) {
                                    str8 = "";
                                } else {
                                    str8 = str7;
                                }
                                c3952ee1A2 = C3952ee1.a(c3952ee1A2, 0L, str10, null, 0L, null, 0, null, jCurrentTimeMillis, 0L, 0, null, 0L, 0L, null, 0L, str8, false, 196349);
                            }
                            c3952ee1A = c3952ee1A2;
                            listG.set(i4, c3952ee1A);
                            c6630oe1.g.A(c3952ee1A.a);
                            c6630oe1.k(listG);
                        } else {
                            if (c3952ee1 != 0) {
                                LQ1 lq2 = AbstractC2199Vd1.a;
                                if (z2) {
                                    str5 = "explicit";
                                } else {
                                    str5 = "inferred";
                                }
                                c3952ee1A = AbstractC2199Vd1.a(c3952ee1, C3952ee1.a(c3952ee1, 0L, null, null, 0L, null, i6, str5, 0L, 0L, 0, null, 0L, 0L, null, 0L, null, false, 261951), jCurrentTimeMillis);
                                n(listG, c3952ee1A);
                                c6630oe1.k(listG);
                            } else {
                                sw2 = (SW2) og3D;
                                long j = j(listG, jCurrentTimeMillis);
                                String str11 = sw2.b;
                                string = AbstractC5868ln2.s0(str2).toString();
                                if (string.length() == 0) {
                                    string = "general";
                                }
                                String str12 = string;
                                String str13 = "android".length() == 0 ? "android" : "android";
                                String str14 = c4220fe1.b;
                                if (z2) {
                                    str4 = "explicit";
                                } else {
                                    str4 = "inferred";
                                }
                                String str15 = str4;
                                if (str9.length() == 0) {
                                    if (z2) {
                                        str9 = "said";
                                    } else {
                                        str9 = "inferred";
                                    }
                                }
                                c3952ee2 = new C3952ee1(j, str11, str12, jCurrentTimeMillis, str13, str14, i6, str15, jCurrentTimeMillis, jCurrentTimeMillis, 0, str9, sw2.e, sw2.d, 159744);
                                listG.add(c3952ee2);
                                if (!sw2.c.isEmpty()) {
                                    size = listG.size();
                                    for (i3 = 0; i3 < size; i3++) {
                                        if (sw2.c.contains(Long.valueOf(((C3952ee1) listG.get(i3)).a))) {
                                            listG.set(i3, C3952ee1.a((C3952ee1) listG.get(i3), 0L, null, null, 0L, null, 0, null, 0L, 0L, 0, null, 0L, c3952ee2.a, "superseded", 0L, null, false, 237567));
                                            c6630oe1.g.A(((C3952ee1) listG.get(i3)).a);
                                        }
                                    }
                                }
                                c6630oe1.f(listG);
                                c6630oe1.k(listG);
                                c3952ee1A = c3952ee2;
                            }
                            og3D = null;
                        }
                        c3952ee2 = null;
                        og3D = null;
                    }
                    uw2 = (UW2) og3D;
                    if (uw2 != null) {
                        return new C5290je1(uw2.c, uw2.b, false);
                    }
                    if (c3952ee2 != null && (interfaceC0659Gi0 = c6630oe1.j) != null) {
                        AbstractC5030if3.f(c6630oe1.i, null, 0, new C6362ne1(c6630oe1, c3952ee2, interfaceC0659Gi0, null), 3);
                    }
                    interfaceC0035Ai0 = c6630oe1.n;
                    if (interfaceC0035Ai0 != null) {
                        interfaceC0035Ai0.a();
                    }
                    return new C5558ke1(c3952ee1A);
                } catch (Throwable th3) {
                    th = th3;
                    obj2 = obj;
                }
            }
        }
        if (c4488ge1 instanceof C4488ge1) {
            C4488ge1 c4488ge3 = (C4488ge1) c4488ge1;
            return new C5290je1(c4488ge3.b, c4488ge3.c);
        }
        if (c4488ge1 instanceof C4220fe1) {
            throw new C6288nN();
        }
        c4220fe1 = (C4220fe1) c4488ge1;
        if (c6630oe1.l) {
            return new C5826le1("incognito mode — nothing saved");
        }
        if (z2) {
        }
        if (c6630oe1.o > 0) {
            synchronized (c6630oe1.e) {
                listG2 = c6630oe1.g();
                if (listG2.isEmpty()) {
                    it3 = listG2.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (AbstractC8011tn2.n(((C3952ee1) it3.next()).b, string2)) {
                            }
                        }
                        z = false;
                        if (z) {
                            return new C5290je1(AbstractC1329Mu.g("Free me main sirf ", c6630oe1.o, " baatein yaad rakh sakti hoon, aur wo poori ho gayi hain. Purani koi bhool jaaun, ya Maya ka pura plan le lo — fir jitna chaho yaad rakhungi."), false);
                        }
                    }
                }
                if (listG2.isEmpty()) {
                    i5 = 0;
                } else {
                    it4 = listG2.iterator();
                    i5 = 0;
                    while (it4.hasNext()) {
                        if (!((C3952ee1) it4.next()).b()) {
                            AbstractC6820pM.p();
                            throw null;
                        }
                    }
                }
                if (i5 >= c6630oe1.o) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return new C5290je1(AbstractC1329Mu.g("Free me main sirf ", c6630oe1.o, " baatein yaad rakh sakti hoon, aur wo poori ho gayi hain. Purani koi bhool jaaun, ya Maya ka pura plan le lo — fir jitna chaho yaad rakhungi."), false);
                }
            }
        }
        obj = c6630oe1.e;
        synchronized (obj) {
            listG = c6630oe1.g();
            jCurrentTimeMillis = System.currentTimeMillis();
            it = listG.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                c3952ee3 = (C3952ee1) next;
                if (c3952ee3.b()) {
                }
            }
            c3952ee1 = (C3952ee1) next;
            if (c3952ee1 != null) {
                obj2 = obj;
                og3D = null;
            } else {
                List list4 = WW2.a;
                obj2 = obj;
                og3D = WW2.d(string2, listG, jCurrentTimeMillis, ZoneId.systemDefault(), (Set) c6630oe1.m.a());
            }
            if (og3D instanceof UW2) {
                c3952ee2 = null;
                c3952ee1A = null;
            } else {
                if (og3D instanceof TW2) {
                    it2 = listG.iterator();
                    i4 = 0;
                    while (true) {
                        if (it2.hasNext()) {
                            i4 = -1;
                            break;
                        }
                        if (((C3952ee1) it2.next()).a == ((TW2) og3D).b) {
                            break;
                            break;
                        }
                        i4++;
                    }
                    C3952ee1 c3952ee5 = (C3952ee1) listG.get(i4);
                    LQ1 lq3 = AbstractC2199Vd1.a;
                    if (z2) {
                        str6 = "explicit";
                    } else {
                        str6 = "inferred";
                    }
                    c3952ee1A2 = AbstractC2199Vd1.a(c3952ee5, C3952ee1.a(c3952ee5, 0L, null, null, 0L, null, i6, str6, 0L, 0L, 0, null, 0L, 0L, null, 0L, null, false, 261951), jCurrentTimeMillis);
                    if (!AbstractC2894ag3.b(c3952ee1A2.b, ((TW2) og3D).c)) {
                        String str16 = ((TW2) og3D).c;
                        List list5 = WW2.a;
                        rw2A = WW2.a(((TW2) og3D).c, (Set) c6630oe1.m.a());
                        if (rw2A != null) {
                            str7 = rw2A.b;
                        } else {
                            str7 = null;
                        }
                        if (str7 == null) {
                            str8 = "";
                        } else {
                            str8 = str7;
                        }
                        c3952ee1A2 = C3952ee1.a(c3952ee1A2, 0L, str16, null, 0L, null, 0, null, jCurrentTimeMillis, 0L, 0, null, 0L, 0L, null, 0L, str8, false, 196349);
                    }
                    c3952ee1A = c3952ee1A2;
                    listG.set(i4, c3952ee1A);
                    c6630oe1.g.A(c3952ee1A.a);
                    c6630oe1.k(listG);
                } else {
                    if (c3952ee1 != 0) {
                        LQ1 lq4 = AbstractC2199Vd1.a;
                        if (z2) {
                            str5 = "explicit";
                        } else {
                            str5 = "inferred";
                        }
                        c3952ee1A = AbstractC2199Vd1.a(c3952ee1, C3952ee1.a(c3952ee1, 0L, null, null, 0L, null, i6, str5, 0L, 0L, 0, null, 0L, 0L, null, 0L, null, false, 261951), jCurrentTimeMillis);
                        n(listG, c3952ee1A);
                        c6630oe1.k(listG);
                    } else {
                        sw2 = (SW2) og3D;
                        long j2 = j(listG, jCurrentTimeMillis);
                        String str17 = sw2.b;
                        string = AbstractC5868ln2.s0(str2).toString();
                        if (string.length() == 0) {
                            string = "general";
                        }
                        String str18 = string;
                        if ("android".length() == 0) {
                        }
                        String str19 = c4220fe1.b;
                        if (z2) {
                            str4 = "explicit";
                        } else {
                            str4 = "inferred";
                        }
                        String str110 = str4;
                        if (str9.length() == 0) {
                            if (z2) {
                                str9 = "said";
                            } else {
                                str9 = "inferred";
                            }
                        }
                        c3952ee2 = new C3952ee1(j2, str17, str18, jCurrentTimeMillis, str13, str19, i6, str110, jCurrentTimeMillis, jCurrentTimeMillis, 0, str9, sw2.e, sw2.d, 159744);
                        listG.add(c3952ee2);
                        if (!sw2.c.isEmpty()) {
                            size = listG.size();
                            while (i3 < size) {
                                if (sw2.c.contains(Long.valueOf(((C3952ee1) listG.get(i3)).a))) {
                                    listG.set(i3, C3952ee1.a((C3952ee1) listG.get(i3), 0L, null, null, 0L, null, 0, null, 0L, 0L, 0, null, 0L, c3952ee2.a, "superseded", 0L, null, false, 237567));
                                    c6630oe1.g.A(((C3952ee1) listG.get(i3)).a);
                                }
                            }
                        }
                        c6630oe1.f(listG);
                        c6630oe1.k(listG);
                        c3952ee1A = c3952ee2;
                    }
                    og3D = null;
                }
                c3952ee2 = null;
                og3D = null;
            }
            uw2 = (UW2) og3D;
            if (uw2 != null) {
                return new C5290je1(uw2.c, uw2.b, false);
            }
            if (c3952ee2 != null) {
                AbstractC5030if3.f(c6630oe1.i, null, 0, new C6362ne1(c6630oe1, c3952ee2, interfaceC0659Gi0, null), 3);
            }
            interfaceC0035Ai0 = c6630oe1.n;
            if (interfaceC0035Ai0 != null) {
                interfaceC0035Ai0.a();
            }
            return new C5558ke1(c3952ee1A);
        }
    }

    public static List q(C6630oe1 c6630oe1, String str, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 8;
        }
        synchronized (c6630oe1.e) {
            List listG = c6630oe1.g();
            if (AbstractC8011tn2.o(str)) {
                return c6630oe1.m(i);
            }
            LQ1 lq1 = AbstractC7433re1.a;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listG) {
                if (!((C3952ee1) obj).b()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayListB = AbstractC7433re1.b(str, arrayList, i, c6630oe1.g);
            if (arrayListB.isEmpty() && AbstractC7433re1.d(str).isEmpty()) {
                return c6630oe1.m(i);
            }
            if (!arrayListB.isEmpty()) {
                c6630oe1.h(listG, arrayListB, false);
            }
            return arrayListB;
        }
    }

    public static void u(C6630oe1 c6630oe1, long j, String str) {
        synchronized (c6630oe1.e) {
            List listG = c6630oe1.g();
            Iterator it = listG.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (((C3952ee1) it.next()).a == j) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            C3952ee1 c3952ee1 = (C3952ee1) listG.get(i);
            String string = AbstractC5868ln2.s0(str).toString();
            if (string.length() == 0) {
                string = c3952ee1.b;
            }
            String str2 = string;
            String str3 = c3952ee1.c;
            listG.set(i, C3952ee1.a(c3952ee1, 0L, str2, str3, 0L, AbstractC9041xe1.a(str3, str2), 0, "explicit", System.currentTimeMillis(), 0L, 0, null, 0L, 0L, null, 0L, null, false, 261721));
            c6630oe1.g.A(j);
            c6630oe1.k(listG);
        }
    }

    public final boolean b(List list) {
        int i;
        HashMap map;
        HashMap map2;
        HashMap map3;
        Set set;
        List list2 = WW2.a;
        Set set2 = (Set) this.m.a();
        ArrayList arrayList = new ArrayList();
        HashMap map4 = new HashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap map5 = new HashMap();
        HashMap map6 = new HashMap();
        HashMap map7 = new HashMap();
        HashMap map8 = new HashMap();
        for (C3952ee1 c3952ee1 : AbstractC6552oM.k0(list, new C4861i22(new O92(28), 9))) {
            if (!c3952ee1.b()) {
                String str = c3952ee1.b;
                if (WW2.f(str)) {
                    arrayList.add(new VW2(c3952ee1.a, 0L, "system"));
                } else if (WW2.g(str)) {
                    arrayList.add(new VW2(c3952ee1.a, 0L, "vague"));
                } else {
                    LQ1 lq1 = C7043qA2.a;
                    ArrayList arrayListF = C7043qA2.f(WW2.l(str), set2);
                    HashMap map9 = new HashMap();
                    Iterator it = AbstractC6552oM.t0(arrayListF).iterator();
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        if (!AbstractC2894ag3.b(str2, "user") && (set = (Set) map6.get(str2)) != null) {
                            Iterator it2 = it;
                            if (set.size() <= 400) {
                                Iterator it3 = set.iterator();
                                while (it3.hasNext()) {
                                    long jLongValue = ((Number) it3.next()).longValue();
                                    Long lValueOf = Long.valueOf(jLongValue);
                                    Integer num = (Integer) map9.get(Long.valueOf(jLongValue));
                                    if (num == null) {
                                        num = 0;
                                    }
                                    map9.put(lValueOf, Integer.valueOf(num.intValue() + 1));
                                }
                            }
                            it = it2;
                        }
                    }
                    List listL0 = AbstractC6552oM.l0(AbstractC6552oM.k0(map9.entrySet(), new O92(29)), 30);
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it4 = listL0.iterator();
                    while (it4.hasNext()) {
                        C3952ee1 c3952ee2 = (C3952ee1) linkedHashMap.get(((Map.Entry) it4.next()).getKey());
                        if (c3952ee2 != null) {
                            arrayList2.add(c3952ee2);
                        }
                    }
                    C3952ee1 c3952ee1E = WW2.e(str, arrayList2, set2, new C2316Wg2(map5, 17));
                    RW2 rw2A = WW2.a(str, set2);
                    if (rw2A != null) {
                        map4.put(Long.valueOf(c3952ee1.a), rw2A.b);
                    }
                    if (c3952ee1E != null) {
                        LQ1 lq2 = C7043qA2.a;
                        if (AbstractC6552oM.t0(C7043qA2.d(WW2.l(str), set2)).size() >= AbstractC6552oM.t0(C7043qA2.d(WW2.l(c3952ee1E.b), set2)).size()) {
                            arrayList.add(new VW2(c3952ee1E.a, c3952ee1.a, "duplicate"));
                            map = map7;
                            map2 = map8;
                            WW2.j(linkedHashMap, map5, map8, map6, map7, c3952ee1E.a);
                            map3 = map6;
                            WW2.i(linkedHashMap, map5, map2, map, map6, c3952ee1, arrayListF, rw2A);
                        } else {
                            map = map7;
                            map2 = map8;
                            map3 = map6;
                            arrayList.add(new VW2(c3952ee1.a, c3952ee1E.a, "duplicate"));
                        }
                    } else {
                        map = map7;
                        map2 = map8;
                        map3 = map6;
                        if (rw2A != null) {
                            Set set3 = WW2.o;
                            String str3 = rw2A.b;
                            if (!set3.contains(str3)) {
                                HashMap map10 = map;
                                Iterable iterable = (Set) map10.get(rw2A.a + "|" + str3);
                                if (iterable == null) {
                                    iterable = V50.O;
                                }
                                List listQ0 = AbstractC6552oM.q0(iterable);
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj : listQ0) {
                                    HashMap map11 = map2;
                                    RW2 rw2 = (RW2) map11.get(Long.valueOf(((Number) obj).longValue()));
                                    if (rw2 != null) {
                                        LQ1 lq3 = C7043qA2.a;
                                        if (C7043qA2.g(rw2.c, rw2A.c) < 0.5d) {
                                            arrayList3.add(obj);
                                        }
                                    }
                                    map2 = map11;
                                }
                                HashMap map12 = map2;
                                Iterator it5 = arrayList3.iterator();
                                while (it5.hasNext()) {
                                    long jLongValue2 = ((Number) it5.next()).longValue();
                                    arrayList.add(new VW2(jLongValue2, c3952ee1.a, "superseded"));
                                    WW2.j(linkedHashMap, map5, map12, map3, map10, jLongValue2);
                                    map10 = map10;
                                    map12 = map12;
                                }
                                map = map10;
                                map2 = map12;
                            }
                        }
                        WW2.i(linkedHashMap, map5, map2, map, map3, c3952ee1, arrayListF, rw2A);
                    }
                    map6 = map3;
                    map7 = map;
                    map8 = map2;
                }
            }
        }
        boolean z = false;
        HE2 he2 = new HE2(Z42.f(new C0554Fi(list, 1), C5779lT2.q0), C5779lT2.r0);
        HashSet hashSet = new HashSet();
        Iterator it6 = he2.iterator();
        while (true) {
            GE2 ge2 = (GE2) it6;
            if (!ge2.hasNext()) {
                break;
            }
            hashSet.add(ge2.next());
        }
        if (!hashSet.isEmpty()) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (!hashSet.contains(Long.valueOf(((VW2) obj2).a))) {
                    arrayList4.add(obj2);
                }
            }
            arrayList = arrayList4;
        }
        int iF = PU0.f(AbstractC7088qM.r(arrayList, 10));
        if (iF < 16) {
            iF = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iF);
        for (Object obj3 : arrayList) {
            linkedHashMap2.put(Long.valueOf(((VW2) obj3).a), obj3);
        }
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            C3952ee1 c3952ee3 = (C3952ee1) list.get(i2);
            VW2 vw2 = (VW2) linkedHashMap2.get(Long.valueOf(c3952ee3.a));
            C3952ee1 c3952ee1A = vw2 != null ? C3952ee1.a(c3952ee3, 0L, null, null, 0L, null, 0, null, 0L, 0L, 0, null, 0L, vw2.b, vw2.c, 0L, null, false, 237567) : c3952ee3;
            String str4 = (String) map4.get(Long.valueOf(c3952ee3.a));
            if (!c3952ee1A.b() && str4 != null && !str4.equals(c3952ee1A.q)) {
                c3952ee1A = C3952ee1.a(c3952ee1A, 0L, null, null, 0L, null, 0, null, 0L, 0L, 0, null, 0L, 0L, null, 0L, str4, false, 196607);
            }
            if (c3952ee1A.equals(c3952ee3)) {
                i = 1;
            } else {
                list.set(i2, c3952ee1A);
                this.g.A(c3952ee3.a);
                i = 1;
                z = true;
            }
            i2 += i;
        }
        if (!arrayList.isEmpty()) {
            arrayList.size();
        }
        return z;
    }

    public final int c(ArrayList arrayList, Set set) {
        int iA;
        InterfaceC0035Ai0 interfaceC0035Ai0;
        synchronized (this.e) {
            try {
                List listG = g();
                iA = G9.a(listG, arrayList, set, System.currentTimeMillis());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.g.A(((C3952ee1) it.next()).a);
                }
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    this.g.A(((Number) it2.next()).longValue());
                }
                if (iA > 0) {
                    b(listG);
                    f(listG);
                    k(listG);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iA > 0 && (interfaceC0035Ai0 = this.n) != null) {
            interfaceC0035Ai0.a();
        }
        return iA;
    }

    public final void f(List list) {
        Object obj;
        if (list.size() <= 5000) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (list.size() > 5000) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                C3952ee1 c3952ee1 = (C3952ee1) obj2;
                if (c3952ee1.g < 3 || !AbstractC2894ag3.b(c3952ee1.h, "explicit")) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    double dC = AbstractC5927m13.c((C3952ee1) next, jCurrentTimeMillis);
                    do {
                        Object next2 = it.next();
                        double dC2 = AbstractC5927m13.c((C3952ee1) next2, jCurrentTimeMillis);
                        if (Double.compare(dC, dC2) > 0) {
                            next = next2;
                            dC = dC2;
                        }
                    } while (it.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            C3952ee1 c3952ee2 = (C3952ee1) obj;
            if (c3952ee2 == null) {
                list.size();
                return;
            } else {
                list.remove(c3952ee2);
                this.g.A(c3952ee2.a);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:99:0x027c  */
    public final List g() {
        boolean z;
        Object nu1;
        String message;
        boolean z2 = true;
        List list = this.f;
        if (list != null) {
            return list;
        }
        File file = this.b;
        ArrayList arrayListL = l(file);
        if (arrayListL == null) {
            if (file.exists()) {
                int i = 1;
                while (true) {
                    if (i >= 4) {
                        arrayListL = null;
                        break;
                    }
                    ArrayList arrayListL2 = l(new File(this.a, d(i)));
                    if (arrayListL2 != null && (!arrayListL2.isEmpty())) {
                        arrayListL = arrayListL2;
                        break;
                    }
                    i++;
                }
                if (arrayListL != null) {
                    arrayListL.size();
                }
                if (arrayListL == null) {
                    arrayListL = new ArrayList();
                }
            } else {
                arrayListL = new ArrayList();
            }
        }
        HashMap map = new HashMap(arrayListL.size());
        Iterator it = arrayListL.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            C3952ee1 c3952ee1 = (C3952ee1) it.next();
            long j = c3952ee1.a;
            if (j != 0) {
                C3952ee1 c3952ee2 = (C3952ee1) map.get(Long.valueOf(j));
                if (c3952ee2 == null) {
                    map.put(Long.valueOf(c3952ee1.a), c3952ee1);
                } else if (AbstractC2894ag3.b(c3952ee2.b, c3952ee1.b) && AbstractC2894ag3.b(c3952ee2.c, c3952ee1.c)) {
                    it.remove();
                    z3 = true;
                }
            }
        }
        long jLastModified = file.exists() ? file.lastModified() : 0L;
        int size = arrayListL.size();
        int i2 = 0;
        boolean z4 = false;
        while (i2 < size) {
            C3952ee1 c3952ee3 = (C3952ee1) arrayListL.get(i2);
            boolean z5 = z3;
            long j2 = c3952ee3.d;
            long j3 = jLastModified;
            long j4 = j2 > 0 ? j2 : j3;
            C3952ee1 c3952ee1A = j4 != j2 ? C3952ee1.a(c3952ee3, 0L, null, null, j4, null, 0, null, 0L, 0L, 0, null, 0L, 0L, null, 0L, null, false, 262135) : c3952ee3;
            if (c3952ee1A.a == 0) {
                c3952ee1A = C3952ee1.a(c3952ee1A, j(arrayListL, Math.max(j4, 1L)), null, null, 0L, null, 0, null, 0L, 0L, 0, null, 0L, 0L, null, 0L, null, false, 262142);
            }
            List list2 = AbstractC9041xe1.a;
            String str = c3952ee1A.f;
            if (str == null || !AbstractC9041xe1.a.contains(str)) {
                c3952ee1A = C3952ee1.a(c3952ee1A, 0L, null, null, 0L, AbstractC9041xe1.a(c3952ee1A.c, c3952ee1A.b), 0, null, 0L, 0L, 0, null, 0L, 0L, null, 0L, null, false, 262111);
            }
            int i3 = c3952ee1A.g;
            if (1 > i3 || i3 >= 4) {
                c3952ee1A = C3952ee1.a(c3952ee1A, 0L, null, null, 0L, null, 2, null, 0L, 0L, 0, null, 0L, 0L, null, 0L, null, false, 262079);
            }
            String str2 = c3952ee1A.h;
            if (!AbstractC2894ag3.b(str2, "explicit") && !AbstractC2894ag3.b(str2, "inferred")) {
                c3952ee1A = C3952ee1.a(c3952ee1A, 0L, null, null, 0L, null, 0, "explicit", 0L, 0L, 0, null, 0L, 0L, null, 0L, null, false, 262015);
            }
            if (c3952ee1A.i <= 0) {
                c3952ee1A = C3952ee1.a(c3952ee1A, 0L, null, null, 0L, null, 0, null, j4, 0L, 0, null, 0L, 0L, null, 0L, null, false, 261887);
            }
            if (c3952ee1A.j <= 0) {
                c3952ee1A = C3952ee1.a(c3952ee1A, 0L, null, null, 0L, null, 0, null, 0L, j4, 0, null, 0L, 0L, null, 0L, null, false, 261631);
            }
            if (!c3952ee1A.equals(c3952ee3)) {
                arrayListL.set(i2, c3952ee1A);
                z4 = true;
            }
            i2++;
            z3 = z5;
            jLastModified = j3;
        }
        boolean z6 = z3;
        if (z4) {
            File file2 = this.d;
            try {
                if (file2.exists() || !file.exists() || file.length() <= 0) {
                    z = false;
                } else {
                    z = false;
                    try {
                        AbstractC3946ed0.g(file, file2, false, 4);
                        file2.getName();
                    } catch (Exception e) {
                        e = e;
                        e.getMessage();
                    }
                }
            } catch (Exception e2) {
                e = e2;
                z = false;
            }
        } else {
            z = false;
        }
        int i4 = this.p;
        if (1 <= i4 && i4 < 3 && (!arrayListL.isEmpty())) {
            try {
                nu1 = Boolean.valueOf(b(arrayListL));
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Throwable thA = OU1.a(nu1);
            if (thA != null && (message = thA.getMessage()) != null) {
                AbstractC5868ln2.p0(80, message);
            }
            boolean z7 = nu1 instanceof NU1;
            if (!z7) {
                Boolean bool = Boolean.FALSE;
                if (z7) {
                    nu1 = bool;
                }
                this.p = 3;
                z4 = true;
            }
        }
        if (!z4 && !z6) {
            z2 = z;
        }
        this.f = arrayListL;
        if (z2) {
            arrayListL.size();
            k(arrayListL);
        }
        return arrayListL;
    }

    public final void h(List list, List list2, boolean z) {
        int i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashSet hashSet = new HashSet();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            hashSet.add(Long.valueOf(((C3952ee1) it.next()).a));
        }
        int i2 = 0;
        boolean z2 = false;
        for (int size = list.size(); i2 < size; size = size) {
            if (hashSet.contains(Long.valueOf(((C3952ee1) list.get(i2)).a))) {
                C3952ee1 c3952ee1 = (C3952ee1) list.get(i2);
                i = i2;
                list.set(i, C3952ee1.a(c3952ee1, 0L, null, null, 0L, null, 0, null, 0L, jCurrentTimeMillis, c3952ee1.k + 1, null, 0L, 0L, null, 0L, null, false, 260607));
                z2 = true;
            } else {
                i = i2;
            }
            i2 = i + 1;
            hashSet = hashSet;
        }
        if (z2 && z) {
            k(list);
        }
    }

    public final String i(int i) {
        synchronized (this.e) {
            List listG = g();
            if (listG.isEmpty()) {
                return "";
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : listG) {
                if (!((C3952ee1) obj).b()) {
                    arrayList.add(obj);
                }
            }
            return AbstractC4053f13.e(arrayList, i, System.currentTimeMillis(), new C2650Zm0(this, 25)).a;
        }
    }

    public final void k(List list) {
        this.f = list;
        InterfaceC0035Ai0 interfaceC0035Ai0 = this.n;
        if (interfaceC0035Ai0 != null) {
            interfaceC0035Ai0.a();
        }
        try {
            o(false);
            String strC = G9.c(list, System.currentTimeMillis());
            FileOutputStream fileOutputStream = new FileOutputStream(this.c);
            try {
                fileOutputStream.write(strC.getBytes(SD.a));
                fileOutputStream.flush();
                try {
                    fileOutputStream.getFD().sync();
                } catch (Throwable unused) {
                }
                AbstractC8254uh3.a(fileOutputStream, null);
                if (this.c.renameTo(this.b)) {
                    return;
                }
                AbstractC3946ed0.g(this.c, this.b, true, 4);
                this.c.delete();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Exception unused2) {
        }
    }

    public final ArrayList l(File file) {
        if (!file.exists() || file.length() == 0) {
            return null;
        }
        try {
            String strM = AbstractC3946ed0.m(file);
            int iOptInt = 0;
            try {
                Character chF = AbstractC5868ln2.F(AbstractC5868ln2.w0(strM).toString());
                if (chF != null && chF.charValue() == '[') {
                    iOptInt = 1;
                } else if (chF != null && chF.charValue() == '{') {
                    iOptInt = new JSONObject(strM).optInt("schema", 2);
                }
            } catch (Exception unused) {
            }
            this.p = iOptInt;
            return G9.b(strM);
        } catch (Exception unused2) {
            file.getName();
            return null;
        }
    }

    public final List m(int i) {
        List listM0;
        synchronized (this.e) {
            try {
                List listG = g();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listG) {
                    if (!((C3952ee1) obj).b()) {
                        arrayList.add(obj);
                    }
                }
                listM0 = AbstractC6552oM.m0(i, arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
        return listM0;
    }

    public final void o(boolean z) {
        File file = this.b;
        if (!file.exists() || file.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z || jCurrentTimeMillis - this.h >= 300000) {
            int i = 3;
            while (true) {
                File file2 = this.a;
                if (1 >= i) {
                    AbstractC3946ed0.g(file, new File(file2, d(1)), true, 4);
                    this.h = jCurrentTimeMillis;
                    return;
                }
                try {
                    File file3 = new File(file2, d(i));
                    File file4 = new File(file2, d(i - 1));
                    if (file4.exists()) {
                        file3.delete();
                        AbstractC3946ed0.g(file4, file3, true, 4);
                    }
                    i--;
                } catch (Exception e) {
                    e.getMessage();
                    return;
                }
                e.getMessage();
                return;
            }
        }
    }

    public final void r(Z71 z71) {
        this.j = z71;
    }

    public final List s() {
        List listQ0;
        synchronized (this.e) {
            listQ0 = AbstractC6552oM.q0(g());
        }
        return listQ0;
    }

    public final void t(long j) {
        synchronized (this.e) {
            try {
                List listG = g();
                Iterator it = listG.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    } else if (((C3952ee1) it.next()).a == j) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i >= 0 && ((C3952ee1) listG.get(i)).b()) {
                    listG.set(i, C3952ee1.a((C3952ee1) listG.get(i), 0L, null, null, 0L, null, 0, null, System.currentTimeMillis(), 0L, 0, null, 0L, 0L, "", 0L, null, true, 106239));
                    k(listG);
                    InterfaceC0035Ai0 interfaceC0035Ai0 = this.n;
                    if (interfaceC0035Ai0 != null) {
                        interfaceC0035Ai0.a();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ArrayList v() {
        ArrayList arrayList;
        synchronized (this.e) {
            List listG = g();
            arrayList = new ArrayList();
            for (Object obj : listG) {
                if (!((C3952ee1) obj).b()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }
}
