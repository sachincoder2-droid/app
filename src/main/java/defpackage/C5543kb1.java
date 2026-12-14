package defpackage;

/* JADX INFO: renamed from: kb1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5543kb1 extends G03 {
    public final String b;

    public C5543kb1(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5543kb1) && AbstractC2894ag3.b(this.b, ((C5543kb1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Pinned(note="), this.b, ")");
    }
}
