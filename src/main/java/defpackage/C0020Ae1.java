package defpackage;

/* JADX INFO: renamed from: Ae1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0020Ae1 extends AbstractC0124Be1 {
    public final String a;

    public C0020Ae1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0020Ae1) && AbstractC2894ag3.b(this.a, ((C0020Ae1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Refused(reason="), this.a, ")");
    }
}
