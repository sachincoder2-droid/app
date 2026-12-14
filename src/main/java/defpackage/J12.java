package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class J12 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J12(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((J12) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new J12(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        ArrayList arrayList;
        Iterator it;
        D12 d12;
        Object obj2;
        String str;
        H52 h52;
        Gg3.i(obj);
        Context applicationContext = this.S.getApplicationContext();
        C5954m70 c5954m70 = EnumC8942xG2.Y;
        int i = 10;
        int iF = PU0.f(AbstractC7088qM.r(c5954m70, 10));
        if (iF < 16) {
            iF = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iF);
        C2974b0 c2974b0 = new C2974b0(c5954m70, 0);
        while (c2974b0.hasNext()) {
            Object next = c2974b0.next();
            linkedHashMap.put(next, new CG2(applicationContext, (EnumC8942xG2) next));
        }
        HashSet hashSet = Z52.h;
        List<H52> list = (List) O52.a.getValue();
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(list, 10));
        for (H52 h53 : list) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = linkedHashMap.values().iterator();
            while (true) {
                obj2 = null;
                numValueOf = null;
                Integer numValueOf = null;
                if (!it2.hasNext()) {
                    break;
                }
                CG2 cg2 = (CG2) it2.next();
                C3208br2 c3208br2 = O52.a;
                arrayList3.add(new Y52(O52.a(cg2.a(new Object[0], h53.c)), 1.0f, true));
                Iterator it3 = h53.e.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(new Y52(O52.a(cg2.a(new Object[0], ((Number) it3.next()).intValue())), 0.92f, true));
                }
                Integer num = h53.d;
                if (num != null) {
                    arrayList3.add(new Y52(O52.a(cg2.a(new Object[0], num.intValue())), 0.55f, false));
                }
                if (h53.b == 4) {
                    numValueOf = Integer.valueOf(R.string.settings_core_search_crumb_phone);
                } else {
                    String str2 = h53.f;
                    if (str2 != null && (h52 = (H52) ((Map) O52.b.getValue()).get(str2)) != null) {
                        numValueOf = Integer.valueOf(h52.c);
                    }
                }
                if (numValueOf != null) {
                    arrayList3.add(new Y52(O52.a(cg2.a(new Object[0], numValueOf.intValue())), 0.42f, false));
                }
            }
            Iterator it4 = h53.i.iterator();
            while (it4.hasNext()) {
                arrayList3.add(new Y52((String) it4.next(), 0.95f, true));
            }
            ArrayList arrayList4 = new ArrayList();
            String str3 = h53.j;
            if (str3 != null) {
                for (Object obj3 : AbstractC0216Cb1.a) {
                    if (AbstractC2894ag3.b(((C7954tb1) obj3).a, str3)) {
                        obj2 = obj3;
                        break;
                    }
                }
                C7954tb1 c7954tb1 = (C7954tb1) obj2;
                if (c7954tb1 != null) {
                    arrayList4.add(c7954tb1.a.replace('_', ' '));
                    arrayList4.addAll(c7954tb1.c);
                }
            }
            if (h53.b == 1 && (str = h53.g) != null) {
                List list2 = AbstractC0216Cb1.q;
                ArrayList arrayList5 = new ArrayList();
                for (Object obj4 : list2) {
                    if (AbstractC2894ag3.b(((C6615ob1) obj4).a, str)) {
                        arrayList5.add(obj4);
                    }
                }
                Iterator it5 = arrayList5.iterator();
                while (it5.hasNext()) {
                    arrayList4.addAll(((C6615ob1) it5.next()).c);
                }
            }
            Iterator it6 = AbstractC6552oM.C(arrayList4).iterator();
            while (it6.hasNext()) {
                arrayList3.add(new Y52((String) it6.next(), 0.9f, true));
            }
            arrayList2.add(new V52(h53.a, arrayList3));
        }
        L12 l12 = L12.a;
        D12 d13 = (D12) L12.e.getValue();
        HashMap map = new HashMap();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        Iterator it7 = arrayList2.iterator();
        while (it7.hasNext()) {
            V52 v52 = (V52) it7.next();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Y52 y52 : v52.b) {
                Set set = T12.a;
                ArrayList arrayListI = T12.i(y52.a, d13);
                if (!arrayListI.isEmpty()) {
                    Y52 y53 = (Y52) linkedHashMap2.get(arrayListI);
                    if (y53 == null || y53.b < y52.b) {
                        linkedHashMap2.put(arrayListI, y52);
                    }
                }
            }
            ArrayList arrayList10 = new ArrayList();
            Iterator it8 = linkedHashMap2.entrySet().iterator();
            while (it8.hasNext()) {
                Map.Entry entry = (Map.Entry) it8.next();
                List list3 = (List) entry.getKey();
                Y52 y54 = (Y52) entry.getValue();
                ArrayList arrayList11 = new ArrayList(AbstractC7088qM.r(list3, i));
                Iterator it9 = list3.iterator();
                while (it9.hasNext()) {
                    arrayList11.add((String) ((C5911ly1) it9.next()).O);
                }
                Iterator it10 = it8;
                ArrayList arrayList12 = new ArrayList(AbstractC7088qM.r(list3, 10));
                Iterator it11 = list3.iterator();
                while (it11.hasNext()) {
                    arrayList12.add((String) ((C5911ly1) it11.next()).P);
                }
                int size = arrayList11.size();
                int[] iArr = new int[size];
                int i2 = 0;
                while (i2 < size) {
                    iArr[i2] = AbstractC3439ci3.a(map, arrayList6, arrayList7, (String) arrayList11.get(i2), (String) arrayList12.get(i2));
                    i2++;
                    size = size;
                }
                ArrayList arrayList13 = new ArrayList();
                if (!y54.c || arrayList11.size() < 2) {
                    arrayList = arrayList2;
                    it = it7;
                    d12 = d13;
                } else {
                    int size2 = arrayList11.size() - 1;
                    int i3 = 0;
                    while (i3 < size2) {
                        int i4 = size2;
                        Object obj5 = arrayList11.get(i3);
                        Iterator it12 = it7;
                        int i5 = i3 + 1;
                        D12 d14 = d13;
                        Object obj6 = arrayList11.get(i5);
                        ArrayList arrayList14 = arrayList2;
                        StringBuilder sb = new StringBuilder();
                        sb.append(obj5);
                        sb.append(obj6);
                        String string = sb.toString();
                        Object obj7 = arrayList12.get(i3);
                        Object obj8 = arrayList12.get(i5);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(obj7);
                        sb2.append(obj8);
                        arrayList13.add(Integer.valueOf(AbstractC3439ci3.a(map, arrayList6, arrayList7, string, sb2.toString())));
                        i3 = i5;
                        size2 = i4;
                        it7 = it12;
                        d13 = d14;
                        arrayList2 = arrayList14;
                    }
                    arrayList = arrayList2;
                    it = it7;
                    d12 = d13;
                    int size3 = arrayList11.size();
                    if (3 <= size3 && size3 < 5) {
                        arrayList13.add(Integer.valueOf(AbstractC3439ci3.a(map, arrayList6, arrayList7, AbstractC6552oM.Q(arrayList11, "", null, null, null, 62), AbstractC6552oM.Q(arrayList12, "", null, null, null, 62))));
                    }
                }
                arrayList8.add(new X52(iArr, AbstractC6552oM.p0(arrayList13), y54.b));
                arrayList10.add(Integer.valueOf(arrayList8.size() - 1));
                it8 = it10;
                it7 = it;
                d13 = d12;
                arrayList2 = arrayList;
                i = 10;
            }
            arrayList9.add(AbstractC6552oM.p0(arrayList10));
            i = 10;
        }
        ArrayList arrayList15 = arrayList2;
        D12 d15 = d13;
        ArrayList arrayList16 = new ArrayList(AbstractC7088qM.r(arrayList15, 10));
        Iterator it13 = arrayList15.iterator();
        while (it13.hasNext()) {
            arrayList16.add(((V52) it13.next()).a);
        }
        String[] strArr = (String[]) arrayList16.toArray(new String[0]);
        String[] strArr2 = (String[]) arrayList6.toArray(new String[0]);
        Set set2 = T12.a;
        ArrayList arrayList17 = new ArrayList(AbstractC7088qM.r(arrayList6, 10));
        Iterator it14 = arrayList6.iterator();
        while (it14.hasNext()) {
            arrayList17.add(T12.h((String) it14.next()));
        }
        return new Z52(strArr, strArr2, (String[]) arrayList17.toArray(new String[0]), (String[]) arrayList7.toArray(new String[0]), (X52[]) arrayList8.toArray(new X52[0]), (int[][]) arrayList9.toArray(new int[0][]), d15);
    }
}
