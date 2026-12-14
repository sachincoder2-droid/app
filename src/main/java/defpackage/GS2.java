package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class GS2 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final List f;
    public final List g;
    public final int h;

    public GS2(String str, String str2, String str3, String str4, String str5, List list, List list2, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = list;
        this.g = list2;
        this.h = i;
    }

    public final ArrayList a(C4973iS2 c4973iS2) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f) {
            if (((C4973iS2) obj).b()) {
                arrayList.add(obj);
            }
        }
        int i = c4973iS2.t;
        if (i < 0) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((C4973iS2) obj2).t == i) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    public final String b() {
        Set set = AbstractC6043mS2.a;
        return AbstractC6043mS2.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GS2)) {
            return false;
        }
        GS2 gs2 = (GS2) obj;
        return AbstractC2894ag3.b(this.a, gs2.a) && AbstractC2894ag3.b(this.b, gs2.b) && AbstractC2894ag3.b(this.c, gs2.c) && AbstractC2894ag3.b(this.d, gs2.d) && AbstractC2894ag3.b(this.e, gs2.e) && AbstractC2894ag3.b(this.f, gs2.f) && AbstractC2894ag3.b(this.g, gs2.g) && this.h == gs2.h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.h) + AbstractC9355yo2.e(this.g, AbstractC9355yo2.e(this.f, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WebSnapshot(url=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", page=");
        sb.append(this.c);
        sb.append(", ready=");
        sb.append(this.d);
        sb.append(", text=");
        sb.append(this.e);
        sb.append(", elements=");
        sb.append(this.f);
        sb.append(", forms=");
        sb.append(this.g);
        sb.append(", frames=");
        return AbstractC3708dj.l(sb, this.h, ")");
    }
}
