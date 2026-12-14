package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: fm0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4256fm0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5594km0 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ JSONObject V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4256fm0(C5594km0 c5594km0, String str, String str2, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5594km0;
        this.T = str;
        this.U = str2;
        this.V = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4256fm0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4256fm0(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        String strOptString = this.V.optString("files");
        List list = C5594km0.e;
        C5594km0 c5594km0 = this.S;
        c5594km0.getClass();
        boolean z = !AbstractC8011tn2.o(strOptString);
        String str = this.T;
        char c = '/';
        if (z) {
            List listE0 = AbstractC5868ln2.e0(strOptString, new String[]{","});
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listE0, 10));
            Iterator it = listE0.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC5868ln2.t0(AbstractC5868ln2.s0((String) it.next()).toString(), '/'));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                String str2 = (String) obj2;
                if (str2.length() > 0 && c5594km0.f().h(str, str2) != null) {
                    arrayList2.add(obj2);
                }
            }
            return AbstractC6552oM.l0(arrayList2, 4);
        }
        List listO = AbstractC0094Ax.o("[^a-z0-9_.]+", 0, this.U.toLowerCase(Locale.ROOT));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listO) {
            String str3 = (String) obj3;
            if (str3.length() >= 4 && !C5594km0.f.contains(str3)) {
                arrayList3.add(obj3);
            }
        }
        List<String> listC = AbstractC6552oM.C(arrayList3);
        if (listC.isEmpty()) {
            return Q50.O;
        }
        C3186bm0 c3186bm0F = c5594km0.f();
        Set set = C3186bm0.b;
        List listG = c3186bm0F.g(str, 1500, "");
        ArrayList<String> arrayList4 = new ArrayList();
        for (Object obj4 : listG) {
            String str4 = (String) obj4;
            List list2 = C5594km0.e;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (AbstractC8011tn2.l(str4, (String) it2.next(), false)) {
                        arrayList4.add(obj4);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList5 = new ArrayList(AbstractC7088qM.r(arrayList4, 10));
        for (String str5 : arrayList4) {
            String lowerCase = AbstractC5868ln2.j0(str5, c, str5).toLowerCase(Locale.ROOT);
            int i = 0;
            for (String str6 : listC) {
                if (AbstractC5868ln2.x(lowerCase, str6, false)) {
                    i += 10;
                } else if (AbstractC5868ln2.x(str5.toLowerCase(Locale.ROOT), str6, false)) {
                    i += 4;
                }
            }
            if (i > 0) {
                String strH = c5594km0.f().h(str, str5);
                String lowerCase2 = strH != null ? strH.toLowerCase(Locale.ROOT) : null;
                if (lowerCase2 != null) {
                    Iterator it3 = listC.iterator();
                    while (it3.hasNext()) {
                        if (AbstractC5868ln2.x(lowerCase2, (String) it3.next(), false)) {
                            i++;
                        }
                    }
                }
            }
            arrayList5.add(new C5911ly1(str5, Integer.valueOf(i)));
            c = '/';
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj5 : arrayList5) {
            if (((Number) ((C5911ly1) obj5).P).intValue() > 0) {
                arrayList6.add(obj5);
            }
        }
        List listL0 = AbstractC6552oM.l0(AbstractC6552oM.k0(arrayList6, new BT(26)), 4);
        ArrayList arrayList7 = new ArrayList(AbstractC7088qM.r(listL0, 10));
        Iterator it4 = listL0.iterator();
        while (it4.hasNext()) {
            arrayList7.add((String) ((C5911ly1) it4.next()).O);
        }
        return arrayList7;
    }
}
