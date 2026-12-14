package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.ui.focus.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class B83 {
    public static final boolean a(View view, View view2) {
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view.getParent()) {
                return true;
            }
        }
        return false;
    }

    public static final Rect b(InterfaceC9045xf0 interfaceC9045xf0, View view, View view2) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        view2.getLocationOnScreen(iArr2);
        C0751Hf0 c0751Hf0H = W83.h(((b) interfaceC9045xf0).f);
        C6298nP1 c6298nP1I = c0751Hf0H != null ? W83.i(c0751Hf0H) : null;
        if (c6298nP1I == null) {
            return null;
        }
        int i = (int) c6298nP1I.a;
        int i2 = iArr[0];
        int i3 = iArr2[0];
        int i4 = (int) c6298nP1I.b;
        int i5 = iArr[1];
        int i6 = iArr2[1];
        return new Rect((i + i2) - i3, (i4 + i5) - i6, (((int) c6298nP1I.c) + i2) - i3, (((int) c6298nP1I.d) + i5) - i6);
    }

    public static final View c(AbstractC2902ai1 abstractC2902ai1) {
        AbstractC1465Oc abstractC1465Oc = S03.h(abstractC2902ai1.O).X;
        View interopView = abstractC1465Oc != null ? abstractC1465Oc.getInteropView() : null;
        if (interopView != null) {
            return interopView;
        }
        throw new IllegalStateException("Could not fetch interop view".toString());
    }

    public static boolean d(List list) {
        if (list.size() < 2) {
            return false;
        }
        C7409rZ1 c7409rZ1 = (C7409rZ1) list.get(0);
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C7409rZ1 c7409rZ2 = (C7409rZ1) it.next();
                if (c7409rZ2.b != c7409rZ1.b || c7409rZ2.e != c7409rZ1.e || !h(c7409rZ2.c).equals(h(c7409rZ1.c))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static String e(String str, List list) {
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC8011tn2.n(AbstractC5868ln2.s0((String) it.next()).toString(), "Maya")) {
                    return str;
                }
            }
        }
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(AbstractC5868ln2.s0((String) it2.next()).toString().toLowerCase(Locale.ROOT));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        Set setT0 = AbstractC6552oM.t0(arrayList2);
        if (setT0.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (AbstractC4779hj.c(cCharAt)) {
                f(sb2, sb, setT0);
                sb.append(cCharAt);
            } else {
                sb2.append(cCharAt);
            }
        }
        f(sb2, sb, setT0);
        return sb.toString();
    }

    public static final void f(StringBuilder sb, StringBuilder sb2, Set set) {
        if (sb.length() == 0) {
            return;
        }
        sb2.append(set.contains(sb.toString().toLowerCase(Locale.ROOT)) ? "maya" : sb);
        sb.setLength(0);
    }

    public static C7131qW2 g(String str) {
        JSONObject jSONObject = new JSONObject(str);
        Z2 z2 = new Z2(jSONObject.optInt("max_ctx_turns", 6), jSONObject.optInt("max_ctx_pieces", 24), jSONObject.optInt("max_cur_pieces", 64));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("runtime");
        if (jSONObjectOptJSONObject == null) {
            return new C7131qW2(1, new Y2(), z2);
        }
        return new C7131qW2(1, new Y2((float) jSONObjectOptJSONObject.optDouble("low", 0.0f), (float) jSONObjectOptJSONObject.optDouble("high", 2.0f)), z2);
    }

    public static String h(String str) {
        List listD0 = AbstractC5868ln2.d0(str.toLowerCase(Locale.ROOT), new char[]{' ', '\t', '\n', '\r'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.Q(arrayList, " ", null, null, null, 62);
    }
}
