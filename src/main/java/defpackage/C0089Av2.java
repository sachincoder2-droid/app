package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Av2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0089Av2 extends AbstractC0297Cv2 {
    public final File a;
    public final List b;
    public final List c;
    public final int d;

    public C0089Av2(File file, ArrayList arrayList, ArrayList arrayList2, int i) {
        this.a = file;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0089Av2)) {
            return false;
        }
        C0089Av2 c0089Av2 = (C0089Av2) obj;
        return AbstractC2894ag3.b(this.a, c0089Av2.a) && AbstractC2894ag3.b(this.b, c0089Av2.b) && AbstractC2894ag3.b(this.c, c0089Av2.c) && this.d == c0089Av2.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + AbstractC9355yo2.e(this.c, AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "Ok(dir=" + this.a + ", files=" + this.b + ", mimes=" + this.c + ", skipped=" + this.d + ")";
    }
}
