package defpackage;

/* JADX INFO: renamed from: Wm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2337Wm {
    public final String a;

    public C2337Wm(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2337Wm) && AbstractC2894ag3.b(this.a, ((C2337Wm) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Unreachable(reason="), this.a, ")");
    }
}
