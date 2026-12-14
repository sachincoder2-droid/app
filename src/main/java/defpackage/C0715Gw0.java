package defpackage;

import android.content.Context;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: renamed from: Gw0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0715Gw0 implements InterfaceC6546oK1, InterfaceC5005ia2, EN {
    public static C0715Gw0 P;
    public final /* synthetic */ int O;

    public /* synthetic */ C0715Gw0(int i) {
        this.O = i;
    }

    public static String c(SV2 sv2) {
        String strQ = AbstractC6552oM.Q(sv2.g, ",", null, null, C5779lT2.g0, 30);
        float f = sv2.e;
        return AbstractC6552oM.Q(AbstractC6820pM.i("1", sv2.a ? "1" : "0", String.valueOf(sv2.b), String.valueOf(sv2.c), String.valueOf(sv2.d), Float.isNaN(f) ? "-" : String.valueOf(f), String.valueOf(sv2.f), strQ), ";", null, null, null, 62);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    public static S12 d(String str, String str2, String str3, String str4) {
        Collection collectionI = AbstractC6820pM.i(new C9368ys(str, 2), new C9368ys(str2, 0), new C9368ys(str3, 1));
        String lowerCase = str4.toLowerCase(Locale.ROOT);
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != 0) {
            if (iHashCode != 99303) {
                if (iHashCode != 3005871) {
                    if (iHashCode == 696911194 && lowerCase.equals("duckduckgo")) {
                        collectionI = Q50.O;
                    }
                } else if (!lowerCase.equals("auto")) {
                }
                collectionI = AbstractC6552oM.k0(collectionI, new C2005Th(str4, 1));
            } else if (lowerCase.equals("ddg")) {
                collectionI = Q50.O;
            } else {
                collectionI = AbstractC6552oM.k0(collectionI, new C2005Th(str4, 1));
            }
        } else if (!lowerCase.equals("")) {
            collectionI = AbstractC6552oM.k0(collectionI, new C2005Th(str4, 1));
        }
        return new S12(AbstractC6552oM.d0(new N30(), collectionI));
    }

    public static C3718dl1 l(LinkedHashSet linkedHashSet) {
        int iIntValue;
        C7781sx0 c7781sx0 = C3718dl1.f;
        C9035xd0 c9035xd0F = Z42.f(new HE2(new C0554Fi(linkedHashSet, 1), C1371Ne1.o0), C1371Ne1.p0);
        TreeSet treeSet = new TreeSet();
        Iterator it = c9035xd0F.iterator();
        while (true) {
            C8767wd0 c8767wd0 = (C8767wd0) it;
            if (!c8767wd0.hasNext()) {
                break;
            }
            treeSet.add(c8767wd0.next());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Boolean.FALSE);
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = treeSet.iterator();
        String str = "";
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            String str2 = (String) it2.next();
            int i = 0;
            while (i < str2.length() && i < str.length() && str2.charAt(i) == str.charAt(i)) {
                i++;
            }
            while (arrayList4.size() > i) {
                NK.k(arrayList4, 1);
            }
            iIntValue = i != 0 ? ((Number) arrayList4.get(i - 1)).intValue() : 0;
            int length = str2.length();
            while (i < length) {
                int size = arrayList3.size();
                arrayList3.add(Boolean.FALSE);
                arrayList.add(Long.valueOf((((long) iIntValue) << 16) | ((long) str2.charAt(i))));
                arrayList2.add(Integer.valueOf(size));
                arrayList4.add(Integer.valueOf(size));
                i++;
                iIntValue = size;
            }
            arrayList3.set(iIntValue, Boolean.TRUE);
            str = str2;
        }
        List listK0 = AbstractC6552oM.k0(AbstractC6820pM.e(arrayList), new G30(arrayList, 6));
        int size2 = listK0.size();
        long[] jArr = new long[size2];
        for (int i2 = 0; i2 < size2; i2++) {
            jArr[i2] = ((Number) arrayList.get(((Number) listK0.get(i2)).intValue())).longValue();
        }
        int size3 = listK0.size();
        int[] iArr = new int[size3];
        for (int i3 = 0; i3 < size3; i3++) {
            iArr[i3] = ((Number) arrayList2.get(((Number) listK0.get(i3)).intValue())).intValue();
        }
        int size4 = arrayList3.size();
        boolean[] zArr = new boolean[size4];
        for (iIntValue = 0; iIntValue < size4; iIntValue++) {
            zArr[iIntValue] = ((Boolean) arrayList3.get(iIntValue)).booleanValue();
        }
        return new C3718dl1(jArr, iArr, zArr, treeSet.size(), c7781sx0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static EnumC8408vH0 m(String str) {
        Object next;
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        C5954m70 c5954m70 = EnumC8408vH0.b0;
        C2974b0 c2974b0K = AbstractC0707Gu0.k(c5954m70, c5954m70);
        do {
            if (!c2974b0K.hasNext()) {
                next = null;
                break;
            }
            next = c2974b0K.next();
        } while (!AbstractC2894ag3.b(((EnumC8408vH0) next).O, lowerCase));
        EnumC8408vH0 enumC8408vH0 = (EnumC8408vH0) next;
        if (enumC8408vH0 != null) {
            return enumC8408vH0;
        }
        switch (lowerCase.hashCode()) {
            case -1709767515:
                if (!lowerCase.equals("inquiries")) {
                    return null;
                }
                return EnumC8408vH0.LEADS;
            case -1594254141:
                if (!lowerCase.equals("enquiry")) {
                    return null;
                }
                return EnumC8408vH0.LEADS;
            case -1357714453:
                if (!lowerCase.equals("clicks")) {
                    return null;
                }
                return EnumC8408vH0.SESSIONS;
            case -1261522924:
                if (!lowerCase.equals("engagements")) {
                    return null;
                }
                return EnumC8408vH0.ENGAGEMENT;
            case -1247735891:
                if (!lowerCase.equals("website visits")) {
                    return null;
                }
                return EnumC8408vH0.SESSIONS;
            case -1184259671:
                if (!lowerCase.equals("income")) {
                    return null;
                }
                return EnumC8408vH0.REVENUE;
            case -1067310595:
                if (!lowerCase.equals("traffic")) {
                    return null;
                }
                return EnumC8408vH0.SESSIONS;
            case -1008770331:
                if (!lowerCase.equals("orders")) {
                    return null;
                }
                return EnumC8408vH0.CONVERSIONS;
            case -903566220:
                if (!lowerCase.equals("shares")) {
                    return null;
                }
                return EnumC8408vH0.ENGAGEMENT;
            case -816227192:
                if (!lowerCase.equals("visits")) {
                    return null;
                }
                return EnumC8408vH0.SESSIONS;
            case -750846066:
                if (!lowerCase.equals("kharcha")) {
                    return null;
                }
                return EnumC8408vH0.SPEND;
            case -637021096:
                if (!lowerCase.equals("sale value")) {
                    return null;
                }
                return EnumC8408vH0.REVENUE;
            case -602415628:
                if (!lowerCase.equals("comments")) {
                    return null;
                }
                return EnumC8408vH0.ENGAGEMENT;
            case 96432:
                if (!lowerCase.equals("ads")) {
                    return null;
                }
                return EnumC8408vH0.SPEND;
            case 3059661:
                if (!lowerCase.equals("cost")) {
                    return null;
                }
                return EnumC8408vH0.SPEND;
            case 3317596:
                if (!lowerCase.equals("lead")) {
                    return null;
                }
                return EnumC8408vH0.LEADS;
            case 101814335:
                if (!lowerCase.equals("kamai")) {
                    return null;
                }
                return EnumC8408vH0.REVENUE;
            case 102974396:
                if (!lowerCase.equals("likes")) {
                    return null;
                }
                return EnumC8408vH0.ENGAGEMENT;
            case 109201676:
                if (!lowerCase.equals("sales")) {
                    return null;
                }
                return EnumC8408vH0.CONVERSIONS;
            case 112204398:
                if (!lowerCase.equals("views")) {
                    return null;
                }
                return EnumC8408vH0.IMPRESSIONS;
            case 120623625:
                if (!lowerCase.equals("impression")) {
                    return null;
                }
                return EnumC8408vH0.IMPRESSIONS;
            case 135018193:
                if (!lowerCase.equals("turnover")) {
                    return null;
                }
                return EnumC8408vH0.REVENUE;
            case 1130707745:
                if (!lowerCase.equals("ad spend")) {
                    return null;
                }
                return EnumC8408vH0.SPEND;
            case 1141734611:
                if (!lowerCase.equals("budget spent")) {
                    return null;
                }
                return EnumC8408vH0.SPEND;
            case 1225083041:
                if (!lowerCase.equals("enquiries")) {
                    return null;
                }
                return EnumC8408vH0.LEADS;
            case 1332671649:
                if (!lowerCase.equals("interactions")) {
                    return null;
                }
                return EnumC8408vH0.ENGAGEMENT;
            case 1584683461:
                if (!lowerCase.equals("visitors")) {
                    return null;
                }
                return EnumC8408vH0.SESSIONS;
            case 1611562069:
                if (!lowerCase.equals("customers")) {
                    return null;
                }
                return EnumC8408vH0.CONVERSIONS;
            case 1984987798:
                if (!lowerCase.equals("session")) {
                    return null;
                }
                return EnumC8408vH0.SESSIONS;
            case 2005271354:
                if (!lowerCase.equals("bookings")) {
                    return null;
                }
                return EnumC8408vH0.CONVERSIONS;
            case 2043233558:
                if (!lowerCase.equals("conversion")) {
                    return null;
                }
                return EnumC8408vH0.CONVERSIONS;
            default:
                return null;
        }
    }

    @Override // defpackage.InterfaceC6546oK1
    public void a(C6010mK1 c6010mK1) {
    }

    @Override // defpackage.InterfaceC5005ia2
    public InterfaceC9308ye0 b(C6676oo2 c6676oo2) {
        return new C0539Fe0(new C1712Ql2(c6676oo2, null), 1);
    }

    public HW0 e(Context context) {
        HW0 hw0 = HW0.j;
        if (hw0 == null) {
            synchronized (this) {
                hw0 = HW0.j;
                if (hw0 == null) {
                    hw0 = new HW0(context.getApplicationContext());
                    HW0.j = hw0;
                }
            }
        }
        return hw0;
    }

    public C6630oe1 f(Context context) {
        C6630oe1 c6630oe1 = C6630oe1.s;
        if (c6630oe1 == null) {
            synchronized (this) {
                c6630oe1 = C6630oe1.s;
                if (c6630oe1 == null) {
                    c6630oe1 = new C6630oe1(context.getApplicationContext());
                    C6630oe1.s = c6630oe1;
                }
            }
        }
        return c6630oe1;
    }

    public C4561gv1 g(Context context) {
        C4561gv1 c4561gv1 = C4561gv1.h;
        if (c4561gv1 == null) {
            synchronized (this) {
                c4561gv1 = C4561gv1.h;
                if (c4561gv1 == null) {
                    c4561gv1 = new C4561gv1(context.getApplicationContext());
                    C4561gv1.h = c4561gv1;
                }
            }
        }
        return c4561gv1;
    }

    @Override // defpackage.EN
    public Object h(C8890x5 c8890x5) {
        switch (this.O) {
            case TYPE_SINT64_VALUE:
                C3323cI c3323cI = new C3323cI();
                RunnableC7819t50 runnableC7819t50 = new RunnableC7819t50(1);
                ReferenceQueue referenceQueue = c3323cI.a;
                Set set = c3323cI.b;
                set.add(new N23(c3323cI, referenceQueue, set, runnableC7819t50));
                Thread thread = new Thread(new RunnableC2218Vi0(18, referenceQueue, set), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return c3323cI;
            default:
                return new KS1(c8890x5.f(H53.class));
        }
    }

    public MH1 i(Context context) {
        MH1 mh1 = MH1.i;
        if (mh1 == null) {
            synchronized (this) {
                mh1 = MH1.i;
                if (mh1 == null) {
                    mh1 = new MH1(context.getApplicationContext(), 1);
                    MH1.i = mh1;
                }
            }
        }
        return mh1;
    }

    public C5746lL1 j(Context context) {
        C5746lL1 c5746lL1 = C5746lL1.i;
        if (c5746lL1 == null) {
            synchronized (this) {
                c5746lL1 = C5746lL1.i;
                if (c5746lL1 == null) {
                    c5746lL1 = new C5746lL1(context.getApplicationContext(), 1);
                    C5746lL1.i = c5746lL1;
                }
            }
        }
        return c5746lL1;
    }

    public C8682wI2 k(Context context) {
        C8682wI2 c8682wI2 = C8682wI2.n;
        if (c8682wI2 == null) {
            synchronized (this) {
                c8682wI2 = C8682wI2.n;
                if (c8682wI2 == null) {
                    c8682wI2 = new C8682wI2(context.getApplicationContext());
                    C8682wI2.n = c8682wI2;
                }
            }
        }
        return c8682wI2;
    }

    public String toString() {
        switch (this.O) {
            case TYPE_UINT32_VALUE:
                return "SharingStarted.Lazily";
            default:
                return super.toString();
        }
    }
}
