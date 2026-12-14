package defpackage;

/* JADX INFO: renamed from: lK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5740lK extends Kh3 {
    public final String a;

    public C5740lK(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5740lK) && AbstractC2894ag3.b(this.a, ((C5740lK) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("At(sha="), this.a, ")");
    }
}
