package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: bC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3032bC {
    public final C8387vC a;
    public final boolean b;
    public final List c;
    public final C8387vC d;

    public C3032bC(C8387vC c8387vC, boolean z, ArrayList arrayList, C8387vC c8387vC2) {
        this.a = c8387vC;
        this.b = z;
        this.c = arrayList;
        this.d = c8387vC2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3032bC)) {
            return false;
        }
        C3032bC c3032bC = (C3032bC) obj;
        return AbstractC2894ag3.b(this.a, c3032bC.a) && this.b == c3032bC.b && AbstractC2894ag3.b(this.c, c3032bC.c) && AbstractC2894ag3.b(this.d, c3032bC.d);
    }

    public final int hashCode() {
        int iE = AbstractC9355yo2.e(this.c, AbstractC7055qD2.i(this.a.hashCode() * 31, 31, this.b), 31);
        C8387vC c8387vC = this.d;
        return iE + (c8387vC == null ? 0 : c8387vC.hashCode());
    }

    public final String toString() {
        return "Replayed(state=" + this.a + ", ok=" + this.b + ", shots=" + this.c + ", before=" + this.d + ")";
    }
}
