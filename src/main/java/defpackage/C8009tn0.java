package defpackage;

/* JADX INFO: renamed from: tn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8009tn0 {
    public final String a;
    public final boolean b;

    public C8009tn0(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8009tn0)) {
            return false;
        }
        C8009tn0 c8009tn0 = (C8009tn0) obj;
        return AbstractC2894ag3.b(this.a, c8009tn0.a) && this.b == c8009tn0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Recommended(text=" + this.a + ", onIt=" + this.b + ")";
    }
}
