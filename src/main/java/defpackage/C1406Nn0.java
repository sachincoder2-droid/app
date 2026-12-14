package defpackage;

/* JADX INFO: renamed from: Nn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1406Nn0 extends AbstractC1718Qn0 {
    public final String a;

    public C1406Nn0(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1406Nn0) && AbstractC2894ag3.b(this.a, ((C1406Nn0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Failed(reason="), this.a, ")");
    }
}
