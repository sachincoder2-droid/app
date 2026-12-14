package defpackage;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class YK2 implements InterfaceC0064Ap1 {
    public final /* synthetic */ C3338cL2 a;

    public YK2(C3338cL2 c3338cL2) {
        this.a = c3338cL2;
    }

    @Override // defpackage.InterfaceC0064Ap1
    public final void a(Throwable th) {
    }

    @Override // defpackage.InterfaceC0064Ap1
    public final void b(Object obj) {
        C8272um c8272um = (C8272um) obj;
        if (c8272um == null) {
            throw new IllegalArgumentException("StreamInfo can't be null");
        }
        C3338cL2 c3338cL2 = this.a;
        if (c3338cL2.s == 3) {
            return;
        }
        Objects.toString(c3338cL2.o);
        c8272um.toString();
        C8272um c8272um2 = c3338cL2.o;
        c3338cL2.o = c8272um;
        C8540vm c8540vm = c3338cL2.g;
        c8540vm.getClass();
        int i = c8272um2.a;
        Set set = C8272um.e;
        boolean zContains = set.contains(Integer.valueOf(i));
        int i2 = c8272um.a;
        if ((!zContains && !set.contains(Integer.valueOf(i2)) && i != i2) || (c3338cL2.x && c8272um2.c != null && c8272um.c == null)) {
            String strE = c3338cL2.e();
            C3606dL2 c3606dL2 = (C3606dL2) c3338cL2.f;
            C8540vm c8540vm2 = c3338cL2.g;
            c8540vm2.getClass();
            c3338cL2.I(strE, c3606dL2, c8540vm2);
            return;
        }
        int i3 = c8272um2.a;
        if ((i3 != -1 && i2 == -1) || (i3 == -1 && i2 != -1)) {
            c3338cL2.E(c3338cL2.p, c8272um, c8540vm);
            c3338cL2.B(c3338cL2.p.d());
            c3338cL2.o();
        } else if (c8272um2.b != c8272um.b) {
            c3338cL2.E(c3338cL2.p, c8272um, c8540vm);
            c3338cL2.B(c3338cL2.p.d());
            Iterator it = c3338cL2.a.iterator();
            while (it.hasNext()) {
                ((InterfaceC1657Py) it.next()).n(c3338cL2);
            }
        }
    }
}
