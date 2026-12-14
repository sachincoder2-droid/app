package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: am1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2919am1 {
    public final AbstractC8274um1 a;
    public final int b;
    public final String c;
    public final LinkedHashMap d;
    public final ArrayList e;
    public final LinkedHashMap f;
    public final C8542vm1 g;
    public final String h;
    public final ArrayList i;

    public C2919am1(C8542vm1 c8542vm1, String str) {
        c8542vm1.getClass();
        this.a = c8542vm1.b(AbstractC4887i73.d(C3187bm1.class));
        this.b = -1;
        this.c = str;
        this.d = new LinkedHashMap();
        this.e = new ArrayList();
        this.f = new LinkedHashMap();
        this.i = new ArrayList();
        this.g = c8542vm1;
        this.h = "home";
    }

    public final AbstractC2439Xl1 a() {
        AbstractC2439Xl1 abstractC2439Xl1A = this.a.a();
        abstractC2439Xl1A.Q = null;
        Iterator it = this.d.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            AbstractC9355yo2.m(entry.getValue());
            throw null;
        }
        Iterator it2 = this.e.iterator();
        while (it2.hasNext()) {
            abstractC2439Xl1A.d((C2127Ul1) it2.next());
        }
        Iterator it3 = this.f.entrySet().iterator();
        if (it3.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it3.next();
            ((Number) entry2.getKey()).intValue();
            AbstractC9355yo2.m(entry2.getValue());
            throw null;
        }
        String str = this.c;
        if (str != null) {
            abstractC2439Xl1A.i(str);
        }
        int i = this.b;
        if (i != -1) {
            abstractC2439Xl1A.U = i;
        }
        return abstractC2439Xl1A;
    }
}
