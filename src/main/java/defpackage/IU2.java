package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class IU2 {
    public final KU2 a;
    public final List b;

    public IU2(KU2 ku2, ArrayList arrayList) {
        this.a = ku2;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IU2)) {
            return false;
        }
        IU2 iu2 = (IU2) obj;
        return this.a == iu2.a && AbstractC2894ag3.b(this.b, iu2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Work(page=");
        sb.append(this.a);
        sb.append(", evidence=");
        return AbstractC3708dj.m(sb, this.b, ")");
    }
}
