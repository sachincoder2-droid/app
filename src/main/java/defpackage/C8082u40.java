package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: u40, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8082u40 implements InterfaceC7379rS {
    public final /* synthetic */ int a;
    public Object b;

    @Override // defpackage.InterfaceC7379rS
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                ((InterfaceC7379rS) this.b).a(obj);
                return;
            case 1:
                C0235Cg0 c0235Cg0 = (C0235Cg0) obj;
                if (c0235Cg0 == null) {
                    c0235Cg0 = new C0235Cg0(-3);
                }
                ((YJ1) this.b).r(c0235Cg0);
                return;
            default:
                C0235Cg0 c0235Cg1 = (C0235Cg0) obj;
                synchronized (AbstractC0339Dg0.c) {
                    try {
                        C0629Ga2 c0629Ga2 = AbstractC0339Dg0.d;
                        ArrayList arrayList = (ArrayList) c0629Ga2.get((String) this.b);
                        if (arrayList == null) {
                            return;
                        }
                        c0629Ga2.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((InterfaceC7379rS) arrayList.get(i)).a(c0235Cg1);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }

    public /* synthetic */ C8082u40(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }
}
