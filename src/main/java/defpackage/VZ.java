package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC7738sm1("dialog")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LVZ;", "Lum1;", "LUZ;", "<init>", "()V", "navigation-compose_release"}, k = 1, mv = {1, 8, 0})
public final class VZ extends AbstractC8274um1 {
    @Override // defpackage.AbstractC8274um1
    public final AbstractC2439Xl1 a() {
        return new UZ(this, AbstractC6828pO.a);
    }

    @Override // defpackage.AbstractC8274um1
    public final void d(List list, C4793hm1 c4793hm1) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b().f((C1192Ll1) it.next());
        }
    }

    @Override // defpackage.AbstractC8274um1
    public final void e(C1192Ll1 c1192Ll1, boolean z) {
        b().e(c1192Ll1, z);
        int iM = AbstractC6552oM.M((Iterable) b().f.O.getValue(), c1192Ll1);
        int i = 0;
        for (Object obj : (Iterable) b().f.O.getValue()) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            C1192Ll1 c1192Ll2 = (C1192Ll1) obj;
            if (i > iM) {
                b().b(c1192Ll2);
            }
            i = i2;
        }
    }
}
