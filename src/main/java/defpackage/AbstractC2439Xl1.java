package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: Xl1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2439Xl1 {
    public static final /* synthetic */ int W = 0;
    public final String O;
    public C2647Zl1 P;
    public CharSequence Q;
    public final ArrayList R;
    public final C8263uj2 S;
    public final LinkedHashMap T;
    public int U;
    public String V;

    static {
        new LinkedHashMap();
    }

    public AbstractC2439Xl1(AbstractC8274um1 abstractC8274um1) {
        LinkedHashMap linkedHashMap = C8542vm1.b;
        this.O = AbstractC4887i73.d(abstractC8274um1.getClass());
        this.R = new ArrayList();
        this.S = new C8263uj2(0);
        this.T = new LinkedHashMap();
    }

    public final void d(C2127Ul1 c2127Ul1) {
        ArrayList arrayListJ = D63.j(this.T, new C2650Zm0(c2127Ul1, 28));
        if (arrayListJ.isEmpty()) {
            this.R.add(c2127Ul1);
            return;
        }
        throw new IllegalArgumentException(("Deep link " + c2127Ul1.a + " can't be used to open destination " + this + ".\nFollowing required arguments are missing: " + arrayListJ).toString());
    }

    public final Bundle e(Bundle bundle) {
        LinkedHashMap linkedHashMap = this.T;
        if (bundle == null && (linkedHashMap == null || linkedHashMap.isEmpty())) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        Iterator it = linkedHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            AbstractC9355yo2.m(entry.getValue());
            throw null;
        }
        if (bundle != null) {
            bundle2.putAll(bundle);
            Iterator it2 = linkedHashMap.entrySet().iterator();
            if (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                AbstractC9355yo2.m(entry2.getValue());
                throw null;
            }
        }
        return bundle2;
    }

    public boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AbstractC2439Xl1)) {
            return false;
        }
        AbstractC2439Xl1 abstractC2439Xl1 = (AbstractC2439Xl1) obj;
        boolean zB = AbstractC2894ag3.b(this.R, abstractC2439Xl1.R);
        C8263uj2 c8263uj2 = this.S;
        int iG = c8263uj2.g();
        C8263uj2 c8263uj3 = abstractC2439Xl1.S;
        if (iG != c8263uj3.g()) {
            z = false;
            break;
        }
        Iterator it = ((C2828aS) Z42.d(new C8531vj2(c8263uj2))).iterator();
        while (true) {
            if (!it.hasNext()) {
                z = true;
                break;
            }
            int iIntValue = ((Number) it.next()).intValue();
            if (!AbstractC2894ag3.b(c8263uj2.d(iIntValue), c8263uj3.d(iIntValue))) {
                z = false;
                break;
            }
        }
        LinkedHashMap linkedHashMap = this.T;
        int size = linkedHashMap.size();
        LinkedHashMap linkedHashMap2 = abstractC2439Xl1.T;
        if (size != linkedHashMap2.size()) {
            z2 = false;
            break;
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                z2 = true;
                break;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            if (!linkedHashMap2.containsKey(entry.getKey()) || !AbstractC2894ag3.b(linkedHashMap2.get(entry.getKey()), entry.getValue())) {
                z2 = false;
                break;
            }
        }
        return this.U == abstractC2439Xl1.U && AbstractC2894ag3.b(this.V, abstractC2439Xl1.V) && zB && z && z2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0013 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:61:0x0114  */
    /* JADX WARN: Code duplicated, block: B:63:0x0118 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0124  */
    /* JADX WARN: Code duplicated, block: B:70:0x012e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0137  */
    /* JADX WARN: Code duplicated, block: B:79:0x0153  */
    /* JADX WARN: Code duplicated, block: B:93:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0013 A[SYNTHETIC] */
    public C2335Wl1 f(C2231Vl1 c2231Vl1) {
        Bundle bundle;
        int size;
        String str;
        boolean z;
        C2335Wl1 c2335Wl1;
        Bundle bundle2;
        Pattern pattern;
        Matcher matcher;
        ArrayList<C2127Ul1> arrayList = this.R;
        if (arrayList.isEmpty()) {
            return null;
        }
        C2335Wl1 c2335Wl2 = null;
        for (C2127Ul1 c2127Ul1 : arrayList) {
            LinkedHashMap linkedHashMap = this.T;
            Uri uri = (Uri) c2231Vl1.P;
            if (uri == null) {
                bundle = null;
            } else {
                Pattern pattern2 = (Pattern) c2127Ul1.d.getValue();
                Matcher matcher2 = pattern2 != null ? pattern2.matcher(uri.toString()) : null;
                if (matcher2 != null && matcher2.matches()) {
                    bundle = new Bundle();
                    if (c2127Ul1.b(matcher2, bundle, linkedHashMap) && (!((Boolean) c2127Ul1.e.getValue()).booleanValue() || c2127Ul1.c(uri, bundle, linkedHashMap))) {
                        String fragment = uri.getFragment();
                        Pattern pattern3 = (Pattern) c2127Ul1.k.getValue();
                        Matcher matcher3 = pattern3 != null ? pattern3.matcher(String.valueOf(fragment)) : null;
                        if (matcher3 != null && matcher3.matches()) {
                            List list = (List) c2127Ul1.i.getValue();
                            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(list, 10));
                            int i = 0;
                            for (Object obj : list) {
                                int i2 = i + 1;
                                if (i < 0) {
                                    AbstractC6820pM.q();
                                    throw null;
                                }
                                String str2 = (String) obj;
                                String strDecode = Uri.decode(matcher3.group(i2));
                                AbstractC9355yo2.m(linkedHashMap.get(str2));
                                try {
                                    bundle.putString(str2, strDecode);
                                    arrayList2.add(UG2.a);
                                    i = i2;
                                } catch (IllegalArgumentException unused) {
                                }
                            }
                        }
                        if (!D63.j(linkedHashMap, new C2023Tl1(0, bundle)).isEmpty()) {
                            bundle = null;
                        }
                    } else {
                        bundle = null;
                    }
                } else {
                    bundle = null;
                }
            }
            if (uri != null) {
                String str3 = c2127Ul1.a;
                if (str3 != null) {
                    size = AbstractC6552oM.N(uri.getPathSegments(), Uri.parse(str3).getPathSegments()).size();
                }
                str = (String) c2231Vl1.Q;
                if (str == null && str.equals(null)) {
                    z = true;
                } else {
                    z = false;
                }
                if (bundle != null) {
                    if (!z) {
                        bundle2 = new Bundle();
                        if (uri != null) {
                            pattern = (Pattern) c2127Ul1.d.getValue();
                            if (pattern != null) {
                                matcher = pattern.matcher(uri.toString());
                            } else {
                                matcher = null;
                            }
                            if (matcher != null && matcher.matches()) {
                                c2127Ul1.b(matcher, bundle2, linkedHashMap);
                                if (((Boolean) c2127Ul1.e.getValue()).booleanValue()) {
                                    c2127Ul1.c(uri, bundle2, linkedHashMap);
                                }
                            }
                        }
                        if (D63.j(linkedHashMap, new C2023Tl1(1, bundle2)).isEmpty()) {
                        }
                    }
                }
                c2335Wl1 = new C2335Wl1(this, bundle, c2127Ul1.l, size, z);
                if (c2335Wl2 != null || c2335Wl1.compareTo(c2335Wl2) > 0) {
                    c2335Wl2 = c2335Wl1;
                }
            } else {
                c2127Ul1.getClass();
            }
            size = 0;
            str = (String) c2231Vl1.Q;
            if (str == null) {
                z = false;
            } else {
                z = false;
            }
            if (bundle != null) {
                if (!z) {
                    bundle2 = new Bundle();
                    if (uri != null) {
                        pattern = (Pattern) c2127Ul1.d.getValue();
                        if (pattern != null) {
                            matcher = pattern.matcher(uri.toString());
                        } else {
                            matcher = null;
                        }
                        if (matcher != null) {
                            c2127Ul1.b(matcher, bundle2, linkedHashMap);
                            if (((Boolean) c2127Ul1.e.getValue()).booleanValue()) {
                                c2127Ul1.c(uri, bundle2, linkedHashMap);
                            }
                        }
                    }
                    if (D63.j(linkedHashMap, new C2023Tl1(1, bundle2)).isEmpty()) {
                    }
                }
            }
            c2335Wl1 = new C2335Wl1(this, bundle, c2127Ul1.l, size, z);
            if (c2335Wl2 != null) {
            }
            c2335Wl2 = c2335Wl1;
        }
        return c2335Wl2;
    }

    public final C2335Wl1 h(String str) {
        Object obj = null;
        C2231Vl1 c2231Vl1 = new C2231Vl1(Uri.parse(I63.c(str)), obj, obj, 0);
        return this instanceof C2647Zl1 ? ((C2647Zl1) this).l(c2231Vl1) : f(c2231Vl1);
    }

    public int hashCode() {
        int i = this.U * 31;
        String str = this.V;
        int iHashCode = i + (str != null ? str.hashCode() : 0);
        Iterator it = this.R.iterator();
        while (it.hasNext()) {
            int i2 = iHashCode * 31;
            String str2 = ((C2127Ul1) it.next()).a;
            iHashCode = (i2 + (str2 != null ? str2.hashCode() : 0)) * 961;
        }
        C8263uj2 c8263uj2 = this.S;
        if (c8263uj2.g() > 0) {
            AbstractC9355yo2.m(c8263uj2.h(0));
            throw null;
        }
        LinkedHashMap linkedHashMap = this.T;
        for (String str3 : linkedHashMap.keySet()) {
            int iD = AbstractC9355yo2.d(iHashCode * 31, str3, 31);
            Object obj = linkedHashMap.get(str3);
            iHashCode = iD + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i(String str) {
        if (str == null) {
            this.U = 0;
        } else {
            if (!(!AbstractC8011tn2.o(str))) {
                throw new IllegalArgumentException("Cannot have an empty route".toString());
            }
            String strC = I63.c(str);
            this.U = strC.hashCode();
            d(new C2127Ul1(strC));
        }
        ArrayList arrayList = this.R;
        for (Object obj : arrayList) {
            if (AbstractC2894ag3.b(((C2127Ul1) obj).a, I63.c(this.V))) {
                ZF2.a(arrayList).remove(obj);
                this.V = str;
            }
        }
        obj = null;
        ZF2.a(arrayList).remove(obj);
        this.V = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        sb.append("0x");
        sb.append(Integer.toHexString(this.U));
        sb.append(")");
        String str = this.V;
        if (str != null && !AbstractC8011tn2.o(str)) {
            sb.append(" route=");
            sb.append(this.V);
        }
        if (this.Q != null) {
            sb.append(" label=");
            sb.append(this.Q);
        }
        return sb.toString();
    }
}
