package defpackage;

/* JADX INFO: renamed from: Ol0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1502Ol0 extends Pa3 {
    public final String a;

    public C1502Ol0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1502Ol0) && AbstractC2894ag3.b(this.a, ((C1502Ol0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("At(sha="), this.a, ")");
    }
}
