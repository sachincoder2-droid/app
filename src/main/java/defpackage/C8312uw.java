package defpackage;

/* JADX INFO: renamed from: uw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8312uw extends AbstractC8580vw {
    public final String a;

    public C8312uw(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8312uw) && AbstractC2894ag3.b(this.a, ((C8312uw) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("NoNotification(otherApps="), this.a, ")");
    }
}
