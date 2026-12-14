package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: rT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7383rT extends AbstractC0834Ia {
    public final List c;
    public final List d;

    public C7383rT(ArrayList arrayList, List list) {
        this.c = list;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7383rT)) {
            return false;
        }
        C7383rT c7383rT = (C7383rT) obj;
        return AbstractC2894ag3.b(this.c, c7383rT.c) && AbstractC2894ag3.b(this.d, c7383rT.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + (this.c.hashCode() * 31);
    }

    public final String toString() {
        return "Parsed(items=" + this.c + ", dropped=" + this.d + ")";
    }
}
