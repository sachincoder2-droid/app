package defpackage;

/* JADX INFO: renamed from: tw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8044tw extends AbstractC8580vw {
    public final String a;

    public C8044tw(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8044tw) && AbstractC2894ag3.b(this.a, ((C8044tw) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("NoButton(seen="), this.a, ")");
    }
}
