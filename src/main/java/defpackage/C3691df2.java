package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: df2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3691df2 extends AbstractC4226ff2 {
    public final C7739sm2 a;
    public final C4499gg2 b;
    public final List c;
    public final boolean d;

    public C3691df2(C7739sm2 c7739sm2, C4499gg2 c4499gg2, ArrayList arrayList, boolean z) {
        this.a = c7739sm2;
        this.b = c4499gg2;
        this.c = arrayList;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3691df2)) {
            return false;
        }
        C3691df2 c3691df2 = (C3691df2) obj;
        return AbstractC2894ag3.b(this.a, c3691df2.a) && AbstractC2894ag3.b(this.b, c3691df2.b) && AbstractC2894ag3.b(this.c, c3691df2.c) && this.d == c3691df2.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC9355yo2.e(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "Played(step=" + this.a + ", before=" + this.b + ", seats=" + this.c + ", forHim=" + this.d + ")";
    }
}
