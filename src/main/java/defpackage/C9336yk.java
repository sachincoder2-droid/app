package defpackage;

/* JADX INFO: renamed from: yk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9336yk extends AbstractC9604zk {
    public final String a;

    public C9336yk(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9336yk) && AbstractC2894ag3.b(this.a, ((C9336yk) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Text(raw="), this.a, ")");
    }
}
