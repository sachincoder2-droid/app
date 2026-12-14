package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: mF2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5991mF2 {
    public static final C7324rE0 g = new C7324rE0();
    public static volatile C5991mF2 h;
    public final File a;
    public final Object b = new Object();
    public boolean c;
    public volatile boolean d;
    public final C2544Yl2 e;
    public final ZN1 f;

    public C5991mF2(Context context) {
        this.a = new File(context.getFilesDir(), "trends.json");
        C2544Yl2 c2544Yl2A = U63.a(Q50.O);
        this.e = c2544Yl2A;
        this.f = new ZN1(c2544Yl2A);
    }

    public static final void a(C5991mF2 c5991mF2) {
        if (c5991mF2.c) {
            return;
        }
        c5991mF2.c = true;
        try {
            C3440cj c3440cjB = X53.b(c5991mF2.a, new C8840wu(1, 13));
            c5991mF2.d = X53.e(c3440cjB);
            String str = c3440cjB.a;
            if (str == null) {
                return;
            }
            JSONArray jSONArray = new JSONArray(str);
            int i = 0;
            ZB0 zb0O = AbstractC9316yf3.o(0, jSONArray.length());
            ArrayList arrayList = new ArrayList();
            YB0 it = zb0O.iterator();
            while (it.Q) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(it.a());
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(jSONObjectOptJSONObject);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (true) {
                C4385gF2 c4385gF2 = null;
                if (!it2.hasNext()) {
                    break;
                }
                JSONObject jSONObject = (JSONObject) it2.next();
                String strOptString = jSONObject.optString("topic");
                if (!AbstractC8011tn2.o(strOptString)) {
                    c4385gF2 = new C4385gF2(jSONObject.optLong("id"), jSONObject.optLong("businessId"), strOptString, jSONObject.optString("why"), jSONObject.optString("hook"), jSONObject.optString("format"), jSONObject.optString("source"), jSONObject.optLong("fetchedAt"));
                }
                if (c4385gF2 != null) {
                    arrayList2.add(c4385gF2);
                }
            }
            ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                arrayList3.add(Long.valueOf(((C4385gF2) it3.next()).a));
            }
            List listD = C4401gJ2.d(arrayList3);
            if (listD == arrayList3) {
                C2544Yl2 c2544Yl2 = c5991mF2.e;
                c2544Yl2.getClass();
                c2544Yl2.j(null, arrayList2);
                return;
            }
            ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
            for (Object obj : arrayList2) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC6820pM.q();
                    throw null;
                }
                arrayList4.add(C4385gF2.a((C4385gF2) obj, ((Number) listD.get(i)).longValue(), 0L, 0L, 254));
                i = i2;
            }
            c5991mF2.b(arrayList4);
        } catch (Exception unused) {
        }
    }

    public final void b(List list) {
        C2544Yl2 c2544Yl2 = this.e;
        c2544Yl2.getClass();
        c2544Yl2.j(null, list);
        boolean z = this.d;
        boolean zIsEmpty = list.isEmpty();
        if (z && zIsEmpty) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C4385gF2 c4385gF2 = (C4385gF2) it.next();
                jSONArray.put(new JSONObject().put("id", c4385gF2.a).put("businessId", c4385gF2.b).put("topic", c4385gF2.c).put("why", c4385gF2.d).put("hook", c4385gF2.e).put("format", c4385gF2.f).put("source", c4385gF2.g).put("fetchedAt", c4385gF2.h));
            }
            Bb3.o(this.a, jSONArray.toString());
        } catch (Exception unused) {
        }
    }
}
