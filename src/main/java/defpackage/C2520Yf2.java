package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Yf2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2520Yf2 {
    public final C4499gg2 a;
    public final List b;
    public final List c;
    public final boolean d;

    public C2520Yf2(C4499gg2 c4499gg2, ArrayList arrayList, ArrayList arrayList2, boolean z) {
        this.a = c4499gg2;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2520Yf2)) {
            return false;
        }
        C2520Yf2 c2520Yf2 = (C2520Yf2) obj;
        return AbstractC2894ag3.b(this.a, c2520Yf2.a) && AbstractC2894ag3.b(this.b, c2520Yf2.b) && AbstractC2894ag3.b(this.c, c2520Yf2.c) && this.d == c2520Yf2.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC9355yo2.e(this.c, AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "Replayed(state=" + this.a + ", steps=" + this.b + ", moves=" + this.c + ", ok=" + this.d + ")";
    }
}
