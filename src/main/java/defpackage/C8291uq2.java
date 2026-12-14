package defpackage;

/* JADX INFO: renamed from: uq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8291uq2 extends AbstractC0069Aq2 {
    public final String a;

    public C8291uq2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8291uq2) && AbstractC2894ag3.b(this.a, ((C8291uq2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Done(via="), this.a, ")");
    }
}
