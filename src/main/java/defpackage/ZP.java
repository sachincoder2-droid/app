package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC7738sm1("composable")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LZP;", "Lum1;", "LYP;", "<init>", "()V", "navigation-compose_release"}, k = 1, mv = {1, 8, 0})
public final class ZP extends AbstractC8274um1 {
    public final C9126xy1 c = T03.h(Boolean.FALSE, H53.Y);

    @Override // defpackage.AbstractC8274um1
    public final AbstractC2439Xl1 a() {
        return new YP(this, AbstractC5756lO.a);
    }

    @Override // defpackage.AbstractC8274um1
    public final void d(List list, C4793hm1 c4793hm1) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1192Ll1 c1192Ll1 = (C1192Ll1) it.next();
            C1503Ol1 c1503Ol1B = b();
            C2544Yl2 c2544Yl2 = c1503Ol1B.c;
            Iterable iterable = (Iterable) c2544Yl2.getValue();
            boolean z = iterable instanceof Collection;
            ZN1 zn1 = c1503Ol1B.e;
            if (!z || !((Collection) iterable).isEmpty()) {
                Iterator it2 = iterable.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((C1192Ll1) it2.next()) == c1192Ll1) {
                            Iterable iterable2 = (Iterable) zn1.O.getValue();
                            if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                                Iterator it3 = iterable2.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        if (((C1192Ll1) it3.next()) == c1192Ll1) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            C1192Ll1 c1192Ll2 = (C1192Ll1) AbstractC6552oM.S((List) zn1.O.getValue());
            if (c1192Ll2 != null) {
                c2544Yl2.j(null, B52.h((Set) c2544Yl2.getValue(), c1192Ll2));
            }
            c2544Yl2.j(null, B52.h((Set) c2544Yl2.getValue(), c1192Ll1));
            c1503Ol1B.f(c1192Ll1);
        }
        this.c.setValue(Boolean.FALSE);
    }

    @Override // defpackage.AbstractC8274um1
    public final void e(C1192Ll1 c1192Ll1, boolean z) {
        b().e(c1192Ll1, z);
        this.c.setValue(Boolean.TRUE);
    }
}
