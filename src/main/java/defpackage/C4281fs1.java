package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: fs1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4281fs1 implements InterfaceC5084is1 {
    public final List a;

    public C4281fs1(ArrayList arrayList) {
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4281fs1) && AbstractC2894ag3.b(this.a, ((C4281fs1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC3708dj.m(new StringBuilder("Lines(segments="), this.a, ")");
    }
}
