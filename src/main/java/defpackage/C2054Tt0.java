package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: Tt0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2054Tt0 implements InterfaceC2158Ut0 {
    public final String a;
    public final Map b;

    public C2054Tt0(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2054Tt0)) {
            return false;
        }
        C2054Tt0 c2054Tt0 = (C2054Tt0) obj;
        return AbstractC2894ag3.b(this.a, c2054Tt0.a) && AbstractC2894ag3.b(this.b, c2054Tt0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ok(state=" + this.a + ", all=" + this.b + ")";
    }
}
