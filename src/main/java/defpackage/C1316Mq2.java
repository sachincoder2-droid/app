package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: Mq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1316Mq2 {
    public final List a;
    public final Map b;

    public C1316Mq2(ArrayList arrayList, HashMap map) {
        this.a = arrayList;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1316Mq2)) {
            return false;
        }
        C1316Mq2 c1316Mq2 = (C1316Mq2) obj;
        return AbstractC2894ag3.b(this.a, c1316Mq2.a) && AbstractC2894ag3.b(this.b, c1316Mq2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Plan(pushes=" + this.a + ", known=" + this.b + ")";
    }
}
