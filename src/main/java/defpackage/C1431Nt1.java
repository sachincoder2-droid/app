package defpackage;

/* JADX INFO: renamed from: Nt1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1431Nt1 {
    public final String a;

    public C1431Nt1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1431Nt1) && AbstractC2894ag3.b(this.a, ((C1431Nt1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6079mb1.g(new StringBuilder("OpaqueKey(key="), this.a, ')');
    }
}
