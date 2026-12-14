package defpackage;

/* JADX INFO: renamed from: sz1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7790sz1 extends AbstractC8058tz1 {
    public final String a;

    public C7790sz1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7790sz1) && AbstractC2894ag3.b(this.a, ((C7790sz1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Unreachable(text="), this.a, ")");
    }
}
