package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: Zi0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2634Zi0 {
    public final String a;
    public final Map b;

    public C2634Zi0(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2634Zi0)) {
            return false;
        }
        C2634Zi0 c2634Zi0 = (C2634Zi0) obj;
        return AbstractC2894ag3.b(this.a, c2634Zi0.a) && AbstractC2894ag3.b(this.b, c2634Zi0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Index(model=" + this.a + ", photos=" + this.b + ")";
    }
}
