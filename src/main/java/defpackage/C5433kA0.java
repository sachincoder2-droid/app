package defpackage;

/* JADX INFO: renamed from: kA0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5433kA0 extends AbstractC6905pf3 {
    public final String a;

    public C5433kA0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5433kA0) && AbstractC2894ag3.b(this.a, ((C5433kA0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Unreachable(cause="), this.a, ")");
    }
}
