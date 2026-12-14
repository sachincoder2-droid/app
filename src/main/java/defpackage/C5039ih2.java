package defpackage;

/* JADX INFO: renamed from: ih2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5039ih2 extends V03 {
    public final String d;

    public C5039ih2(String str) {
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5039ih2) && AbstractC2894ag3.b(this.d, ((C5039ih2) obj).d);
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Route(message="), this.d, ")");
    }
}
