package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: vG2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8406vG2 implements InterfaceC5041ii {
    public final Object a;
    public final ArrayList b = new ArrayList();
    public Object c;

    public C8406vG2(Object obj) {
        this.a = obj;
        this.c = obj;
    }

    @Override // defpackage.InterfaceC5041ii
    public final void a(int i, Object obj) {
        ((HI0) this.c).x(i, (HI0) obj);
    }

    @Override // defpackage.InterfaceC5041ii
    public final void b(Object obj) {
        this.b.add(this.c);
        this.c = obj;
    }

    @Override // defpackage.InterfaceC5041ii
    public final /* bridge */ /* synthetic */ void c(int i, Object obj) {
    }

    @Override // defpackage.InterfaceC5041ii
    public final void clear() {
        this.b.clear();
        this.c = this.a;
        ((HI0) this.a).O();
    }

    @Override // defpackage.InterfaceC5041ii
    public final void d() {
        InterfaceC1443Nw1 interfaceC1443Nw1 = ((HI0) this.a).W;
        if (interfaceC1443Nw1 != null) {
            ((C6608oa) interfaceC1443Nw1).s();
        }
    }

    @Override // defpackage.InterfaceC5041ii
    public final void e(int i, int i2, int i3) {
        ((HI0) this.c).I(i, i2, i3);
    }

    @Override // defpackage.InterfaceC5041ii
    public final Object f() {
        return this.c;
    }

    @Override // defpackage.InterfaceC5041ii
    public final void g(int i, int i2) {
        ((HI0) this.c).P(i, i2);
    }

    @Override // defpackage.InterfaceC5041ii
    public final void h() {
        ArrayList arrayList = this.b;
        if (!arrayList.isEmpty()) {
            this.c = arrayList.remove(arrayList.size() - 1);
        } else {
            Se3.e("empty stack");
            throw null;
        }
    }
}
