package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: nr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6418nr0 implements InterfaceC6686or0 {
    public final Map a;

    public C6418nr0(FU0 fu0) {
        this.a = fu0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6418nr0) && AbstractC2894ag3.b(this.a, ((C6418nr0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ok(all=" + this.a + ")";
    }
}
