package defpackage;

/* JADX INFO: renamed from: Ml0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1294Ml0 extends Ma3 {
    public final String a;

    public C1294Ml0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1294Ml0) && AbstractC2894ag3.b(this.a, ((C1294Ml0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Failed(why="), this.a, ")");
    }
}
