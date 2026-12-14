package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: Wb1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2295Wb1 {
    public final Map a;
    public final List b;

    public C2295Wb1(LinkedHashMap linkedHashMap, ArrayList arrayList) {
        this.a = linkedHashMap;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2295Wb1)) {
            return false;
        }
        C2295Wb1 c2295Wb1 = (C2295Wb1) obj;
        return AbstractC2894ag3.b(this.a, c2295Wb1.a) && AbstractC2894ag3.b(this.b, c2295Wb1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Hostable(files=" + this.a + ", left=" + this.b + ")";
    }
}
