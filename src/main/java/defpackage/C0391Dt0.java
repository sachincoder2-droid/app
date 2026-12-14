package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: Dt0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0391Dt0 {
    public final String a;
    public final Map b;

    public C0391Dt0(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0391Dt0)) {
            return false;
        }
        C0391Dt0 c0391Dt0 = (C0391Dt0) obj;
        return AbstractC2894ag3.b(this.a, c0391Dt0.a) && AbstractC2894ag3.b(this.b, c0391Dt0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Changed(id=" + this.a + ", states=" + this.b + ")";
    }
}
