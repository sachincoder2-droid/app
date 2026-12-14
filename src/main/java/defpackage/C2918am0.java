package defpackage;

import java.util.List;

/* JADX INFO: renamed from: am0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2918am0 {
    public final List a;
    public final boolean b;

    public C2918am0(List list, boolean z) {
        this.a = list;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2918am0)) {
            return false;
        }
        C2918am0 c2918am0 = (C2918am0) obj;
        return AbstractC2894ag3.b(this.a, c2918am0.a) && this.b == c2918am0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Tracked(paths=" + this.a + ", complete=" + this.b + ")";
    }
}
