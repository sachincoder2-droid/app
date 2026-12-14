package defpackage;

/* JADX INFO: renamed from: Te, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1993Te {
    public final String a;

    public C1993Te(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1993Te) && AbstractC2894ag3.b(this.a, ((C1993Te) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Outside(path="), this.a, ")");
    }
}
