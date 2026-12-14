package defpackage;

/* JADX INFO: renamed from: Ip1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0896Ip1 extends AbstractC1104Kp1 {
    public final String a;

    public C0896Ip1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0896Ip1) && AbstractC2894ag3.b(this.a, ((C0896Ip1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Fetch(id="), this.a, ")");
    }
}
