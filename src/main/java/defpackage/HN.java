package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HN implements LM1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ HN(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.LM1
    public final Object get() {
        switch (this.a) {
            case 0:
                IN in = (IN) this.b;
                in.getClass();
                C7092qN c7092qN = (C7092qN) this.c;
                return c7092qN.f.h(new C8890x5(c7092qN, in));
            case 1:
                return new C9093xq0((Context) this.b, (String) this.c);
            default:
                C1678Qd0 c1678Qd0 = (C1678Qd0) this.b;
                String strC = c1678Qd0.c();
                return new C4718hW((Context) this.c, strC);
        }
    }
}
