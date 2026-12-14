package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: zs1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9638zs1 implements InterfaceC0492Es1 {
    public final C7325rE1 a;
    public final List b;

    public C9638zs1(C7325rE1 c7325rE1, ArrayList arrayList) {
        this.a = c7325rE1;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9638zs1)) {
            return false;
        }
        C9638zs1 c9638zs1 = (C9638zs1) obj;
        return AbstractC2894ag3.b(this.a, c9638zs1.a) && AbstractC2894ag3.b(this.b, c9638zs1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Incomplete(bundle=" + this.a + ", missing=" + this.b + ")";
    }
}
