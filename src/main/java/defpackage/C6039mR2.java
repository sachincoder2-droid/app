package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: mR2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6039mR2 {
    public static final C7324rE0 g = new C7324rE0();
    public static volatile C6039mR2 h;
    public final File a;
    public boolean d;
    public boolean e;
    public final Object b = new Object();
    public ArrayList c = new ArrayList();
    public long f = 1;

    public C6039mR2(File file) {
        this.a = file;
    }

    public final ArrayList a(long j) {
        ArrayList arrayList;
        synchronized (this.b) {
            b();
            ArrayList arrayList2 = this.c;
            arrayList = new ArrayList();
            for (Object obj : arrayList2) {
                if (!(j >= ((ZQ2) obj).h)) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public final void b() throws JSONException {
        if (this.d) {
            return;
        }
        this.d = true;
        C3440cj c3440cjB = X53.b(this.a, C7091qM2.l0);
        this.e = X53.e(c3440cjB);
        String str = c3440cjB.a;
        List<ZQ2> listC = str != null ? Xf3.c(str) : null;
        if (listC == null) {
            listC = Q50.O;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList(listC.size());
        Iterator it = listC.iterator();
        long jMax = 0;
        while (it.hasNext()) {
            jMax = Math.max(jMax, ((ZQ2) it.next()).a);
        }
        boolean z = false;
        for (ZQ2 zq2 : listC) {
            if (hashSet.add(Long.valueOf(zq2.a))) {
                arrayList.add(zq2);
            } else {
                jMax++;
                arrayList.add(ZQ2.a(zq2, jMax, 0L, 1022));
                z = true;
            }
        }
        this.c = arrayList;
        this.f = jMax + 1;
        if (z) {
            c();
        }
    }

    public final void c() throws JSONException {
        boolean z = this.e;
        boolean zIsEmpty = this.c.isEmpty();
        if (z && zIsEmpty) {
            return;
        }
        ArrayList<ZQ2> arrayList = this.c;
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        for (ZQ2 zq2 : arrayList) {
            zq2.getClass();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", zq2.a);
            jSONObject2.put("kind", zq2.b.O);
            jSONObject2.put("what", zq2.c);
            jSONObject2.put("needle", zq2.d);
            jSONObject2.put("app", zq2.e);
            jSONObject2.put("say", zq2.f);
            jSONObject2.put("createdAt", zq2.g);
            jSONObject2.put("expiresAt", zq2.h);
            jSONObject2.put("once", zq2.i);
            jSONObject2.put("firedAt", zq2.j);
            jSONArray.put(jSONObject2);
        }
        Bb3.o(this.a, jSONObject.put("watches", jSONArray).toString());
    }
}
