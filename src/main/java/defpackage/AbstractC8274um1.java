package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: um1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8274um1 {
    public C1503Ol1 a;
    public boolean b;

    public abstract AbstractC2439Xl1 a();

    public final C1503Ol1 b() {
        C1503Ol1 c1503Ol1 = this.a;
        if (c1503Ol1 != null) {
            return c1503Ol1;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached".toString());
    }

    public AbstractC2439Xl1 c(AbstractC2439Xl1 abstractC2439Xl1) {
        return abstractC2439Xl1;
    }

    public void d(List list, C4793hm1 c4793hm1) {
        C8767wd0 c8767wd0 = new C8767wd0(new C9035xd0(new HE2(new C0554Fi(list, 1), new C8006tm1(this, c4793hm1)), false, C5395k22.a0));
        while (c8767wd0.hasNext()) {
            b().f((C1192Ll1) c8767wd0.next());
        }
    }

    public void e(C1192Ll1 c1192Ll1, boolean z) {
        List list = (List) b().e.O.getValue();
        if (!list.contains(c1192Ll1)) {
            throw new IllegalStateException(("popBackStack was called with " + c1192Ll1 + " which does not exist in back stack " + list).toString());
        }
        ListIterator listIterator = list.listIterator(list.size());
        C1192Ll1 c1192Ll2 = null;
        while (f()) {
            c1192Ll2 = (C1192Ll1) listIterator.previous();
            if (AbstractC2894ag3.b(c1192Ll2, c1192Ll1)) {
                break;
            }
        }
        if (c1192Ll2 != null) {
            b().c(c1192Ll2, z);
        }
    }

    public boolean f() {
        return true;
    }
}
