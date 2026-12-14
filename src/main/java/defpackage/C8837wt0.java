package defpackage;

/* JADX INFO: renamed from: wt0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8837wt0 implements InterfaceC9373yt0 {
    public final String a;

    public C8837wt0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8837wt0) && AbstractC2894ag3.b(this.a, ((C8837wt0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Weak(why="), this.a, ")");
    }
}
