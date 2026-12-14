package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: rE1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7325rE1 {
    public final String a;
    public final String b;
    public final List c;
    public final P60 d;
    public final InterfaceC1551Ox1 e;
    public final Set f;
    public final long g;

    public C7325rE1(String str, String str2, ArrayList arrayList, P60 p60, InterfaceC1551Ox1 interfaceC1551Ox1) {
        this.a = str;
        this.b = str2;
        this.c = arrayList;
        this.d = p60;
        this.e = interfaceC1551Ox1;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C7058qE1 c7058qE1 = (C7058qE1) it.next();
            List list = AbstractC1136Kx1.a;
            String str3 = c7058qE1.a;
            String str4 = null;
            str3 = AbstractC8011tn2.u(str3, "voice/", false) ? str3 : null;
            if (str3 != null) {
                String strX = AbstractC5868ln2.X("voice/", str3);
                if (strX.length() > 0) {
                    str4 = strX;
                }
            }
            if (str4 != null) {
                arrayList2.add(str4);
            }
        }
        this.f = AbstractC6552oM.t0(arrayList2);
        Iterator it2 = this.c.iterator();
        long j = 0;
        while (it2.hasNext()) {
            j += ((C7058qE1) it2.next()).c;
        }
        this.g = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7325rE1)) {
            return false;
        }
        C7325rE1 c7325rE1 = (C7325rE1) obj;
        return AbstractC2894ag3.b(this.a, c7325rE1.a) && AbstractC2894ag3.b(this.b, c7325rE1.b) && AbstractC2894ag3.b(this.c, c7325rE1.c) && AbstractC2894ag3.b(this.d, c7325rE1.d) && AbstractC2894ag3.b(this.e, c7325rE1.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + AbstractC9355yo2.e(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31)) * 31);
    }

    public final String toString() {
        return "PlainBundle(id=" + this.a + ", label=" + this.b + ", files=" + this.c + ", engine=" + this.d + ", tone=" + this.e + ")";
    }
}
