package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class W42 {
    public final C8226uc0 a;
    public final C2487Xx1 b;
    public final List c;
    public final C5320jk2 d;
    public final String e;

    public W42(C8226uc0 c8226uc0, C2487Xx1 c2487Xx1, List list, C5320jk2 c5320jk2, String str) {
        this.a = c8226uc0;
        this.b = c2487Xx1;
        this.c = list;
        this.d = c5320jk2;
        this.e = str;
    }

    public final int a() {
        List list = this.c;
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((C0119Bd0) it.next()).a == 1 && (i = i + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
        }
        return i;
    }

    public final int b() {
        List list = this.c;
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((C0119Bd0) it.next()).a == 3 && (i = i + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
        }
        return i;
    }

    public final int c() {
        List list = this.c;
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((C0119Bd0) it.next()).a == 2 && (i = i + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
        }
        return i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W42)) {
            return false;
        }
        W42 w42 = (W42) obj;
        return AbstractC2894ag3.b(this.a, w42.a) && AbstractC2894ag3.b(this.b, w42.b) && AbstractC2894ag3.b(this.c, w42.c) && AbstractC2894ag3.b(this.d, w42.d) && AbstractC2894ag3.b(this.e, w42.e);
    }

    public final int hashCode() {
        int iE = AbstractC9355yo2.e(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
        C5320jk2 c5320jk2 = this.d;
        return this.e.hashCode() + ((iE + (c5320jk2 == null ? 0 : c5320jk2.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SeoReport(fetch=");
        sb.append(this.a);
        sb.append(", page=");
        sb.append(this.b);
        sb.append(", findings=");
        sb.append(this.c);
        sb.append(", speed=");
        sb.append(this.d);
        sb.append(", measuredOn=");
        return NK.h(sb, this.e, ")");
    }
}
