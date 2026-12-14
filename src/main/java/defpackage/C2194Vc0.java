package defpackage;

/* JADX INFO: renamed from: Vc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2194Vc0 extends AbstractC2402Xc0 {
    public final String a;

    public C2194Vc0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2194Vc0) && AbstractC2894ag3.b(this.a, ((C2194Vc0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Fail(error="), this.a, ")");
    }
}
