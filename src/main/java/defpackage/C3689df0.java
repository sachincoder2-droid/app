package defpackage;

/* JADX INFO: renamed from: df0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3689df0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C8266uk1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3689df0(int i, C8266uk1 c8266uk1) {
        super(1);
        this.P = i;
        this.Q = c8266uk1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                C8266uk1 c8266uk1 = this.Q;
                int i = c8266uk1.Q;
                if (i > 0) {
                    Object[] objArr = c8266uk1.O;
                    int i2 = 0;
                    do {
                        ((InterfaceC2877ad1) objArr[i2]).d();
                        i2++;
                    } while (i2 < i);
                }
                return UG2.a;
            default:
                this.Q.c((InterfaceC2631Zh1) obj);
                return Boolean.TRUE;
        }
    }
}
