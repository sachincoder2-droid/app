package defpackage;

/* JADX INFO: renamed from: v10, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8335v10 extends AbstractC2735a53 {
    public final String b;

    public C8335v10(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8335v10) && AbstractC2894ag3.b(this.b, ((C8335v10) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Sent(at="), this.b, ")");
    }
}
