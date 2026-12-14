package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: renamed from: hn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4796hn0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ C5911ly1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4796hn0(String str, C5911ly1 c5911ly1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = c5911ly1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4796hn0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4796hn0(this.S, this.T, interfaceC4174fU);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Iterable, java.util.List] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        char c;
        ?? D;
        long j;
        boolean z;
        TimeZone timeZone;
        ArrayList arrayList;
        int i;
        Gg3.i(obj);
        Map map = AbstractC5729lH0.a;
        C5911ly1 c5911ly1 = this.T;
        long jLongValue = c5911ly1 != null ? ((Number) c5911ly1.O).longValue() : 0L;
        long jLongValue2 = c5911ly1 != null ? ((Number) c5911ly1.P).longValue() : 0L;
        TimeZone timeZone2 = TimeZone.getDefault();
        List listN = Z42.n(Z42.m(Z42.f(new HE2(AbstractC5868ln2.R(this.S), C0283Cs0.s0), C0283Cs0.t0), 401));
        boolean z2 = listN.size() > 400;
        boolean zIsEmpty = listN.isEmpty();
        Q50 q50 = Q50.O;
        if (zIsEmpty) {
            return new C5193jH0(q50, q50, q50, 0, 0, "", false, "File khaali thi");
        }
        Iterator it = listN.iterator();
        int i2 = 0;
        loop0: while (true) {
            boolean zHasNext = it.hasNext();
            Map map2 = AbstractC5729lH0.a;
            if (zHasNext) {
                int i3 = i2 + 1;
                String str = (String) it.next();
                if (i2 <= 8) {
                    Iterator it2 = AbstractC6820pM.i(',', '\t', ';').iterator();
                    c = ',';
                    int i4 = 0;
                    while (it2.hasNext()) {
                        char cCharValue = ((Character) it2.next()).charValue();
                        int size = AbstractC5729lH0.d(str, cCharValue).size();
                        if (size > i4) {
                            c = cCharValue;
                            i4 = size;
                        }
                    }
                    D = AbstractC5729lH0.d(str, c);
                    if (D.size() >= 2 && !D.isEmpty()) {
                        Iterator it3 = D.iterator();
                        while (it3.hasNext()) {
                            if (AbstractC5729lH0.a((String) it3.next()) != null) {
                                break loop0;
                            }
                        }
                    }
                    i2 = i3;
                }
            }
            i2 = -1;
            c = ',';
            D = q50;
            break;
        }
        if (i2 < 0) {
            return new C5193jH0(q50, q50, q50, 0, 0, "", false, "Is file me koi pehchana column nahi mila. Chahiye: spend / amount spent, leads / results, conversions, impressions, clicks, reach, revenue - aur date ho to 2026-09-18 wale format me.");
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(D, 10));
        Iterator it4 = D.iterator();
        while (it4.hasNext()) {
            arrayList2.add(AbstractC5729lH0.a((String) it4.next()));
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int i5 = 0;
        for (Object obj2 : D) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            String str2 = (String) obj2;
            AbstractC4927iH0 abstractC4927iH0 = (AbstractC4927iH0) arrayList2.get(i5);
            if (abstractC4927iH0 instanceof C4391gH0) {
                arrayList3.add(AbstractC5868ln2.s0(str2).toString() + " -> " + ((C4391gH0) abstractC4927iH0).a.P);
            } else if (abstractC4927iH0 instanceof C4659hH0) {
                arrayList3.add(AbstractC5868ln2.s0(str2).toString() + " -> period start");
            } else if (abstractC4927iH0 instanceof C4123fH0) {
                arrayList3.add(AbstractC5868ln2.s0(str2).toString() + " -> period end");
            } else if (abstractC4927iH0 instanceof C3855eH0) {
                arrayList3.add(AbstractC5868ln2.s0(str2).toString() + " -> date");
            } else if (!AbstractC8011tn2.o(str2)) {
                AbstractC0094Ax.w(str2, arrayList4);
            }
            i5 = i6;
        }
        if (!arrayList2.isEmpty()) {
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                if (((AbstractC4927iH0) it5.next()) instanceof C4391gH0) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    HashSet hashSet = new HashSet();
                    int i7 = i2 + 1;
                    int iMin = Math.min(listN.size(), 400);
                    int i8 = 0;
                    int i9 = 0;
                    while (i7 < iMin) {
                        long j2 = jLongValue;
                        ArrayList<String> arrayListD = AbstractC5729lH0.d((String) listN.get(i7), c);
                        char c2 = c;
                        if (arrayListD.size() < 2) {
                            i8++;
                            timeZone = timeZone2;
                            arrayList = arrayList2;
                            i = 1;
                            j = jLongValue2;
                        } else {
                            int i10 = 0;
                            long jLongValue3 = 0;
                            long jLongValue4 = 0;
                            long jLongValue5 = 0;
                            for (String str3 : arrayListD) {
                                int i11 = i10 + 1;
                                AbstractC4927iH0 abstractC4927iH1 = (AbstractC4927iH0) AbstractC6552oM.L(i10, arrayList2);
                                long j3 = jLongValue2;
                                if (abstractC4927iH1 instanceof C4659hH0) {
                                    Long lB = AbstractC5729lH0.b(str3, timeZone2);
                                    if (lB != null) {
                                        jLongValue3 = lB.longValue();
                                    }
                                } else if (abstractC4927iH1 instanceof C4123fH0) {
                                    Long lB2 = AbstractC5729lH0.b(str3, timeZone2);
                                    if (lB2 != null) {
                                        jLongValue4 = lB2.longValue() + 86399999;
                                    }
                                } else if (abstractC4927iH1 instanceof C3855eH0) {
                                    Long lB3 = AbstractC5729lH0.b(str3, timeZone2);
                                    if (lB3 != null) {
                                        jLongValue5 = lB3.longValue();
                                    }
                                } else {
                                    boolean z3 = abstractC4927iH1 instanceof C4391gH0;
                                }
                                i10 = i11;
                                jLongValue2 = j3;
                            }
                            j = jLongValue2;
                            if (jLongValue3 > 0 && jLongValue4 > jLongValue3) {
                                z = true;
                            } else if (jLongValue5 > 0) {
                                jLongValue4 = jLongValue5 + 86399999;
                                jLongValue3 = jLongValue5;
                                z = true;
                            } else {
                                jLongValue3 = j2;
                                jLongValue4 = j;
                                z = false;
                            }
                            int i12 = 0;
                            boolean z4 = false;
                            for (String str4 : arrayListD) {
                                i12++;
                                Object objL = AbstractC6552oM.L(i12, arrayList2);
                                timeZone2 = timeZone2;
                                C4391gH0 c4391gH0 = objL instanceof C4391gH0 ? (C4391gH0) objL : null;
                                if (c4391gH0 != null) {
                                    String string = AbstractC5868ln2.s0(str4).toString();
                                    if (string.length() != 0 && !string.equals("-") && !string.equalsIgnoreCase("n/a")) {
                                        Double dA = AbstractC8676wH0.a(string);
                                        if (dA == null) {
                                            i9++;
                                        } else {
                                            ArrayList arrayList5 = arrayList2;
                                            C7866tF2 c7866tF2 = new C7866tF2(c4391gH0.a, Long.valueOf(jLongValue3), Long.valueOf(jLongValue4));
                                            Double dValueOf = (Double) linkedHashMap.get(c7866tF2);
                                            if (dValueOf == null) {
                                                dValueOf = Double.valueOf(0.0d);
                                            }
                                            linkedHashMap.put(c7866tF2, Double.valueOf(dA.doubleValue() + dValueOf.doubleValue()));
                                            if (z) {
                                                hashSet.add(c7866tF2);
                                            }
                                            arrayList2 = arrayList5;
                                            z4 = true;
                                        }
                                    }
                                }
                                arrayList2 = arrayList2;
                            }
                            timeZone = timeZone2;
                            arrayList = arrayList2;
                            i = 1;
                            if (!z4) {
                                i8++;
                            }
                        }
                        i7 += i;
                        c = c2;
                        timeZone2 = timeZone;
                        jLongValue = j2;
                        arrayList2 = arrayList;
                        jLongValue2 = j;
                    }
                    if (linkedHashMap.isEmpty()) {
                        return new C5193jH0(q50, arrayList3, arrayList4, i8, i9, AbstractC5729lH0.c(D), z2, AbstractC1329Mu.g("Column pehchan liye, par kisi bhi line se number nahi padha ja saka (", i8, " lines chhodi)."));
                    }
                    int i13 = i8;
                    List<Map.Entry> listL0 = AbstractC6552oM.l0(linkedHashMap.entrySet(), 60);
                    ArrayList arrayList6 = new ArrayList(AbstractC7088qM.r(listL0, 10));
                    for (Map.Entry entry : listL0) {
                        C7866tF2 c7866tF3 = (C7866tF2) entry.getKey();
                        arrayList6.add(new C5461kH0((EnumC8408vH0) c7866tF3.O, ((Double) entry.getValue()).doubleValue(), ((Number) c7866tF3.P).longValue(), ((Number) c7866tF3.Q).longValue(), hashSet.contains(c7866tF3)));
                    }
                    return new C5193jH0(arrayList6, arrayList3, arrayList4, i13, i9, AbstractC5729lH0.c(D), z2 || linkedHashMap.size() > 60, "");
                }
            }
        }
        return new C5193jH0(q50, q50, q50, 0, 0, "", false, AbstractC6079mb1.e("Header mila par usme koi number ka column nahi tha (jo mile: ", AbstractC6552oM.Q(AbstractC6552oM.l0(arrayList4, 6), ", ", null, null, null, 62), "). Spend, leads, conversions, impressions, clicks, reach ya revenue wala column chahiye."));
    }
}
