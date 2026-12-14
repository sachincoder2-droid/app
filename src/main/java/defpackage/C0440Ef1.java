package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: renamed from: Ef1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0440Ef1 {
    public final LinkedHashMap a;
    public int b;

    public C0440Ef1(int i) {
        switch (i) {
            case 1:
                this.a = new LinkedHashMap();
                break;
            default:
                this.b = 20;
                this.a = new LinkedHashMap();
                break;
        }
    }

    public synchronized List a() {
        List listK0;
        listK0 = AbstractC6552oM.k0(this.a.values(), new C6793pF0(22));
        this.a.clear();
        return listK0;
    }

    public void b(String str, String str2) {
        LinkedHashMap linkedHashMap = this.a;
        ED0 ed0 = (ED0) linkedHashMap.get(str);
        if (ed0 == null || ed0.f.P) {
            return;
        }
        linkedHashMap.put(str, ED0.a(ed0, null, null, false, null, null, HD0.X, null, 0L, 0L, str2, 479));
    }

    public ED0 c(String str) {
        Object next;
        LinkedHashMap linkedHashMap = this.a;
        ED0 ed0 = (ED0) linkedHashMap.get(str);
        if (ed0 != null) {
            return ed0;
        }
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (AbstractC2894ag3.b(((ED0) next).b, str)) {
                return (ED0) next;
            }
        }
        next = null;
        return (ED0) next;
    }

    public void d(C1662Pz0 c1662Pz0, long j) {
        LinkedHashMap linkedHashMap = this.a;
        String str = c1662Pz0.a;
        if (((ED0) linkedHashMap.get(str)) != null) {
            return;
        }
        HD0 hd0 = HD0.S;
        long jI = (((long) AbstractC9316yf3.i(c1662Pz0.e, 0, 120)) * 1000) + j;
        String str2 = c1662Pz0.c;
        String str3 = c1662Pz0.a;
        linkedHashMap.put(str, new ED0(str3, str3, false, c1662Pz0.b, str2, hd0, (String) null, j, jI, 576));
    }

    public ED0 e(String str, long j, String str2, String str3) {
        HD0.Q.getClass();
        HD0 hd0S = GD0.s(str2);
        LinkedHashMap linkedHashMap = this.a;
        if (hd0S == null) {
            return (ED0) linkedHashMap.get(str);
        }
        ED0 ed0 = (ED0) linkedHashMap.get(str);
        if (ed0 == null) {
            ED0 ed1 = new ED0(str, str, true, new XI1("", ""), "", hd0S, str3, j, j + 120000, 512);
            linkedHashMap.put(str, ed1);
            return ed1;
        }
        if (ed0.f.P) {
            return ed0;
        }
        ED0 ed0A = ED0.a(ed0, null, null, false, null, null, hd0S, str3 == null ? ed0.g : str3, 0L, 0L, null, 927);
        linkedHashMap.put(str, ed0A);
        return ed0A;
    }
}
