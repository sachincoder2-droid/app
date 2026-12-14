package defpackage;

import javax.crypto.Mac;

/* JADX INFO: renamed from: Hd0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0743Hd0 {
    public final Mac a;

    public C0743Hd0(Mac mac) {
        this.a = mac;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0743Hd0) && AbstractC2894ag3.b(this.a, ((C0743Hd0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ready(mac=" + this.a + ")";
    }
}
