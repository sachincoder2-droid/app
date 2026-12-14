package defpackage;

import android.os.Bundle;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: bm1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC7738sm1("navigation")
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lbm1;", "Lum1;", "LZl1;", "navigation-common_release"}, k = 1, mv = {1, 8, 0})
public class C3187bm1 extends AbstractC8274um1 {
    public final C8542vm1 c;

    public C3187bm1(C8542vm1 c8542vm1) {
        this.c = c8542vm1;
    }

    @Override // defpackage.AbstractC8274um1
    public final void d(List list, C4793hm1 c4793hm1) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1192Ll1 c1192Ll1 = (C1192Ll1) it.next();
            C2647Zl1 c2647Zl1 = (C2647Zl1) c1192Ll1.P;
            Bundle bundleG = c1192Ll1.g();
            int i = c2647Zl1.Y;
            String str = c2647Zl1.a0;
            if (i == 0 && str == null) {
                StringBuilder sb = new StringBuilder("no start destination defined via app:startDestination for ");
                int i2 = c2647Zl1.U;
                sb.append(i2 != 0 ? String.valueOf(i2) : "the root navigation");
                throw new IllegalStateException(sb.toString().toString());
            }
            AbstractC2439Xl1 abstractC2439Xl1K = str != null ? c2647Zl1.k(str, false) : c2647Zl1.j(i, false);
            if (abstractC2439Xl1K == null) {
                if (c2647Zl1.Z == null) {
                    String strValueOf = c2647Zl1.a0;
                    if (strValueOf == null) {
                        strValueOf = String.valueOf(c2647Zl1.Y);
                    }
                    c2647Zl1.Z = strValueOf;
                }
                throw new IllegalArgumentException(AbstractC6079mb1.e("navigation destination ", c2647Zl1.Z, " is not a direct child of this NavGraph"));
            }
            AbstractC8274um1 abstractC8274um1B = this.c.b(abstractC2439Xl1K.O);
            C1503Ol1 c1503Ol1B = b();
            Bundle bundleE = abstractC2439Xl1K.e(bundleG);
            C3454cm1 c3454cm1 = c1503Ol1B.h;
            abstractC8274um1B.d(Collections.singletonList(C6718oz0.i(c3454cm1.a, abstractC2439Xl1K, bundleE, c3454cm1.g(), c3454cm1.p)), c4793hm1);
        }
    }

    @Override // defpackage.AbstractC8274um1
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public C2647Zl1 a() {
        return new C2647Zl1(this);
    }
}
