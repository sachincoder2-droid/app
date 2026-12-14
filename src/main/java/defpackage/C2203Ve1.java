package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.io.Serializable;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: Ve1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2203Ve1 {
    public static final C7781sx0 o = new C7781sx0();
    public static volatile C2203Ve1 p;
    public final Context a;
    public final File b;
    public final File c;
    public final C6630oe1 d;
    public final Object e;
    public final C3639dU f;
    public volatile LJ2 g;
    public boolean h;
    public volatile Set i;
    public volatile InterfaceC0035Ai0 j;
    public final C1750Qv0 k;
    public C2020Tk2 l;
    public volatile String m;
    public final C4874i50 n;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [NU1] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v8 */
    public C2203Ve1(Context context) {
        ?? nu1;
        int i = 0;
        int i2 = 1;
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = new File(applicationContext.getFilesDir(), "maya_memory_v3.json");
        this.c = new File(applicationContext.getFilesDir(), "memory_docs");
        C6630oe1 c6630oe1F = C6630oe1.r.f(applicationContext);
        this.d = c6630oe1F;
        this.e = new Object();
        this.f = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
        this.i = V50.O;
        this.j = new C9309ye1(this, 2);
        C7701se1 c7701se1 = C7701se1.a;
        C1750Qv0 c1750Qv0 = C7701se1.c;
        if (c1750Qv0 == null) {
            synchronized (c7701se1) {
                c1750Qv0 = C7701se1.c;
                if (c1750Qv0 == null) {
                    Context applicationContext2 = applicationContext.getApplicationContext();
                    C1750Qv0 c1750Qv1 = new C1750Qv0(new File(applicationContext2.getFilesDir(), "memsearch_index"), new C7551s50(applicationContext2, 1), new DV0(applicationContext2, 19), C9557za1.p0, C7701se1.b, 480);
                    C7701se1.c = c1750Qv1;
                    c1750Qv0 = c1750Qv1;
                }
            }
        }
        this.k = c1750Qv0;
        c6630oe1F.m = new C9309ye1(this, i);
        c6630oe1F.n = new C9309ye1(this, i2);
        k();
        this.m = "";
        String str = "";
        try {
            String string = applicationContext.getSharedPreferences("memory_v3", 0).getString("recall_embed_ms", "");
            if (string != null) {
                str = string;
            }
            List listD0 = AbstractC5868ln2.d0(str, new char[]{','}, 0, 6);
            nu1 = new ArrayList();
            Iterator it = listD0.iterator();
            while (it.hasNext()) {
                Long lK = AbstractC7743sn2.k(AbstractC5868ln2.s0((String) it.next()).toString());
                if (lK != null) {
                    nu1.add(lK);
                }
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        this.n = new C4874i50((List) (nu1 instanceof NU1 ? Q50.O : nu1));
        this.k.E = new C2650Zm0(this, 26);
    }

    public static final LJ2 a(C2203Ve1 c2203Ve1, LJ2 lj2, long j) {
        Object next;
        c2203Ve1.getClass();
        List list = lj2.b;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((JJ2) next).a != j);
        JJ2 jj2 = (JJ2) next;
        if (jj2 == null) {
            return lj2;
        }
        Map map = lj2.a.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            CL1 cl1 = (CL1) entry.getValue();
            if (!AbstractC2894ag3.b(cl1.c, "document") || !AbstractC2894ag3.b(cl1.d, jj2.b)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        BL1 bl1 = new BL1(linkedHashMap);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((JJ2) obj).a != j) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : lj2.c) {
            if (((IJ2) obj2).b != j) {
                arrayList2.add(obj2);
            }
        }
        return LJ2.a(lj2, bl1, arrayList, arrayList2, null, null, 40);
    }

    public static final ArrayList b(C2203Ve1 c2203Ve1) {
        LJ2 lj2H;
        ArrayList<C3952ee1> arrayListV = c2203Ve1.d.v();
        synchronized (c2203Ve1.e) {
            lj2H = c2203Ve1.h();
        }
        int size = arrayListV.size();
        List<IJ2> list = lj2H.c;
        int size2 = list.size() + size;
        List<KJ2> list2 = lj2H.d;
        ArrayList arrayList = new ArrayList(list2.size() + size2);
        for (C3952ee1 c3952ee1 : arrayListV) {
            arrayList.add(new C2286Vz0(c3952ee1.a, c3952ee1.b, EnumC5024ie1.FACT, c3952ee1.d));
        }
        List<JJ2> list3 = lj2H.b;
        int iF = PU0.f(AbstractC7088qM.r(list3, 10));
        if (iF < 16) {
            iF = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iF);
        for (JJ2 jj2 : list3) {
            linkedHashMap.put(Long.valueOf(jj2.a), Long.valueOf(jj2.e));
        }
        for (IJ2 ij2 : list) {
            long j = ij2.a;
            EnumC5024ie1 enumC5024ie1 = EnumC5024ie1.DOC;
            Long l = (Long) linkedHashMap.get(Long.valueOf(ij2.b));
            arrayList.add(new C2286Vz0(j, ij2.d, enumC5024ie1, l != null ? l.longValue() : 0L));
        }
        for (KJ2 kj2 : list2) {
            LQ1 lq1 = G00.a;
            arrayList.add(new C2286Vz0(-kj2.a, kj2.c, EnumC5024ie1.CONVO, kj2.b));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x0168 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0131  */
    /* JADX WARN: Code duplicated, block: B:48:0x0141 A[Catch: all -> 0x0153, LOOP:0: B:46:0x013b->B:48:0x0141, LOOP_END, TryCatch #1 {all -> 0x0153, blocks: (B:42:0x011d, B:45:0x0132, B:46:0x013b, B:48:0x0141, B:51:0x0156, B:53:0x015a, B:55:0x015f, B:56:0x0168, B:58:0x016e, B:60:0x0183, B:63:0x0189, B:54:0x015d), top: B:99:0x011d }] */
    /* JADX WARN: Code duplicated, block: B:53:0x015a A[Catch: all -> 0x0153, TryCatch #1 {all -> 0x0153, blocks: (B:42:0x011d, B:45:0x0132, B:46:0x013b, B:48:0x0141, B:51:0x0156, B:53:0x015a, B:55:0x015f, B:56:0x0168, B:58:0x016e, B:60:0x0183, B:63:0x0189, B:54:0x015d), top: B:99:0x011d }] */
    /* JADX WARN: Code duplicated, block: B:54:0x015d A[Catch: all -> 0x0153, TryCatch #1 {all -> 0x0153, blocks: (B:42:0x011d, B:45:0x0132, B:46:0x013b, B:48:0x0141, B:51:0x0156, B:53:0x015a, B:55:0x015f, B:56:0x0168, B:58:0x016e, B:60:0x0183, B:63:0x0189, B:54:0x015d), top: B:99:0x011d }] */
    /* JADX WARN: Code duplicated, block: B:58:0x016e A[Catch: all -> 0x0153, TryCatch #1 {all -> 0x0153, blocks: (B:42:0x011d, B:45:0x0132, B:46:0x013b, B:48:0x0141, B:51:0x0156, B:53:0x015a, B:55:0x015f, B:56:0x0168, B:58:0x016e, B:60:0x0183, B:63:0x0189, B:54:0x015d), top: B:99:0x011d }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0183 A[Catch: all -> 0x0153, TryCatch #1 {all -> 0x0153, blocks: (B:42:0x011d, B:45:0x0132, B:46:0x013b, B:48:0x0141, B:51:0x0156, B:53:0x015a, B:55:0x015f, B:56:0x0168, B:58:0x016e, B:60:0x0183, B:63:0x0189, B:54:0x015d), top: B:99:0x011d }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0186  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:80:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:93:0x0226  */
    /* JADX WARN: Code duplicated, block: B:94:0x0228  */
    /* JADX WARN: Code duplicated, block: B:97:0x0193 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x011d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static final Object c(C2203Ve1 c2203Ve1, String str, EnumC8437vO1 enumC8437vO1, long j, InterfaceC4174fU interfaceC4174fU) {
        C1683Qe1 c1683Qe1;
        EnumC8437vO1 enumC8437vO2;
        long j2;
        String str2;
        Q12 q12;
        List listG;
        String strC;
        ArrayList arrayList;
        EnumC8437vO1 enumC8437vO3;
        C2203Ve1 c2203Ve2;
        Q12 q13;
        List list;
        EnumC8437vO1 enumC8437vO4;
        String strQ;
        String str3;
        Q12 q14;
        int iF;
        LinkedHashMap linkedHashMap;
        List list2;
        ArrayList arrayList2;
        Iterator it;
        String strC2;
        String strQ2;
        String strC3;
        IJ2 ij2;
        String str4;
        C2203Ve1 c2203Ve3 = c2203Ve1;
        c2203Ve1.getClass();
        if (interfaceC4174fU instanceof C1683Qe1) {
            c1683Qe1 = (C1683Qe1) interfaceC4174fU;
            int i = c1683Qe1.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1683Qe1.Z = i - Integer.MIN_VALUE;
            } else {
                c1683Qe1 = new C1683Qe1(c2203Ve3, interfaceC4174fU);
            }
        } else {
            c1683Qe1 = new C1683Qe1(c2203Ve3, interfaceC4174fU);
        }
        Object objC = c1683Qe1.X;
        XU xu = XU.O;
        int i2 = c1683Qe1.Z;
        if (i2 != 0) {
            if (i2 == 1) {
                long j3 = c1683Qe1.W;
                str2 = (String) c1683Qe1.T;
                EnumC8437vO1 enumC8437vO5 = c1683Qe1.S;
                C2203Ve1 c2203Ve4 = c1683Qe1.R;
                Gg3.i(objC);
                enumC8437vO2 = enumC8437vO5;
                j2 = j3;
                c2203Ve3 = c2203Ve4;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                arrayList = c1683Qe1.V;
                list = (List) c1683Qe1.U;
                q13 = (Q12) c1683Qe1.T;
                enumC8437vO4 = c1683Qe1.S;
                c2203Ve2 = c1683Qe1.R;
                Gg3.i(objC);
            }
            q14 = (Q12) objC;
            synchronized (c2203Ve2.e) {
                try {
                    List list3 = c2203Ve2.h().c;
                    iF = PU0.f(AbstractC7088qM.r(list3, 10));
                    if (iF < 16) {
                        iF = 16;
                    }
                    linkedHashMap = new LinkedHashMap(iF);
                    for (Object obj : list3) {
                        linkedHashMap.put(new Long(((IJ2) obj).a), obj);
                    }
                    if (q14.a) {
                        list2 = q14.b;
                    } else {
                        list2 = q14.c;
                    }
                    arrayList2 = new ArrayList();
                    it = list2.iterator();
                    while (it.hasNext()) {
                        ij2 = (IJ2) linkedHashMap.get(new Long(((M12) it.next()).a));
                        if (ij2 != null) {
                            str4 = ij2.d;
                        } else {
                            str4 = null;
                        }
                        if (str4 != null) {
                            arrayList2.add(str4);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            List list4 = GL1.a;
            synchronized (c2203Ve2.e) {
                BL1 bl1 = c2203Ve2.h().a;
            }
            strC2 = GL1.c(bl1, 3000);
            Set set = AbstractC8705wO1.a;
            if (AbstractC8011tn2.o(strC2) || !arrayList2.isEmpty()) {
                strQ2 = AbstractC6552oM.Q(AbstractC6552oM.l0(arrayList2, 4), "\n", null, null, FI1.d0, 30);
                if (AbstractC8011tn2.o(strC2)) {
                    strC2 = "-";
                }
                if (AbstractC8011tn2.o(strQ2)) {
                    strQ2 = "-";
                }
                C3302cC2 c3302cC2 = C3302cC2.a;
                strC3 = C3302cC2.c("memoryTaskNote", new C5911ly1("card", strC2), new C5911ly1("pieces", strQ2));
            } else {
                strC3 = null;
            }
            if (strC3 != null) {
                arrayList.add(strC3);
            }
            listG = list;
            q12 = q13;
            enumC8437vO3 = enumC8437vO4;
            strQ = AbstractC6552oM.Q(arrayList, "\n\n", null, null, null, 62);
            if (strQ.length() == 0) {
                str3 = null;
            } else {
                str3 = strQ;
            }
            return new C0332De1(str3, listG.size(), q12.a, enumC8437vO3, 0L, q12.g, q12.d.O);
        }
        Gg3.i(objC);
        Set set2 = AbstractC8705wO1.a;
        String strB = AbstractC8705wO1.b(str, c2203Ve3.i);
        C1750Qv0 c1750Qv0 = c2203Ve3.k;
        Long l = new Long(j);
        c1683Qe1.R = c2203Ve3;
        enumC8437vO2 = enumC8437vO1;
        c1683Qe1.S = enumC8437vO2;
        c1683Qe1.T = strB;
        c1683Qe1.W = j;
        c1683Qe1.Z = 1;
        Object objC2 = AbstractC5659l13.c(c1750Qv0, strB, 8, null, l, c1683Qe1);
        if (objC2 == xu) {
            return xu;
        }
        j2 = j;
        str2 = strB;
        objC = objC2;
        long j4 = j2;
        q12 = (Q12) objC;
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        String str5 = c2203Ve3.m;
        listG = q12.a ? c2203Ve3.g(q12.b) : Q50.O;
        String strA = AbstractC8705wO1.a(listG, new C8505ve1(zoneIdSystemDefault, 2), new BY0(str5, 6));
        ArrayList arrayList3 = new ArrayList();
        if (AbstractC8011tn2.o(strA)) {
            strC = null;
        } else {
            C3302cC2 c3302cC3 = C3302cC2.a;
            strC = C3302cC2.c("memoryRecallNote", new C5911ly1("memories", strA));
        }
        if (strC != null) {
            arrayList3.add(strC);
        }
        if (enumC8437vO2 != EnumC8437vO1.NONE) {
            C1750Qv0 c1750Qv1 = c2203Ve3.k;
            Set setSingleton = Collections.singleton(EnumC5024ie1.DOC);
            if (q12.g) {
                j4 = 0;
            }
            Long l2 = new Long(j4);
            c1683Qe1.R = c2203Ve3;
            c1683Qe1.S = enumC8437vO2;
            c1683Qe1.T = q12;
            c1683Qe1.U = listG;
            c1683Qe1.V = arrayList3;
            c1683Qe1.Z = 2;
            objC = AbstractC5659l13.c(c1750Qv1, str2, 4, setSingleton, l2, c1683Qe1);
            if (objC == xu) {
                return xu;
            }
            c2203Ve2 = c2203Ve3;
            q13 = q12;
            arrayList = arrayList3;
            list = listG;
            enumC8437vO4 = enumC8437vO2;
            q14 = (Q12) objC;
            synchronized (c2203Ve2.e) {
                List list5 = c2203Ve2.h().c;
                iF = PU0.f(AbstractC7088qM.r(list5, 10));
                if (iF < 16) {
                    iF = 16;
                }
                linkedHashMap = new LinkedHashMap(iF);
                while (r7.hasNext()) {
                    linkedHashMap.put(new Long(((IJ2) obj).a), obj);
                }
                if (q14.a) {
                    list2 = q14.b;
                } else {
                    list2 = q14.c;
                }
                arrayList2 = new ArrayList();
                it = list2.iterator();
                while (it.hasNext()) {
                    ij2 = (IJ2) linkedHashMap.get(new Long(((M12) it.next()).a));
                    if (ij2 != null) {
                        str4 = ij2.d;
                    } else {
                        str4 = null;
                    }
                    if (str4 != null) {
                        arrayList2.add(str4);
                    }
                }
                List list6 = GL1.a;
                synchronized (c2203Ve2.e) {
                    BL1 bl2 = c2203Ve2.h().a;
                    strC2 = GL1.c(bl2, 3000);
                    Set set3 = AbstractC8705wO1.a;
                    if (AbstractC8011tn2.o(strC2)) {
                        strQ2 = AbstractC6552oM.Q(AbstractC6552oM.l0(arrayList2, 4), "\n", null, null, FI1.d0, 30);
                        if (AbstractC8011tn2.o(strC2)) {
                            strC2 = "-";
                        }
                        if (AbstractC8011tn2.o(strQ2)) {
                            strQ2 = "-";
                        }
                        C3302cC2 c3302cC4 = C3302cC2.a;
                        strC3 = C3302cC2.c("memoryTaskNote", new C5911ly1("card", strC2), new C5911ly1("pieces", strQ2));
                    } else {
                        strQ2 = AbstractC6552oM.Q(AbstractC6552oM.l0(arrayList2, 4), "\n", null, null, FI1.d0, 30);
                        if (AbstractC8011tn2.o(strC2)) {
                            strC2 = "-";
                        }
                        if (AbstractC8011tn2.o(strQ2)) {
                            strQ2 = "-";
                        }
                        C3302cC2 c3302cC5 = C3302cC2.a;
                        strC3 = C3302cC2.c("memoryTaskNote", new C5911ly1("card", strC2), new C5911ly1("pieces", strQ2));
                    }
                    if (strC3 != null) {
                        arrayList.add(strC3);
                    }
                    listG = list;
                    q12 = q13;
                    enumC8437vO3 = enumC8437vO4;
                }
            }
        } else {
            arrayList = arrayList3;
            enumC8437vO3 = enumC8437vO2;
        }
        strQ = AbstractC6552oM.Q(arrayList, "\n\n", null, null, null, 62);
        if (strQ.length() == 0) {
            str3 = null;
        } else {
            str3 = strQ;
        }
        return new C0332De1(str3, listG.size(), q12.a, enumC8437vO3, 0L, q12.g, q12.d.O);
    }

    public static String e(C2203Ve1 c2203Ve1) {
        C5750lM1 c5750lM1C;
        ((Boolean) c2203Ve1.j.a()).getClass();
        ArrayList arrayListV = c2203Ve1.d.v();
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        synchronized (c2203Ve1.e) {
            try {
                LJ2 lj2H = c2203Ve1.h();
                List<JJ2> list = lj2H.b;
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                for (JJ2 jj2 : list) {
                    arrayList.add(new C6018mM1(jj2.a, jj2.e, jj2.b, jj2.g));
                }
                c5750lM1C = AbstractC3424cf3.c(lj2H.a, arrayList, arrayListV, lj2H.e, System.currentTimeMillis(), new C8505ve1(zoneIdSystemDefault, 1), false);
                if (c5750lM1C.c) {
                    c2203Ve1.j(LJ2.a(lj2H, null, null, null, null, c5750lM1C.b, 47));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        c2203Ve1.m = c5750lM1C.a;
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("[memory] block chars=" + c5750lM1C.a.length() + " rebuilt=" + c5750lM1C.c + " facts=" + c5750lM1C.d.size() + " overflow=" + c5750lM1C.e + " cap=15000");
        return c5750lM1C.a;
    }

    public final boolean d() {
        SharedPreferences sharedPreferences = this.a.getSharedPreferences("memory_v3", 0);
        if (sharedPreferences.contains("auto_extract")) {
            return sharedPreferences.getBoolean("auto_extract", false);
        }
        return ((Boolean) this.j.a()).booleanValue();
    }

    public final void f() {
        synchronized (this.e) {
            LJ2 lj2H = h();
            if (lj2H.e != null) {
                j(LJ2.a(lj2H, null, null, null, null, null, 47));
            }
        }
    }

    public final ArrayList g(List list) {
        LJ2 lj2H;
        ArrayList arrayListV = this.d.v();
        synchronized (this.e) {
            lj2H = h();
        }
        int iF = PU0.f(AbstractC7088qM.r(arrayListV, 10));
        if (iF < 16) {
            iF = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iF);
        for (Object obj : arrayListV) {
            linkedHashMap.put(Long.valueOf(((C3952ee1) obj).a), obj);
        }
        List list2 = lj2H.c;
        int iF2 = PU0.f(AbstractC7088qM.r(list2, 10));
        if (iF2 < 16) {
            iF2 = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iF2);
        for (Object obj2 : list2) {
            linkedHashMap2.put(Long.valueOf(((IJ2) obj2).a), obj2);
        }
        List list3 = lj2H.d;
        int iF3 = PU0.f(AbstractC7088qM.r(list3, 10));
        if (iF3 < 16) {
            iF3 = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iF3);
        for (Object obj3 : list3) {
            LQ1 lq1 = G00.a;
            linkedHashMap3.put(Long.valueOf(-((KJ2) obj3).a), obj3);
        }
        List<JJ2> list4 = lj2H.b;
        int iF4 = PU0.f(AbstractC7088qM.r(list4, 10));
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(iF4 >= 16 ? iF4 : 16);
        for (JJ2 jj2 : list4) {
            linkedHashMap4.put(Long.valueOf(jj2.a), Long.valueOf(jj2.e));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            M12 m12 = (M12) it.next();
            int iOrdinal = m12.b.ordinal();
            long j = m12.a;
            C8169uO1 c8169uO1 = null;
            if (iOrdinal == 0) {
                C3952ee1 c3952ee1 = (C3952ee1) linkedHashMap.get(Long.valueOf(j));
                if (c3952ee1 != null) {
                    c8169uO1 = new C8169uO1(c3952ee1.b, c3952ee1.d, "fact");
                }
            } else if (iOrdinal == 1) {
                KJ2 kj2 = (KJ2) linkedHashMap3.get(Long.valueOf(j));
                if (kj2 != null) {
                    c8169uO1 = new C8169uO1(kj2.c, kj2.b, "convo");
                }
            } else {
                if (iOrdinal != 2) {
                    throw new C6288nN();
                }
                IJ2 ij2 = (IJ2) linkedHashMap2.get(Long.valueOf(j));
                if (ij2 != null) {
                    Long l = (Long) linkedHashMap4.get(Long.valueOf(ij2.b));
                    c8169uO1 = new C8169uO1(ij2.d, l != null ? l.longValue() : m12.c, "doc");
                }
            }
            if (c8169uO1 != null) {
                arrayList.add(c8169uO1);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d  */
    public final LJ2 h() {
        Object nu1;
        LJ2 lj2;
        LJ2 lj3 = this.g;
        if (lj3 != null) {
            return lj3;
        }
        C3440cj c3440cjB = X53.b(this.b, C1371Ne1.Q);
        this.h = X53.e(c3440cjB);
        String str = c3440cjB.a;
        if (str != null) {
            try {
                nu1 = AbstractC8070u13.b(str);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            lj2 = (LJ2) nu1;
            if (lj2 == null) {
                lj2 = new LJ2();
            }
        } else {
            lj2 = new LJ2();
        }
        this.g = lj2;
        List list = GL1.a;
        this.i = GL1.b(lj2.a);
        return lj2;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:56:0x0128 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x012a  */
    /* JADX WARN: Code duplicated, block: B:61:0x017d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x017e  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object i(String str, InterfaceC4174fU interfaceC4174fU) {
        C1475Oe1 c1475Oe1;
        EnumC8437vO1 enumC8437vO1;
        EnumC8437vO1 enumC8437vO2;
        ArrayList arrayList;
        long jA;
        EnumC8437vO1 enumC8437vO3;
        EnumC8437vO1 enumC8437vO4;
        long j;
        long j2;
        String str2;
        Set set;
        if (interfaceC4174fU instanceof C1475Oe1) {
            c1475Oe1 = (C1475Oe1) interfaceC4174fU;
            int i = c1475Oe1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1475Oe1.W = i - Integer.MIN_VALUE;
            } else {
                c1475Oe1 = new C1475Oe1(this, interfaceC4174fU);
            }
        } else {
            c1475Oe1 = new C1475Oe1(this, interfaceC4174fU);
        }
        C1475Oe1 c1475Oe2 = c1475Oe1;
        Object objQ = c1475Oe2.U;
        XU xu = XU.O;
        int i2 = c1475Oe2.W;
        if (i2 == 0) {
            Gg3.i(objQ);
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zA = AbstractC8705wO1.b.a(str);
            LQ1 lq1 = AbstractC8705wO1.d;
            LQ1 lq2 = AbstractC8705wO1.c;
            EnumC8437vO1 enumC8437vO5 = EnumC8437vO1.NONE;
            if (zA && (lq2.a(str) || lq1.a(str) || Pattern.compile("\\b(apply|naukri|nokri|job)\\b", C7324rE0.i(2)).matcher(str).find())) {
                enumC8437vO2 = EnumC8437vO1.JOB;
            } else if (lq2.a(str)) {
                enumC8437vO2 = EnumC8437vO1.FORM;
            } else if (lq1.a(str) && Pattern.compile("\\b(likho|likh|draft|write|bana|banao)\\b", C7324rE0.i(2)).matcher(str).find()) {
                enumC8437vO2 = EnumC8437vO1.WRITE;
            } else {
                if (AbstractC8705wO1.e.a(str)) {
                    enumC8437vO2 = EnumC8437vO1.DOCUMENT;
                } else {
                    enumC8437vO1 = enumC8437vO5;
                }
                LQ1 lq3 = C7043qA2.a;
                V50 v50 = V50.O;
                ArrayList arrayListD = C7043qA2.d(str, v50);
                arrayList = new ArrayList();
                for (Object obj : arrayListD) {
                    str2 = (String) obj;
                    set = AbstractC8705wO1.a;
                    if (!set.contains(str2)) {
                        LQ1 lq4 = C7043qA2.a;
                        if (!set.contains(C7043qA2.e(str2))) {
                            arrayList.add(obj);
                        }
                    }
                }
                if (!(!arrayList.isEmpty()) && str.length() >= 6) {
                    HashSet hashSet = SG0.a;
                    ArrayList arrayListA = SG0.a(SG0.d(AbstractC8705wO1.b(str, v50)), 0, true, C0283Cs0.p0);
                    ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayListA, 10));
                    Iterator it = arrayListA.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((RG0) it.next()).a);
                    }
                    if (!(!arrayList2.isEmpty())) {
                        if (enumC8437vO1 == enumC8437vO5) {
                            return new C0332De1(null, 0, false, enumC8437vO1, 0L, false, "");
                        }
                    }
                } else if (enumC8437vO1 == enumC8437vO5) {
                    return new C0332De1(null, 0, false, enumC8437vO1, 0L, false, "");
                }
                jA = this.n.a();
                enumC8437vO3 = enumC8437vO1;
                C1579Pe1 c1579Pe1 = new C1579Pe1(this, str, enumC8437vO1, jA, null);
                c1475Oe2.T = enumC8437vO3;
                c1475Oe2.R = jCurrentTimeMillis;
                c1475Oe2.S = jA;
                c1475Oe2.W = 1;
                objQ = AbstractC6885pb3.q(jA + 150, new C8973xO1(AbstractC5030if3.c(this.f, null, new C9241yO1(c1579Pe1, null), 3), null), c1475Oe2);
                if (objQ == xu) {
                    return xu;
                }
                enumC8437vO4 = enumC8437vO3;
                j = jCurrentTimeMillis;
                j2 = jA;
            }
            enumC8437vO1 = enumC8437vO2;
            LQ1 lq5 = C7043qA2.a;
            V50 v51 = V50.O;
            ArrayList arrayListD2 = C7043qA2.d(str, v51);
            arrayList = new ArrayList();
            while (r1.hasNext()) {
                str2 = (String) obj;
                set = AbstractC8705wO1.a;
                if (!set.contains(str2)) {
                    LQ1 lq6 = C7043qA2.a;
                    if (!set.contains(C7043qA2.e(str2))) {
                        arrayList.add(obj);
                    }
                }
            }
            if (!(!arrayList.isEmpty())) {
                if (enumC8437vO1 == enumC8437vO5) {
                    return new C0332De1(null, 0, false, enumC8437vO1, 0L, false, "");
                }
            } else if (enumC8437vO1 == enumC8437vO5) {
                return new C0332De1(null, 0, false, enumC8437vO1, 0L, false, "");
            }
            jA = this.n.a();
            enumC8437vO3 = enumC8437vO1;
            C1579Pe1 c1579Pe2 = new C1579Pe1(this, str, enumC8437vO1, jA, null);
            c1475Oe2.T = enumC8437vO3;
            c1475Oe2.R = jCurrentTimeMillis;
            c1475Oe2.S = jA;
            c1475Oe2.W = 1;
            objQ = AbstractC6885pb3.q(jA + 150, new C8973xO1(AbstractC5030if3.c(this.f, null, new C9241yO1(c1579Pe2, null), 3), null), c1475Oe2);
            if (objQ == xu) {
                return xu;
            }
            enumC8437vO4 = enumC8437vO3;
            j = jCurrentTimeMillis;
            j2 = jA;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = c1475Oe2.S;
            j = c1475Oe2.R;
            enumC8437vO4 = c1475Oe2.T;
            Gg3.i(objQ);
        }
        C0332De1 c0332De1 = (C0332De1) objQ;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
        if (c0332De1 == null) {
            c0332De1 = new C0332De1(null, 0, false, enumC8437vO4, jCurrentTimeMillis2, true, "none");
        }
        File file = AbstractC3806e6.a;
        String str3 = enumC8437vO4.O;
        StringBuilder sbA = AbstractC2868ab2.a(jCurrentTimeMillis2, "[memory] recall ms=", " hits=");
        sbA.append(c0332De1.b);
        sbA.append(" found=");
        sbA.append(c0332De1.c);
        sbA.append(" task=");
        sbA.append(str3);
        sbA.append(" late=");
        sbA.append(c0332De1.f);
        sbA.append(" mode=");
        sbA.append(c0332De1.g);
        sbA.append(" deadline_ms=");
        sbA.append(j2);
        AbstractC3806e6.c(sbA.toString());
        return new C0332De1(c0332De1.a, c0332De1.b, c0332De1.c, c0332De1.d, jCurrentTimeMillis2, c0332De1.f, c0332De1.g);
    }

    public final boolean j(LJ2 lj2) {
        this.g = lj2;
        List list = GL1.a;
        this.i = GL1.b(lj2.a);
        boolean z = this.h;
        boolean zB = lj2.b();
        if (z && zB) {
            return false;
        }
        boolean zO = Bb3.o(this.b, AbstractC8070u13.f(lj2, System.currentTimeMillis()));
        if (zO) {
            this.h = false;
        }
        return zO;
    }

    public final void k() {
        synchronized (this) {
            C2020Tk2 c2020Tk2 = this.l;
            if (c2020Tk2 != null) {
                c2020Tk2.g(null);
            }
            this.l = AbstractC5030if3.f(this.f, null, 0, new C1787Re1(this, null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Serializable l(int i, InterfaceC4174fU interfaceC4174fU, String str) {
        C1891Se1 c1891Se1;
        C2203Ve1 c2203Ve1;
        if (interfaceC4174fU instanceof C1891Se1) {
            c1891Se1 = (C1891Se1) interfaceC4174fU;
            int i2 = c1891Se1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1891Se1.U = i2 - Integer.MIN_VALUE;
            } else {
                c1891Se1 = new C1891Se1(this, interfaceC4174fU);
            }
        } else {
            c1891Se1 = new C1891Se1(this, interfaceC4174fU);
        }
        C1891Se1 c1891Se2 = c1891Se1;
        Object objC = c1891Se2.S;
        XU xu = XU.O;
        int i3 = c1891Se2.U;
        if (i3 == 0) {
            Gg3.i(objC);
            C1750Qv0 c1750Qv0 = this.k;
            Set set = AbstractC8705wO1.a;
            String strB = AbstractC8705wO1.b(str, this.i);
            Long l = new Long(Math.max(this.n.a(), 2000L));
            c1891Se2.R = this;
            c1891Se2.U = 1;
            objC = AbstractC5659l13.c(c1750Qv0, strB, i, null, l, c1891Se2);
            if (objC == xu) {
                return xu;
            }
            c2203Ve1 = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2203Ve1 = c1891Se2.R;
            Gg3.i(objC);
        }
        Q12 q12 = (Q12) objC;
        return new C5911ly1(Boolean.valueOf(q12.a), c2203Ve1.g(q12.a ? q12.b : Q50.O));
    }

    public final AbstractC2889af3 m(String str, String str2, boolean z) {
        AbstractC2889af3 abstractC2889af3D;
        synchronized (this.e) {
            LJ2 lj2H = h();
            List list = GL1.a;
            abstractC2889af3D = GL1.d(lj2H.a, str, str2, "said", "", System.currentTimeMillis(), z);
            if ((abstractC2889af3D instanceof FL1) && ((FL1) abstractC2889af3D).b) {
                j(LJ2.a(lj2H, ((FL1) abstractC2889af3D).a, null, null, null, null, 62));
            }
        }
        File file = AbstractC3806e6.a;
        AbstractC6079mb1.k("[memory] card set ok=", abstractC2889af3D instanceof FL1);
        return abstractC2889af3D;
    }

    public final void n(C2986b21 c2986b21) {
        this.j = c2986b21;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(InterfaceC4174fU interfaceC4174fU) {
        C1995Te1 c1995Te1;
        if (interfaceC4174fU instanceof C1995Te1) {
            c1995Te1 = (C1995Te1) interfaceC4174fU;
            int i = c1995Te1.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1995Te1.T = i - Integer.MIN_VALUE;
            } else {
                c1995Te1 = new C1995Te1(this, interfaceC4174fU);
            }
        } else {
            c1995Te1 = new C1995Te1(this, interfaceC4174fU);
        }
        Object objH = c1995Te1.R;
        XU xu = XU.O;
        int i2 = c1995Te1.T;
        if (i2 == 0) {
            Gg3.i(objH);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C2099Ue1 c2099Ue1 = new C2099Ue1(this, null);
            c1995Te1.T = 1;
            objH = AbstractC5030if3.h(executorC8203uX, c2099Ue1, c1995Te1);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objH);
        }
        return ((OU1) objH).O;
    }
}
