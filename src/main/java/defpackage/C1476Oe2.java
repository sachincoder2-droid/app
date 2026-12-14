package defpackage;

/* JADX INFO: renamed from: Oe2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1476Oe2 extends AbstractC1580Pe2 {
    public final String a;

    public C1476Oe2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1476Oe2) && AbstractC2894ag3.b(this.a, ((C1476Oe2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Ok(messageId="), this.a, ")");
    }
}
