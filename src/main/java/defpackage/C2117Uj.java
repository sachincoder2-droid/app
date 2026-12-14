package defpackage;

/* JADX INFO: renamed from: Uj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2117Uj {
    public final String a;
    public final boolean b;

    public C2117Uj(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2117Uj)) {
            return false;
        }
        C2117Uj c2117Uj = (C2117Uj) obj;
        return AbstractC2894ag3.b(this.a, c2117Uj.a) && this.b == c2117Uj.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Slot(id=" + this.a + ", vision=" + this.b + ")";
    }
}
