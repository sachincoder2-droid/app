package defpackage;

/* JADX INFO: renamed from: bc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3140bc1 implements InterfaceC6084mc1 {
    public final String a;

    public C3140bc1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3140bc1) && AbstractC2894ag3.b(this.a, ((C3140bc1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("LicenceRefused(error="), this.a, ")");
    }
}
