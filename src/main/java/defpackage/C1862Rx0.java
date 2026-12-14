package defpackage;

/* JADX INFO: renamed from: Rx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1862Rx0 extends AbstractC2694Zx0 {
    public final String a;

    public C1862Rx0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1862Rx0) && AbstractC2894ag3.b(this.a, ((C1862Rx0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("AlreadyThere(location="), this.a, ")");
    }
}
