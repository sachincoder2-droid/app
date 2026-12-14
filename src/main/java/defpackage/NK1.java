package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class NK1 implements InterfaceC1075Ki0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ NK1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.InterfaceC1075Ki0
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                ((OK1) this.b).c(VK1.P);
                return null;
            default:
                C6014mL1 c6014mL1 = C6014mL1.e;
                c6014mL1.d = (C1038Jz) obj;
                AbstractC7864tF0.e((Context) this.b);
                return c6014mL1;
        }
    }
}
